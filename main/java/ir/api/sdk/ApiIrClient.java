/*
 * API.IR Java SDK
 * هسته — تنها فایلی که درخواست HTTP ارسال می‌کند
 *
 * https://api.ir
 */

package ir.api.sdk;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import java.time.Duration;

import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

/**
 * هسته‌ی SDK: ارسال درخواست POST با بدنه‌ی JSON و تبدیل پاسخ به {@link ApiResult}.
 *
 * <p>هیچ متدی از این کلاس استثنا پرتاب نمی‌کند؛ هر خطایی (اتصال، مهلت پاسخ،
 * JSON نامعتبر) به {@code ApiResult} با {@code success == false} تبدیل می‌شود.</p>
 */
public final class ApiIrClient {

    // هیچ timeout ثابتی اینجا نیست؛ مهلت فقط از سرویس می‌آید و روی HttpRequest.timeout اعمال می‌شود
    private static final HttpClient HTTP = HttpClient.newHttpClient();

    // FAIL_ON_UNKNOWN_PROPERTIES = false: افزوده شدن فیلد جدید به سرویس، کد قدیمی را نمی‌شکند
    // NON_NULL: پارامتر اختیاری که مقدار null دارد اصلاً در بدنه‌ی درخواست ارسال نمی‌شود
    private static final ObjectMapper MAPPER = new ObjectMapper()
            .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false)
            .setSerializationInclusion(JsonInclude.Include.NON_NULL);

    /** پیام پیش‌فرض خطا وقتی سرویس پیامی نداده باشد */
    private static final String DEFAULT_MESSAGE = "درخواست ناموفق بود.";

    /** نمونه‌ی بدون اعتبارسنجی SSL — فقط یک بار و فقط اگر sslVerify خاموش باشد ساخته می‌شود */
    private static volatile HttpClient insecureHttp;

    private ApiIrClient() {
    }

    /**
     * ارسال درخواست به وب‌سرویس‌های api.ir
     *
     * @param url      آدرس کامل و ثابت سرویس
     * @param body     بدنه‌ی درخواست
     * @param dataType نوع فیلد data در پاسخ
     * @param timeout  مهلت پاسخ به ثانیه — از سرویس می‌آید (پیش‌فرض همان سرویس یا مقدار کاربر)
     * @param <T>      نوع فیلد data
     * @return نتیجه‌ی فراخوانی؛ هرگز null نیست
     */
    public static <T> ApiResult<T> send(String url, Object body, Class<T> dataType, int timeout) {
        return send(url, body, MAPPER.constructType(dataType), timeout);
    }

    /**
     * ارسال درخواست برای سرویس‌هایی که data آن‌ها نوع جنریک دارد (مثلاً {@code List<…>}).
     *
     * @param url      آدرس کامل و ثابت سرویس
     * @param body     بدنه‌ی درخواست
     * @param dataType نوع فیلد data در پاسخ، مثلاً {@code new TypeReference<List<Item>>() {}}
     * @param timeout  مهلت پاسخ به ثانیه
     * @param <T>      نوع فیلد data
     * @return نتیجه‌ی فراخوانی؛ هرگز null نیست
     */
    public static <T> ApiResult<T> send(String url, Object body, TypeReference<T> dataType, int timeout) {
        return send(url, body, MAPPER.getTypeFactory().constructType(dataType), timeout);
    }

    /** نسخه‌ی کوتاه با مهلت سراسری */
    public static <T> ApiResult<T> send(String url, Object body, Class<T> dataType) {
        return send(url, body, dataType, ApiIrConfig.timeoutSeconds);
    }

    /**
     * متد هسته — تنها جایی که درخواست HTTP ارسال و پاسخ تبدیل می‌شود.
     * الگوی اجباری: result → try → catch → return
     */
    private static <T> ApiResult<T> send(String url, Object body, JavaType dataType, int timeout) {
        // ۱) نمونه‌ی خروجی — قبل از try ساخته می‌شود و در هر شرایطی همین برگردانده می‌شود
        ApiResult<T> result = ApiResult.fail(DEFAULT_MESSAGE);

        try {
            // ۲) ارتباط با سرور
            String json = MAPPER.writeValueAsString(body);

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .timeout(Duration.ofSeconds(timeout))
                    .header("Content-Type", "application/json")
                    .header("Accept", "application/json")
                    .header("Authorization", "Bearer " + ApiIrConfig.token)
                    .POST(HttpRequest.BodyPublishers.ofString(json, StandardCharsets.UTF_8))
                    .build();

            HttpResponse<String> response = client().send(
                    request, HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8));

            // پاسخ سرور، با هر کد HTTP، به قالب استاندارد تبدیل می‌شود
            // JSON نامعتبر یا خارج از قالب → استثنا → catch
            JsonNode root = MAPPER.readTree(response.body());

            if (root == null || !root.isObject()) {
                throw new IllegalStateException("پاسخ سرور قالب استاندارد ندارد.");
            }

            boolean success = root.path("success").asBoolean(false);
            int code = root.path("code").asInt(0);
            String message = root.path("message").isTextual() ? root.get("message").asText() : null;

            // کاربر هرگز نباید خطای بی‌پیام ببیند
            if (!success && (message == null || message.isBlank())) {
                message = DEFAULT_MESSAGE;
            }

            JsonNode dataNode = root.get("data");
            T data = (dataNode == null || dataNode.isNull())
                    ? null
                    : MAPPER.treeToValue(dataNode, dataType);

            // پر کردن result — آخرین دستور داخل try
            result = new ApiResult<>(success, code, message, data);

        } catch (Exception e) {
            // ۳) هر خطایی (اتصال، مهلت پاسخ، قطع شدن، JSON نامعتبر) — فقط message پر می‌شود
            if (e instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }

            String text = e.getMessage();
            result = result.withMessage(
                    text == null || text.isBlank() ? e.getClass().getSimpleName() : text);
        }

        // ۴) تنها نقطه‌ی بازگشت
        return result;
    }

    /**
     * در حالت عادی همان نمونه‌ی مشترک HTTP برگردانده می‌شود.
     * اگر sslVerify خاموش باشد، یک HttpClient با SSLContext بدون اعتبارسنجی
     * به‌صورت lazy و فقط یک بار ساخته می‌شود.
     *
     * هشدار: خاموش کردن sslVerify امنیت ارتباط را از بین می‌برد و فقط برای
     * محیط‌های داخلی با گواهی مشکل‌دار است. این متد تنها جایی است که
     * ApiIrConfig.sslVerify خوانده می‌شود.
     */
    private static HttpClient client() {
        if (ApiIrConfig.sslVerify) {
            return HTTP;
        }

        HttpClient local = insecureHttp;
        if (local == null) {
            synchronized (ApiIrClient.class) {
                local = insecureHttp;
                if (local == null) {
                    local = buildInsecureClient();
                    insecureHttp = local;
                }
            }
        }
        return local;
    }

    /**
     * ساخت HttpClient با TrustManager ای که هر گواهی را می‌پذیرد.
     * این try/catch تنها استثنای مجاز از قانون «try/catch فقط در send» است،
     * چون خارج از مسیر درخواست است و هیچ‌وقت نتیجه‌ی سرویس را تغییر نمی‌دهد.
     */
    private static HttpClient buildInsecureClient() {
        try {
            TrustManager[] trustAll = {
                new X509TrustManager() {
                    @Override
                    public X509Certificate[] getAcceptedIssuers() {
                        return new X509Certificate[0];
                    }

                    @Override
                    public void checkClientTrusted(X509Certificate[] certs, String authType) {
                    }

                    @Override
                    public void checkServerTrusted(X509Certificate[] certs, String authType) {
                    }
                }
            };

            SSLContext context = SSLContext.getInstance("TLS");
            context.init(null, trustAll, new SecureRandom());

            return HttpClient.newBuilder().sslContext(context).build();
        } catch (GeneralSecurityException e) {
            // اگر ساخت SSLContext ممکن نبود، به نمونه‌ی امن برمی‌گردیم تا SDK استثنا ندهد
            return HTTP;
        }
    }
}

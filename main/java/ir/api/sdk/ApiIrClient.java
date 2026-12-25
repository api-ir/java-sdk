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

import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpTimeoutException;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;

/** هسته‌ی ارسال درخواست؛ همه‌ی سرویس‌ها از متد send همین کلاس استفاده می‌کنند */
public final class ApiIrClient {

    // مقدار Timeout در متد send کنترل می‌شود، نه اینجا
    private static final HttpClient HTTP = HttpClient.newHttpClient();

    private static final ObjectMapper MAPPER = new ObjectMapper()
            .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false)
            .setDefaultPropertyInclusion(JsonInclude.Include.NON_NULL);

    /** پیام پیش‌فرض خطا پیش از دریافت پاسخ سرور */
    private static final String DEFAULT_MESSAGE = "درخواست ناموفق بود.";

    /** پیام کلیدی که قابل قرار گرفتن در هدر نیست؛ مقدار کلید در پیام نمی‌آید */
    private static final String INVALID_TOKEN_MESSAGE =
            "کلید قالب درستی ندارد؛ آن را دوباره از پنل https://p.api.ir کپی کنید.";

    /** نمونه‌ی بدون اعتبارسنجی SSL — فقط یک بار و فقط اگر sslVerify خاموش باشد ساخته می‌شود */
    private static volatile HttpClient insecureHttp;

    private ApiIrClient() {
    }

    /**
     * ارسال درخواست POST
     *
     * @param <T>      نوع نتیجه‌ی سرویس
     * @param url      آدرس کامل و ثابت سرویس
     * @param body     بدنه‌ی درخواست
     * @param dataType نوع فیلد data
     * @param timeout  مقدار Timeout به ثانیه
     * @return نتیجه‌ی فراخوانی؛ در هر شرایطی یک ApiResult کامل
     */
    public static <T> ApiResult<T> send(String url, Object body, Class<T> dataType, int timeout) {
        return send(url, body, MAPPER.constructType(dataType), timeout);
    }

    /**
     * ارسال درخواست POST برای سرویسی که data آن لیست است
     *
     * @param <T>      نوع نتیجه‌ی سرویس
     * @param url      آدرس کامل و ثابت سرویس
     * @param body     بدنه‌ی درخواست
     * @param dataType نوع فیلد data، مثل {@code new TypeReference<List<Item>>() { }}
     * @param timeout  مقدار Timeout به ثانیه
     * @return نتیجه‌ی فراخوانی؛ در هر شرایطی یک ApiResult کامل
     */
    public static <T> ApiResult<T> send(String url, Object body, TypeReference<T> dataType, int timeout) {
        return send(url, body, MAPPER.getTypeFactory().constructType(dataType), timeout);
    }

    /** تنها محل ارسال درخواست و مدیریت استثنا */
    private static <T> ApiResult<T> send(String url, Object body, JavaType dataType, int timeout) {
        // ۱) نمونه‌ی خروجی — قبل از try ساخته می‌شود و در هر شرایطی همین برگردانده می‌شود
        ApiResult<T> result = ApiResult.fail(DEFAULT_MESSAGE);

        try {
            // مقدار نامعتبر پیش از ارسال رد می‌شود تا درخواستی به سرور نرسد
            if (timeout <= 0) {
                throw new IllegalArgumentException("مقدار Timeout باید بزرگ‌تر از صفر باشد.");
            }

            // ۲) ارتباط با سرور
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .header("Accept", "application/json")
                    .header("Content-Type", "application/json")
                    .header("Authorization", "Bearer " + token())
                    .POST(HttpRequest.BodyPublishers.ofString(
                            MAPPER.writeValueAsString(body), StandardCharsets.UTF_8))
                    .build();

            CompletableFuture<HttpResponse<String>> reply = client().sendAsync(
                    request, HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8));

            // مقدار Timeout کل پاسخ را پوشش می‌دهد؛ با پایان آن، خود درخواست هم لغو می‌شود
            HttpResponse<String> response = reply.copy().completeOnTimeout(null, timeout, TimeUnit.SECONDS).get();
            if (response == null) {
                reply.cancel(true);
                throw new HttpTimeoutException("پاسخ سرور در زمان تعیین‌شده نرسید.");
            }

            // پاسخ سرور، با هر کد HTTP، با همان نام و مقدار OpenAPI برمی‌گردد
            // JSON نامعتبر یا خارج از قالب → استثنا → catch
            JsonNode root = MAPPER.readTree(response.body());
            if (root == null || !root.has("success")) {
                throw new IllegalStateException("پاسخ سرور قالب استاندارد ندارد.");
            }

            boolean success = root.path("success").asBoolean(false);
            int code = root.path("code").asInt(0);
            String message = root.hasNonNull("message") ? root.get("message").asText() : null;

            // نوع data در OpenAPI فقط برای پاسخ موفق تعریف شده است
            T data = success ? MAPPER.readerFor(dataType).readValue(root.path("data")) : null;

            // پر کردن result — آخرین دستور داخل try
            result = new ApiResult<>(success, code, message, data);

        } catch (Exception e) {
            // ۳) هر خطایی (اتصال، Timeout، قطع شدن، JSON نامعتبر) — فقط message پر می‌شود
            if (e instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }

            // خطای ارتباط داخل ExecutionException می‌آید
            Throwable cause = e instanceof ExecutionException && e.getCause() != null ? e.getCause() : e;
            String error = cause.getMessage();
            result = result.withMessage(
                    error == null || error.isBlank() ? cause.getClass().getSimpleName() : error);
        }

        // ۴) تنها نقطه‌ی بازگشت
        return result;
    }

    /**
     * کلید آماده‌ی ارسال: فاصله و خط جدید ابتدا و انتهای آن حذف می‌شود.
     * کلید با نویسه‌ی غیرمجاز پیش از ساخت هدر رد می‌شود، چون متن خطای جاوا مقدار هدر را در بر دارد.
     */
    private static String token() {
        String token = ApiIrConfig.token == null ? "" : ApiIrConfig.token.strip();

        if (!token.matches("[ -~]*")) {
            throw new IllegalStateException(INVALID_TOKEN_MESSAGE);
        }
        return token;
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

    /** ساخت HttpClient با TrustManager ای که هر گواهی را می‌پذیرد */
    private static HttpClient buildInsecureClient() {
        try {
            TrustManager[] trustAll = {
                new X509TrustManager() {
                    public X509Certificate[] getAcceptedIssuers() { return new X509Certificate[0]; }
                    public void checkClientTrusted(X509Certificate[] certs, String authType) { }
                    public void checkServerTrusted(X509Certificate[] certs, String authType) { }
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

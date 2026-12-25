/*
 * API.IR Java SDK
 * Echo
 *
 * https://api.ir
 */
package ir.api.sdk.services;

import ir.api.sdk.ApiIrClient;
import ir.api.sdk.ApiIrConfig;
import ir.api.sdk.ApiResult;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** تست و پیاده‌سازی رایگان با ساختاری یکسان با سایر وب‌سرویس‌ها */
public final class EchoService {

    private static final String URL = "https://s.api.ir/api/Sandbox/Echo";

    private EchoService() {
    }

    /**
     * نتیجه‌ی Echo
     *
     * @param greeting    دیتا نمونه رشته ای : پیام خوش‌آمدگویی
     * @param job         دیتا نمونه رشته ای : شغل
     * @param quirks      دیتا نمونه لیست : خصوصیات
     * @param tokenStatus دیتا نمونه بولین : وضعیت توکن/کلید
     */
    public record EchoData(
            String greeting,
            String job,
            List<String> quirks,
            boolean tokenStatus) {
    }

    /**
     * تست و پیاده‌سازی رایگان با ساختاری یکسان با سایر وب‌سرویس‌ها
     *
     * @param name           نام شما
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return نتیجه در data()، مثل data().greeting()
     */
    public static ApiResult<EchoData> post(String name, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("name", name);

        return ApiIrClient.send(URL, body, EchoData.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @param name نام شما
     * @return نتیجه در data()، مثل data().greeting()
     */
    public static ApiResult<EchoData> post(String name) {
        return post(name, ApiIrConfig.timeoutSeconds);
    }
}

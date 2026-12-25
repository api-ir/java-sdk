/*
 * API.IR Java SDK
 * وب سرویس دریافت IP برنامه (کلاینت)
 *
 * https://api.ir
 */
package ir.api.sdk.services;

import ir.api.sdk.ApiIrClient;
import ir.api.sdk.ApiIrConfig;
import ir.api.sdk.ApiResult;

import java.util.LinkedHashMap;
import java.util.Map;

/** دریافت IP برنامه برای بررسی اتصال و تنظیم محدودیت IP کلیدها */
public final class MyIPService {

    private static final String URL = "https://s.api.ir/api/sw1/MyIP";

    private MyIPService() {
    }

    /**
     * دریافت IP برنامه برای بررسی اتصال و تنظیم محدودیت IP کلیدها
     *
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return نتیجه در data()
     */
    public static ApiResult<String> post(int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();

        return ApiIrClient.send(URL, body, String.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @return نتیجه در data()
     */
    public static ApiResult<String> post() {
        return post(ApiIrConfig.timeoutSeconds);
    }
}

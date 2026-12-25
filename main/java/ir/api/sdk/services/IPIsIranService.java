/*
 * API.IR Java SDK
 * وب سرویس تشخیص IP ایرانی
 *
 * https://api.ir
 */
package ir.api.sdk.services;

import ir.api.sdk.ApiIrClient;
import ir.api.sdk.ApiIrConfig;
import ir.api.sdk.ApiResult;

import java.util.LinkedHashMap;
import java.util.Map;

/** تشخیص ایرانی بودن IP کاربر */
public final class IPIsIranService {

    private static final String URL = "https://s.api.ir/api/sw1/IPIsIran";

    private IPIsIranService() {
    }

    /**
     * تشخیص ایرانی بودن IP کاربر
     *
     * @param ip             نشانی IP نسخه‌ی ۴
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return مقدار data() برابر true یعنی آی‌پی ایرانی است
     */
    public static ApiResult<Boolean> post(String ip, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("ip", ip);

        return ApiIrClient.send(URL, body, Boolean.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @param ip نشانی IP نسخه‌ی ۴
     * @return مقدار data() برابر true یعنی آی‌پی ایرانی است
     */
    public static ApiResult<Boolean> post(String ip) {
        return post(ip, ApiIrConfig.timeoutSeconds);
    }
}

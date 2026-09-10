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

/** ایرانی بودن IP کاربر را مشخص می‌کند. */
public final class IPIsIranService {

    private static final String URL = "https://s.api.ir/api/sw1/IPIsIran";

    private IPIsIranService() {
    }

    /** مهلت پیش‌فرض این سرویس به ثانیه — استعلام سبک، از تنظیم سراسری */
    private static int defaultTimeout() {
        return ApiIrConfig.timeoutSeconds;
    }

    /**
     * @param ip             آی‌پی ورژن ۴
     * @param timeoutSeconds مهلت پاسخ به ثانیه؛ پیش‌فرض این سرویس ۳۰ ثانیه
     * @return مقدار data از نوع Boolean است (true یعنی IP ایرانی است)
     */
    public static ApiResult<Boolean> post(String ip, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("ip", ip);

        return ApiIrClient.send(URL, body, Boolean.class, timeoutSeconds);
    }

    /** نسخه‌ی کوتاه با مهلت پیش‌فرض این سرویس */
    public static ApiResult<Boolean> post(String ip) {
        return post(ip, defaultTimeout());
    }
}

/*
 * API.IR Java SDK
 * اعتبار سنجی ایمیل
 *
 * https://api.ir
 */

package ir.api.sdk.services;

import ir.api.sdk.ApiIrClient;
import ir.api.sdk.ApiIrConfig;
import ir.api.sdk.ApiResult;

import java.util.LinkedHashMap;
import java.util.Map;

/** استعلام صحت آدرس و فعال بودن یک ایمیل. */
public final class CheckEmailService {

    private static final String URL = "https://s.api.ir/api/sw1/CheckEmail";

    private CheckEmailService() {
    }

    /** مهلت پیش‌فرض این سرویس به ثانیه — استعلام سبک، از تنظیم سراسری */
    private static int defaultTimeout() {
        return ApiIrConfig.timeoutSeconds;
    }

    /**
     * @param email          ایمیل
     * @param timeoutSeconds مهلت پاسخ به ثانیه؛ پیش‌فرض این سرویس ۳۰ ثانیه
     * @return مقدار data از نوع Boolean است (true یعنی ایمیل معتبر و فعال است)
     */
    public static ApiResult<Boolean> post(String email, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("email", email);

        return ApiIrClient.send(URL, body, Boolean.class, timeoutSeconds);
    }

    /** نسخه‌ی کوتاه با مهلت پیش‌فرض این سرویس */
    public static ApiResult<Boolean> post(String email) {
        return post(email, defaultTimeout());
    }
}

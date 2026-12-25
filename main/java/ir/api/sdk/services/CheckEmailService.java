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

/** استعلام صحت آدرس و فعال بودن یک ایمیل */
public final class CheckEmailService {

    private static final String URL = "https://s.api.ir/api/sw1/CheckEmail";

    private CheckEmailService() {
    }

    /**
     * استعلام صحت آدرس و فعال بودن یک ایمیل
     *
     * @param email          نشانی ایمیل
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return مقدار data() برابر true یعنی ایمیل معتبر است
     */
    public static ApiResult<Boolean> post(String email, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("email", email);

        return ApiIrClient.send(URL, body, Boolean.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @param email نشانی ایمیل
     * @return مقدار data() برابر true یعنی ایمیل معتبر است
     */
    public static ApiResult<Boolean> post(String email) {
        return post(email, ApiIrConfig.timeoutSeconds);
    }
}

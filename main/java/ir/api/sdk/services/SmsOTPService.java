/*
 * API.IR Java SDK
 * وب سرویس OTP پیامکی
 *
 * https://api.ir
 */
package ir.api.sdk.services;

import ir.api.sdk.ApiIrClient;
import ir.api.sdk.ApiIrConfig;
import ir.api.sdk.ApiResult;

import java.util.LinkedHashMap;
import java.util.Map;

/** ارسال کد یا رمز یک‌بارمصرف پیامکی به تمامی شماره‌ها */
public final class SmsOTPService {

    private static final String URL = "https://s.api.ir/api/sw1/SmsOTP";

    private SmsOTPService() {
    }

    /**
     * ارسال کد یا رمز یک‌بارمصرف پیامکی به تمامی شماره‌ها
     *
     * @param code           کد یا رمز
     * @param mobile         شماره موبایل با قالب 09120001111
     * @param template       قالب پیامک؛ مقدارها در نکته آمده است
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return مقدار data() برابر true یعنی ارسال شد
     */
    public static ApiResult<Boolean> post(String code, String mobile, Integer template, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("code", code);
        body.put("mobile", mobile);
        body.put("template", template);

        return ApiIrClient.send(URL, body, Boolean.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @param code     کد یا رمز
     * @param mobile   شماره موبایل با قالب 09120001111
     * @param template قالب پیامک؛ مقدارها در نکته آمده است
     * @return مقدار data() برابر true یعنی ارسال شد
     */
    public static ApiResult<Boolean> post(String code, String mobile, Integer template) {
        return post(code, mobile, template, ApiIrConfig.timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه بدون ورودی‌های اختیاری
     *
     * @param code   کد یا رمز
     * @param mobile شماره موبایل با قالب 09120001111
     * @return مقدار data() برابر true یعنی ارسال شد
     */
    public static ApiResult<Boolean> post(String code, String mobile) {
        return post(code, mobile, null);
    }
}

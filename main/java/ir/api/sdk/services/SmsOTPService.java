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

/**
 * ارسال کد یا رمز پیامکی به تمامی شماره‌ها بدون نیاز به خط خدماتی یا پنل پیامکی؛
 * ارسال از بهترین و سریع‌ترین شبکه‌ی پیامکی با خط ۸ رقمی رند.
 */
public final class SmsOTPService {

    private static final String URL = "https://s.api.ir/api/sw1/SmsOTP";

    /** قالب پیش‌فرض پیامک طبق OpenAPI: کد ورود=1 */
    private static final int DEFAULT_TEMPLATE = 1;

    private SmsOTPService() {
    }

    /** مهلت پیش‌فرض این سرویس به ثانیه — پیامک کوتاه OTP، از تنظیم سراسری */
    private static int defaultTimeout() {
        return ApiIrConfig.timeoutSeconds;
    }

    /**
     * @param code           کد یا OTP
     * @param mobile         موبایل به فرمت 09121112222
     * @param template       قالب پیامک: کد=0 کد ورود=1 کد تایید=2 رمز=3 رمز ورود=4
     * @param timeoutSeconds مهلت پاسخ به ثانیه؛ پیش‌فرض این سرویس ۳۰ ثانیه
     * @return مقدار data از نوع Boolean است
     */
    public static ApiResult<Boolean> post(String code, String mobile, int template, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("code", code);
        body.put("mobile", mobile);
        body.put("template", template);

        return ApiIrClient.send(URL, body, Boolean.class, timeoutSeconds);
    }

    /** نسخه‌ی کوتاه با مهلت پیش‌فرض این سرویس */
    public static ApiResult<Boolean> post(String code, String mobile, int template) {
        return post(code, mobile, template, defaultTimeout());
    }

    /** نسخه‌ی کوتاه با قالب پیش‌فرض (کد ورود=1) */
    public static ApiResult<Boolean> post(String code, String mobile) {
        return post(code, mobile, DEFAULT_TEMPLATE);
    }
}

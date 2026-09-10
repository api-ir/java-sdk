/*
 * API.IR Java SDK
 * وب سرویس OTP تلفنی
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
 * اعلام کد یک‌بارمصرف از طریق تماس تلفنی؛ به‌عنوان پشتیبان ارسال کدهای پیامکی
 * تا هیچ مشتری‌ای از دست نرود.
 */
public final class CallOTPService {

    private static final String URL = "https://s.api.ir/api/sw1/CallOTP";

    private CallOTPService() {
    }

    /** مهلت پیش‌فرض این سرویس به ثانیه — عملیات سبک OTP، از تنظیم سراسری */
    private static int defaultTimeout() {
        return ApiIrConfig.timeoutSeconds;
    }

    /**
     * @param code           کد یک‌بارمصرف یا OTP
     * @param number         شماره موبایل 09121112222 یا تلفن ثابت به فرمت 02122228888
     * @param timeoutSeconds مهلت پاسخ به ثانیه؛ پیش‌فرض این سرویس ۳۰ ثانیه
     * @return مقدار data از نوع Boolean است
     */
    public static ApiResult<Boolean> post(String code, String number, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("code", code);
        body.put("number", number);

        return ApiIrClient.send(URL, body, Boolean.class, timeoutSeconds);
    }

    /** نسخه‌ی کوتاه با مهلت پیش‌فرض این سرویس */
    public static ApiResult<Boolean> post(String code, String number) {
        return post(code, number, defaultTimeout());
    }
}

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

/** اعلام کد یک‌بارمصرف از طریق تماس تلفنی، پشتیبان پیامک */
public final class CallOTPService {

    private static final String URL = "https://s.api.ir/api/sw1/CallOTP";

    private CallOTPService() {
    }

    /**
     * اعلام کد یک‌بارمصرف از طریق تماس تلفنی، پشتیبان پیامک
     *
     * @param code           کد یک‌بارمصرف
     * @param number         شماره موبایل یا تلفن ثابت
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return مقدار data() برابر true یعنی تماس ثبت شد
     */
    public static ApiResult<Boolean> post(String code, String number, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("code", code);
        body.put("number", number);

        return ApiIrClient.send(URL, body, Boolean.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @param code   کد یک‌بارمصرف
     * @param number شماره موبایل یا تلفن ثابت
     * @return مقدار data() برابر true یعنی تماس ثبت شد
     */
    public static ApiResult<Boolean> post(String code, String number) {
        return post(code, number, ApiIrConfig.timeoutSeconds);
    }
}

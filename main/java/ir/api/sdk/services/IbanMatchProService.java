/*
 * API.IR Java SDK
 * تطبیق کد ملی با شبا پرو (سیاح)
 *
 * https://api.ir
 */
package ir.api.sdk.services;

import ir.api.sdk.ApiIrClient;
import ir.api.sdk.ApiIrConfig;
import ir.api.sdk.ApiResult;

import java.util.LinkedHashMap;
import java.util.Map;

/** تطبیق شبا با کد ملی بدون تاریخ تولد (سیاح) */
public final class IbanMatchProService {

    private static final String URL = "https://s.api.ir/api/sw1/IbanMatchPro";

    private IbanMatchProService() {
    }

    /**
     * تطبیق شبا با کد ملی بدون تاریخ تولد (سیاح)
     *
     * @param nationalCode   کد ملی
     * @param iban           شماره شبا ۲۶ نویسه‌ای با پیشوند IR
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return مقدار data() برابر true یعنی تطابق دارد
     */
    public static ApiResult<Boolean> post(String nationalCode, String iban, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("nationalCode", nationalCode);
        body.put("iban", iban);

        return ApiIrClient.send(URL, body, Boolean.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @param nationalCode کد ملی
     * @param iban         شماره شبا ۲۶ نویسه‌ای با پیشوند IR
     * @return مقدار data() برابر true یعنی تطابق دارد
     */
    public static ApiResult<Boolean> post(String nationalCode, String iban) {
        return post(nationalCode, iban, ApiIrConfig.timeoutSeconds);
    }
}

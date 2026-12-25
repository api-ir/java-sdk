/*
 * API.IR Java SDK
 * تطبیق کد ملی با شبا
 *
 * https://api.ir
 */
package ir.api.sdk.services;

import ir.api.sdk.ApiIrClient;
import ir.api.sdk.ApiIrConfig;
import ir.api.sdk.ApiResult;

import java.util.LinkedHashMap;
import java.util.Map;

/** اطمینان از تعلق شماره شبا به کد ملی مشتری */
public final class IbanMatchService {

    private static final String URL = "https://s.api.ir/api/sw1/IbanMatch";

    private IbanMatchService() {
    }

    /**
     * اطمینان از تعلق شماره شبا به کد ملی مشتری
     *
     * @param nationalCode   کد ملی
     * @param birthDate      تاریخ تولد شمسی با قالب 1370/1/1
     * @param iban           شماره شبا ۲۶ نویسه‌ای با پیشوند IR
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return مقدار data() برابر true یعنی تطابق دارد
     */
    public static ApiResult<Boolean> post(String nationalCode, String birthDate, String iban, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("nationalCode", nationalCode);
        body.put("birthDate", birthDate);
        body.put("iban", iban);

        return ApiIrClient.send(URL, body, Boolean.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @param nationalCode کد ملی
     * @param birthDate    تاریخ تولد شمسی با قالب 1370/1/1
     * @param iban         شماره شبا ۲۶ نویسه‌ای با پیشوند IR
     * @return مقدار data() برابر true یعنی تطابق دارد
     */
    public static ApiResult<Boolean> post(String nationalCode, String birthDate, String iban) {
        return post(nationalCode, birthDate, iban, ApiIrConfig.timeoutSeconds);
    }
}

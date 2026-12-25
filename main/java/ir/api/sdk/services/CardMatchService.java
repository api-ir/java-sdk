/*
 * API.IR Java SDK
 * تطبیق کد ملی با کارت بانکی
 *
 * https://api.ir
 */
package ir.api.sdk.services;

import ir.api.sdk.ApiIrClient;
import ir.api.sdk.ApiIrConfig;
import ir.api.sdk.ApiResult;

import java.util.LinkedHashMap;
import java.util.Map;

/** اطمینان از تعلق کارت بانکی به کد ملی مشتری */
public final class CardMatchService {

    private static final String URL = "https://s.api.ir/api/sw1/CardMatch";

    private CardMatchService() {
    }

    /**
     * اطمینان از تعلق کارت بانکی به کد ملی مشتری
     *
     * @param nationalCode   کد ملی
     * @param birthDate      تاریخ تولد شمسی با قالب 1370/1/1
     * @param cardNumber     شماره کارت بانکی ۱۶ رقمی
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return مقدار data() برابر true یعنی تطابق دارد
     */
    public static ApiResult<Boolean> post(
            String nationalCode,
            String birthDate,
            String cardNumber,
            int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("nationalCode", nationalCode);
        body.put("birthDate", birthDate);
        body.put("cardNumber", cardNumber);

        return ApiIrClient.send(URL, body, Boolean.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @param nationalCode کد ملی
     * @param birthDate    تاریخ تولد شمسی با قالب 1370/1/1
     * @param cardNumber   شماره کارت بانکی ۱۶ رقمی
     * @return مقدار data() برابر true یعنی تطابق دارد
     */
    public static ApiResult<Boolean> post(String nationalCode, String birthDate, String cardNumber) {
        return post(nationalCode, birthDate, cardNumber, ApiIrConfig.timeoutSeconds);
    }
}

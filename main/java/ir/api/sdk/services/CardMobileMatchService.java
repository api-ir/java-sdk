/*
 * API.IR Java SDK
 * تطبیق کارت بانکی با موبایل
 *
 * https://api.ir
 */
package ir.api.sdk.services;

import ir.api.sdk.ApiIrClient;
import ir.api.sdk.ApiIrConfig;
import ir.api.sdk.ApiResult;

import java.util.LinkedHashMap;
import java.util.Map;

/** اطمینان از تعلق کارت بانکی به شماره موبایل مشتری */
public final class CardMobileMatchService {

    private static final String URL = "https://s.api.ir/api/sw1/CardMobileMatch";

    private CardMobileMatchService() {
    }

    /**
     * اطمینان از تعلق کارت بانکی به شماره موبایل مشتری
     *
     * @param mobile         شماره موبایل با قالب 09120001111
     * @param cardNumber     شماره کارت بانکی ۱۶ رقمی
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return مقدار data() برابر true یعنی تطابق دارد
     */
    public static ApiResult<Boolean> post(String mobile, String cardNumber, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("mobile", mobile);
        body.put("cardNumber", cardNumber);

        return ApiIrClient.send(URL, body, Boolean.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @param mobile     شماره موبایل با قالب 09120001111
     * @param cardNumber شماره کارت بانکی ۱۶ رقمی
     * @return مقدار data() برابر true یعنی تطابق دارد
     */
    public static ApiResult<Boolean> post(String mobile, String cardNumber) {
        return post(mobile, cardNumber, ApiIrConfig.timeoutSeconds);
    }
}

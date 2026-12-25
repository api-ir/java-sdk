/*
 * API.IR Java SDK
 * استعلام نام مالک کارت بانکی
 *
 * https://api.ir
 */
package ir.api.sdk.services;

import ir.api.sdk.ApiIrClient;
import ir.api.sdk.ApiIrConfig;
import ir.api.sdk.ApiResult;

import java.util.LinkedHashMap;
import java.util.Map;

/** استعلام نام صاحب یک کارت بانکی */
public final class CardInfoService {

    private static final String URL = "https://s.api.ir/api/sw1/CardInfo";

    private CardInfoService() {
    }

    /**
     * نتیجه‌ی استعلام نام مالک کارت بانکی
     *
     * @param name نام کارت
     */
    public record CardInfoData(String name) {
    }

    /**
     * استعلام نام صاحب یک کارت بانکی
     *
     * @param cardNumber     شماره کارت بانکی ۱۶ رقمی
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return نتیجه در data()، مثل data().name()
     */
    public static ApiResult<CardInfoData> post(String cardNumber, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("cardNumber", cardNumber);

        return ApiIrClient.send(URL, body, CardInfoData.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @param cardNumber شماره کارت بانکی ۱۶ رقمی
     * @return نتیجه در data()، مثل data().name()
     */
    public static ApiResult<CardInfoData> post(String cardNumber) {
        return post(cardNumber, ApiIrConfig.timeoutSeconds);
    }
}

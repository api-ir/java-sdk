/*
 * API.IR Java SDK
 * سرویس تبدیل کارت به شبا
 *
 * https://api.ir
 */
package ir.api.sdk.services;

import ir.api.sdk.ApiIrClient;
import ir.api.sdk.ApiIrConfig;
import ir.api.sdk.ApiResult;

import java.util.LinkedHashMap;
import java.util.Map;

/** دریافت مشخصات شبای یک کارت بانکی */
public final class CardToIbanService {

    private static final String URL = "https://s.api.ir/api/sw1/CardToIban";

    private CardToIbanService() {
    }

    /**
     * نتیجه‌ی سرویس تبدیل کارت به شبا
     *
     * @param name     نام
     * @param iban     شبا
     * @param bankName نام بانک
     */
    public record CardToIbanData(String name, String iban, String bankName) {
    }

    /**
     * دریافت مشخصات شبای یک کارت بانکی
     *
     * @param cardNumber     شماره کارت بانکی ۱۶ رقمی
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return نتیجه در data()، مثل data().iban()
     */
    public static ApiResult<CardToIbanData> post(String cardNumber, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("cardNumber", cardNumber);

        return ApiIrClient.send(URL, body, CardToIbanData.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @param cardNumber شماره کارت بانکی ۱۶ رقمی
     * @return نتیجه در data()، مثل data().iban()
     */
    public static ApiResult<CardToIbanData> post(String cardNumber) {
        return post(cardNumber, ApiIrConfig.timeoutSeconds);
    }
}

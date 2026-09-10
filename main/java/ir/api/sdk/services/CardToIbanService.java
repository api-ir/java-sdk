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

/** دریافت مشخصات شبای یک کارت بانکی. */
public final class CardToIbanService {

    private static final String URL = "https://s.api.ir/api/sw1/CardToIban";

    private CardToIbanService() {
    }

    /** مهلت پیش‌فرض این سرویس به ثانیه — استعلام سبک، از تنظیم سراسری */
    private static int defaultTimeout() {
        return ApiIrConfig.timeoutSeconds;
    }

    /**
     * ساختار data در پاسخ تبدیل کارت به شبا
     *
     * @param name     نام
     * @param iban     شبا
     * @param bankName نام بانک
     */
    public record CardToIbanData(
            String name,
            String iban,
            String bankName) {
    }

    /**
     * @param cardNumber     شماره کارت بانکی
     * @param timeoutSeconds مهلت پاسخ به ثانیه؛ پیش‌فرض این سرویس ۳۰ ثانیه
     * @return مقدار data از نوع {@link CardToIbanData} است
     */
    public static ApiResult<CardToIbanData> post(String cardNumber, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("cardNumber", cardNumber);

        return ApiIrClient.send(URL, body, CardToIbanData.class, timeoutSeconds);
    }

    /** نسخه‌ی کوتاه با مهلت پیش‌فرض این سرویس */
    public static ApiResult<CardToIbanData> post(String cardNumber) {
        return post(cardNumber, defaultTimeout());
    }
}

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

/** استعلام نام صاحب یک کارت بانکی. */
public final class CardInfoService {

    private static final String URL = "https://s.api.ir/api/sw1/CardInfo";

    private CardInfoService() {
    }

    /** مهلت پیش‌فرض این سرویس به ثانیه — استعلام سبک، از تنظیم سراسری */
    private static int defaultTimeout() {
        return ApiIrConfig.timeoutSeconds;
    }

    /**
     * ساختار data در پاسخ استعلام نام مالک کارت
     *
     * @param name نام دارنده‌ی کارت
     */
    public record CardInfoData(String name) {
    }

    /**
     * @param cardNumber     شماره کارت بانکی
     * @param timeoutSeconds مهلت پاسخ به ثانیه؛ پیش‌فرض این سرویس ۳۰ ثانیه
     * @return مقدار data از نوع {@link CardInfoData} است
     */
    public static ApiResult<CardInfoData> post(String cardNumber, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("cardNumber", cardNumber);

        return ApiIrClient.send(URL, body, CardInfoData.class, timeoutSeconds);
    }

    /** نسخه‌ی کوتاه با مهلت پیش‌فرض این سرویس */
    public static ApiResult<CardInfoData> post(String cardNumber) {
        return post(cardNumber, defaultTimeout());
    }
}

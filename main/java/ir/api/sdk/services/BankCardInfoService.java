/*
 * API.IR Java SDK
 * استعلام مشخصات کارت بانکی
 *
 * https://api.ir
 */

package ir.api.sdk.services;

import ir.api.sdk.ApiIrClient;
import ir.api.sdk.ApiIrConfig;
import ir.api.sdk.ApiResult;

import java.util.LinkedHashMap;
import java.util.Map;

/** استعلام نام دارنده‌ی کارت، شماره شبا و شماره حساب از طریق شماره کارت. */
public final class BankCardInfoService {

    private static final String URL = "https://s.api.ir/api/sw1/BankCardInfo";

    private BankCardInfoService() {
    }

    /** مهلت پیش‌فرض این سرویس به ثانیه — استعلام سبک، از تنظیم سراسری */
    private static int defaultTimeout() {
        return ApiIrConfig.timeoutSeconds;
    }

    /**
     * ساختار data در پاسخ استعلام مشخصات کارت بانکی
     *
     * @param name          نام دارنده‌ی کارت
     * @param iban          شماره شبا
     * @param accountNumber شماره حساب
     */
    public record BankCardInfoData(
            String name,
            String iban,
            String accountNumber) {
    }

    /**
     * @param cardNumber     شماره کارت
     * @param timeoutSeconds مهلت پاسخ به ثانیه؛ پیش‌فرض این سرویس ۳۰ ثانیه
     * @return مقدار data از نوع {@link BankCardInfoData} است
     */
    public static ApiResult<BankCardInfoData> post(String cardNumber, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("cardNumber", cardNumber);

        return ApiIrClient.send(URL, body, BankCardInfoData.class, timeoutSeconds);
    }

    /** نسخه‌ی کوتاه با مهلت پیش‌فرض این سرویس */
    public static ApiResult<BankCardInfoData> post(String cardNumber) {
        return post(cardNumber, defaultTimeout());
    }
}

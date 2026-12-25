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

/** استعلام نام دارنده، شماره شبا و شماره حساب از شماره کارت */
public final class BankCardInfoService {

    private static final String URL = "https://s.api.ir/api/sw1/BankCardInfo";

    private BankCardInfoService() {
    }

    /**
     * نتیجه‌ی استعلام مشخصات کارت بانکی
     *
     * @param name          نام کارت
     * @param iban          شماره شبا
     * @param accountNumber شماره حساب
     */
    public record BankCardInfoData(String name, String iban, String accountNumber) {
    }

    /**
     * استعلام نام دارنده، شماره شبا و شماره حساب از شماره کارت
     *
     * @param cardNumber     شماره کارت بانکی ۱۶ رقمی
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return نتیجه در data()، مثل data().name()
     */
    public static ApiResult<BankCardInfoData> post(String cardNumber, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("cardNumber", cardNumber);

        return ApiIrClient.send(URL, body, BankCardInfoData.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @param cardNumber شماره کارت بانکی ۱۶ رقمی
     * @return نتیجه در data()، مثل data().name()
     */
    public static ApiResult<BankCardInfoData> post(String cardNumber) {
        return post(cardNumber, ApiIrConfig.timeoutSeconds);
    }
}

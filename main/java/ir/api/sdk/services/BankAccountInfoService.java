/*
 * API.IR Java SDK
 * استعلام شبا با شماره حساب
 *
 * https://api.ir
 */
package ir.api.sdk.services;

import ir.api.sdk.ApiIrClient;
import ir.api.sdk.ApiIrConfig;
import ir.api.sdk.ApiResult;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** استعلام شماره شبای متعلق به یک شماره حساب بانکی */
public final class BankAccountInfoService {

    private static final String URL = "https://s.api.ir/api/sw1/BankAccountInfo";

    private BankAccountInfoService() {
    }

    /**
     * نتیجه‌ی استعلام شبا با شماره حساب
     *
     * @param iban   شماره شبا
     * @param active وضعیت فعال بودن
     * @param owners مالک کارت
     */
    public record BankAccountInfoData(String iban, boolean active, List<String> owners) {
    }

    /**
     * استعلام شماره شبای متعلق به یک شماره حساب بانکی
     *
     * @param accountNumber  شماره حساب بانکی
     * @param bankCode       کد سه‌رقمی بانک؛ فهرست کدها در نکته آمده است
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return نتیجه در data()، مثل data().iban()
     */
    public static ApiResult<BankAccountInfoData> post(String accountNumber, String bankCode, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("accountNumber", accountNumber);
        body.put("bankCode", bankCode);

        return ApiIrClient.send(URL, body, BankAccountInfoData.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @param accountNumber شماره حساب بانکی
     * @param bankCode      کد سه‌رقمی بانک؛ فهرست کدها در نکته آمده است
     * @return نتیجه در data()، مثل data().iban()
     */
    public static ApiResult<BankAccountInfoData> post(String accountNumber, String bankCode) {
        return post(accountNumber, bankCode, ApiIrConfig.timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه بدون ورودی‌های اختیاری
     *
     * @param accountNumber شماره حساب بانکی
     * @return نتیجه در data()، مثل data().iban()
     */
    public static ApiResult<BankAccountInfoData> post(String accountNumber) {
        return post(accountNumber, null);
    }
}

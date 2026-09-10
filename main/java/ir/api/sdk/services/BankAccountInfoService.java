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

/** استعلام شماره حساب بانکی و ارائه‌ی شماره شبای متعلق به آن حساب. */
public final class BankAccountInfoService {

    private static final String URL = "https://s.api.ir/api/sw1/BankAccountInfo";

    private BankAccountInfoService() {
    }

    /** مهلت پیش‌فرض این سرویس به ثانیه — استعلام سبک، از تنظیم سراسری */
    private static int defaultTimeout() {
        return ApiIrConfig.timeoutSeconds;
    }

    /**
     * ساختار data در پاسخ استعلام شبا با شماره حساب
     *
     * @param iban   شماره شبا
     * @param active وضعیت فعال بودن
     * @param owners مالکان حساب
     */
    public record BankAccountInfoData(
            String iban,
            boolean active,
            List<String> owners) {
    }

    /**
     * @param accountNumber  شماره حساب بانکی
     * @param bankCode       کد بانک (اختیاری؛ اگر null باشد ارسال نمی‌شود):
     *                       مرکزی=010 صنعت‌ومعدن=011 ملت=012 رفاه=013 مسکن=014 سپه=015 کشاورزی=016
     *                       ملی=017 تجارت=018 صادرات=019 توسعه‌صادرات=020 پست‌بانک=021 توسعه‌تعاون=022
     *                       کارآفرین=053 پارسیان=054 اقتصادنوین=055 سامان=056 پاسارگاد=057 سرمایه=058
     *                       سینا=059 مهرایران=060 شهر=061 آینده=062 گردشگری=064 دی=066 ایران‌زمین=069
     *                       رسالت=070 ملل=075 خاورمیانه=080
     * @param timeoutSeconds مهلت پاسخ به ثانیه؛ پیش‌فرض این سرویس ۳۰ ثانیه
     * @return مقدار data از نوع {@link BankAccountInfoData} است
     */
    public static ApiResult<BankAccountInfoData> post(String accountNumber, String bankCode, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("accountNumber", accountNumber);
        body.put("bankCode", bankCode);

        return ApiIrClient.send(URL, body, BankAccountInfoData.class, timeoutSeconds);
    }

    /** نسخه‌ی کوتاه با مهلت پیش‌فرض این سرویس */
    public static ApiResult<BankAccountInfoData> post(String accountNumber, String bankCode) {
        return post(accountNumber, bankCode, defaultTimeout());
    }

    /** نسخه‌ی کوتاه بدون کد بانک */
    public static ApiResult<BankAccountInfoData> post(String accountNumber) {
        return post(accountNumber, null);
    }
}

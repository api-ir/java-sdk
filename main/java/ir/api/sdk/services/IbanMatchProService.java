/*
 * API.IR Java SDK
 * تطبیق کد ملی با شبا پرو (سیاح)
 *
 * https://api.ir
 */

package ir.api.sdk.services;

import ir.api.sdk.ApiIrClient;
import ir.api.sdk.ApiIrConfig;
import ir.api.sdk.ApiResult;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * تطبیق شماره شبا و کد ملی بدون تاریخ تولد؛ اعتبارسنجی سریع و امن مالک حساب بانکی
 * برای فرآیندهای KYC، پرداخت، تسویه‌حساب و پذیرش مشتریان.
 */
public final class IbanMatchProService {

    private static final String URL = "https://s.api.ir/api/sw1/IbanMatchPro";

    private IbanMatchProService() {
    }

    /** مهلت پیش‌فرض این سرویس به ثانیه — استعلام سبک، از تنظیم سراسری */
    private static int defaultTimeout() {
        return ApiIrConfig.timeoutSeconds;
    }

    /**
     * @param nationalCode   کد ملی
     * @param iban           شماره شبا ۲۶ رقمی به فرمت IR000000000000000000000000
     * @param timeoutSeconds مهلت پاسخ به ثانیه؛ پیش‌فرض این سرویس ۳۰ ثانیه
     * @return مقدار data از نوع Boolean است (true یعنی تطابق دارد)
     */
    public static ApiResult<Boolean> post(String nationalCode, String iban, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("nationalCode", nationalCode);
        body.put("iban", iban);

        return ApiIrClient.send(URL, body, Boolean.class, timeoutSeconds);
    }

    /** نسخه‌ی کوتاه با مهلت پیش‌فرض این سرویس */
    public static ApiResult<Boolean> post(String nationalCode, String iban) {
        return post(nationalCode, iban, defaultTimeout());
    }
}

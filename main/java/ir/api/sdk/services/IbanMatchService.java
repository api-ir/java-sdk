/*
 * API.IR Java SDK
 * تطبیق کد ملی با شبا
 *
 * https://api.ir
 */

package ir.api.sdk.services;

import ir.api.sdk.ApiIrClient;
import ir.api.sdk.ApiIrConfig;
import ir.api.sdk.ApiResult;

import java.util.LinkedHashMap;
import java.util.Map;

/** با استعلام تطبیق کد ملی با شبا مطمئن شوید که شبای دریافتی متعلق به کد ملی مشتری است. */
public final class IbanMatchService {

    private static final String URL = "https://s.api.ir/api/sw1/IbanMatch";

    private IbanMatchService() {
    }

    /** مهلت پیش‌فرض این سرویس به ثانیه — استعلام سبک، از تنظیم سراسری */
    private static int defaultTimeout() {
        return ApiIrConfig.timeoutSeconds;
    }

    /**
     * @param nationalCode   کد ملی
     * @param birthDate      تاریخ تولد به فرمت 1370/1/1
     * @param iban           شماره شبا ۲۶ رقمی به فرمت IR000000000000000000000000
     * @param timeoutSeconds مهلت پاسخ به ثانیه؛ پیش‌فرض این سرویس ۳۰ ثانیه
     * @return مقدار data از نوع Boolean است (true یعنی تطابق دارد)
     */
    public static ApiResult<Boolean> post(
            String nationalCode, String birthDate, String iban, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("nationalCode", nationalCode);
        body.put("birthDate", birthDate);
        body.put("iban", iban);

        return ApiIrClient.send(URL, body, Boolean.class, timeoutSeconds);
    }

    /** نسخه‌ی کوتاه با مهلت پیش‌فرض این سرویس */
    public static ApiResult<Boolean> post(String nationalCode, String birthDate, String iban) {
        return post(nationalCode, birthDate, iban, defaultTimeout());
    }
}

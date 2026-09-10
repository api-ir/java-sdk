/*
 * API.IR Java SDK
 * تطبیق کد ملی با کارت بانکی
 *
 * https://api.ir
 */

package ir.api.sdk.services;

import ir.api.sdk.ApiIrClient;
import ir.api.sdk.ApiIrConfig;
import ir.api.sdk.ApiResult;

import java.util.LinkedHashMap;
import java.util.Map;

/** با تطبیق کد ملی با کارت بانکی، از دریافت صحیح کارت متعلق به مشتری مطمئن شوید. */
public final class CardMatchService {

    private static final String URL = "https://s.api.ir/api/sw1/CardMatch";

    private CardMatchService() {
    }

    /** مهلت پیش‌فرض این سرویس به ثانیه — استعلام سبک، از تنظیم سراسری */
    private static int defaultTimeout() {
        return ApiIrConfig.timeoutSeconds;
    }

    /**
     * @param nationalCode   کد ملی
     * @param birthDate      تاریخ تولد به فرمت 1370/1/1
     * @param cardNumber     شماره کارت بانکی
     * @param timeoutSeconds مهلت پاسخ به ثانیه؛ پیش‌فرض این سرویس ۳۰ ثانیه
     * @return مقدار data از نوع Boolean است (true یعنی تطابق دارد)
     */
    public static ApiResult<Boolean> post(
            String nationalCode, String birthDate, String cardNumber, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("nationalCode", nationalCode);
        body.put("birthDate", birthDate);
        body.put("cardNumber", cardNumber);

        return ApiIrClient.send(URL, body, Boolean.class, timeoutSeconds);
    }

    /** نسخه‌ی کوتاه با مهلت پیش‌فرض این سرویس */
    public static ApiResult<Boolean> post(String nationalCode, String birthDate, String cardNumber) {
        return post(nationalCode, birthDate, cardNumber, defaultTimeout());
    }
}

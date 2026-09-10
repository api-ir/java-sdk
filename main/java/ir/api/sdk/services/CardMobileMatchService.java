/*
 * API.IR Java SDK
 * تطبیق کارت بانکی با موبایل
 *
 * https://api.ir
 */

package ir.api.sdk.services;

import ir.api.sdk.ApiIrClient;
import ir.api.sdk.ApiIrConfig;
import ir.api.sdk.ApiResult;

import java.util.LinkedHashMap;
import java.util.Map;

/** با تطبیق موبایل با کارت بانکی، از دریافت صحیح کارت متعلق به مشتری مطمئن شوید. */
public final class CardMobileMatchService {

    private static final String URL = "https://s.api.ir/api/sw1/CardMobileMatch";

    private CardMobileMatchService() {
    }

    /** مهلت پیش‌فرض این سرویس به ثانیه — استعلام سبک، از تنظیم سراسری */
    private static int defaultTimeout() {
        return ApiIrConfig.timeoutSeconds;
    }

    /**
     * @param mobile         موبایل با فرمت 09120001111
     * @param cardNumber     شماره کارت بانکی
     * @param timeoutSeconds مهلت پاسخ به ثانیه؛ پیش‌فرض این سرویس ۳۰ ثانیه
     * @return مقدار data از نوع Boolean است (true یعنی تطابق دارد)
     */
    public static ApiResult<Boolean> post(String mobile, String cardNumber, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("mobile", mobile);
        body.put("cardNumber", cardNumber);

        return ApiIrClient.send(URL, body, Boolean.class, timeoutSeconds);
    }

    /** نسخه‌ی کوتاه با مهلت پیش‌فرض این سرویس */
    public static ApiResult<Boolean> post(String mobile, String cardNumber) {
        return post(mobile, cardNumber, defaultTimeout());
    }
}

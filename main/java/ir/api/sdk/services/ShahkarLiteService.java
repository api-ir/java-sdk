/*
 * API.IR Java SDK
 * احراز هویت شاهکار Lite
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
 * نسخه‌ی Lite شاهکار: تطبیق کد ملی با شماره موبایل. تفاوت آن با نسخه‌ی اصلی در قیمت و
 * نوع ارسال دیتا است و مناسب کسب‌وکارهای کوچک است.
 */
public final class ShahkarLiteService {

    private static final String URL = "https://s.api.ir/api/sw1/ShahkarLite";

    private ShahkarLiteService() {
    }

    /** مهلت پیش‌فرض این سرویس به ثانیه — استعلام سبک، از تنظیم سراسری */
    private static int defaultTimeout() {
        return ApiIrConfig.timeoutSeconds;
    }

    /**
     * @param nationalCode   کد ملی
     * @param mobile         موبایل با فرمت 09120001111
     * @param timeoutSeconds مهلت پاسخ به ثانیه؛ پیش‌فرض این سرویس ۳۰ ثانیه
     * @return مقدار data از نوع Boolean است (true یعنی تطابق دارد)
     */
    public static ApiResult<Boolean> post(String nationalCode, String mobile, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("nationalCode", nationalCode);
        body.put("mobile", mobile);

        return ApiIrClient.send(URL, body, Boolean.class, timeoutSeconds);
    }

    /** نسخه‌ی کوتاه با مهلت پیش‌فرض این سرویس */
    public static ApiResult<Boolean> post(String nationalCode, String mobile) {
        return post(nationalCode, mobile, defaultTimeout());
    }
}

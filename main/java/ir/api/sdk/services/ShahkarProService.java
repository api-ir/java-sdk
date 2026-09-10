/*
 * API.IR Java SDK
 * احراز هویت شاهکار Pro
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
 * شاهکار پرو: تطبیق کد ملی با شماره موبایل با معماری ارتباطی پایدارتر، مناسب سازمان‌ها و
 * کسب‌وکارهای بزرگ. امکان استعلام شناسه ملی و سیم‌کارت اشخاص حقوقی را نیز دارد.
 */
public final class ShahkarProService {

    private static final String URL = "https://s.api.ir/api/sw1/ShahkarPro";

    private ShahkarProService() {
    }

    /** مهلت پیش‌فرض این سرویس به ثانیه — استعلام سبک، از تنظیم سراسری */
    private static int defaultTimeout() {
        return ApiIrConfig.timeoutSeconds;
    }

    /**
     * @param nationalCode   کد ملی یا شناسه ملی
     * @param mobile         موبایل با فرمت 09120001111
     * @param isCompany      حقوقی یا حقیقی
     * @param timeoutSeconds مهلت پاسخ به ثانیه؛ پیش‌فرض این سرویس ۳۰ ثانیه
     * @return مقدار data از نوع Boolean است (true یعنی تطابق دارد)
     */
    public static ApiResult<Boolean> post(
            String nationalCode, String mobile, boolean isCompany, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("nationalCode", nationalCode);
        body.put("mobile", mobile);
        body.put("isCompany", isCompany);

        return ApiIrClient.send(URL, body, Boolean.class, timeoutSeconds);
    }

    /** نسخه‌ی کوتاه با مهلت پیش‌فرض این سرویس */
    public static ApiResult<Boolean> post(String nationalCode, String mobile, boolean isCompany) {
        return post(nationalCode, mobile, isCompany, defaultTimeout());
    }

    /** نسخه‌ی کوتاه برای شخص حقیقی (isCompany = false) */
    public static ApiResult<Boolean> post(String nationalCode, String mobile) {
        return post(nationalCode, mobile, false);
    }
}

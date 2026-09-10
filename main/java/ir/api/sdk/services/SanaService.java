/*
 * API.IR Java SDK
 * استعلام سامانه ثنا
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
 * با دریافت کد ملی یا شناسه ملی، وضعیت داشتن یا نداشتن شماره ثنا را استعلام می‌کند؛
 * برای تایید ثبت‌نام در سامانه ثنا.
 */
public final class SanaService {

    private static final String URL = "https://s.api.ir/api/sw1/Sana";

    private SanaService() {
    }

    /** مهلت پیش‌فرض این سرویس به ثانیه — استعلام سبک، از تنظیم سراسری */
    private static int defaultTimeout() {
        return ApiIrConfig.timeoutSeconds;
    }

    /**
     * @param nationalCode   کد ملی یا شناسه ملی
     * @param isCompany      حقوقی یا حقیقی
     * @param timeoutSeconds مهلت پاسخ به ثانیه؛ پیش‌فرض این سرویس ۳۰ ثانیه
     * @return مقدار data از نوع Boolean است (true یعنی شماره ثنا دارد)
     */
    public static ApiResult<Boolean> post(String nationalCode, boolean isCompany, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("nationalCode", nationalCode);
        body.put("isCompany", isCompany);

        return ApiIrClient.send(URL, body, Boolean.class, timeoutSeconds);
    }

    /** نسخه‌ی کوتاه با مهلت پیش‌فرض این سرویس */
    public static ApiResult<Boolean> post(String nationalCode, boolean isCompany) {
        return post(nationalCode, isCompany, defaultTimeout());
    }

    /** نسخه‌ی کوتاه برای شخص حقیقی (isCompany = false) */
    public static ApiResult<Boolean> post(String nationalCode) {
        return post(nationalCode, false);
    }
}

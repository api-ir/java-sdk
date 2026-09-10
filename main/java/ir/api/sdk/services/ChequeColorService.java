/*
 * API.IR Java SDK
 * استعلام رنگ چک صیادی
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
 * استعلام رنگ چک: پیش از دریافت چک، اعتبار مالی صادرکننده را با وضعیت رنگی و قابل‌فهم
 * بررسی کنید و میزان ریسک معامله را بسنجید.
 */
public final class ChequeColorService {

    private static final String URL = "https://s.api.ir/api/sw1/ChequeColor";

    private ChequeColorService() {
    }

    /** مهلت پیش‌فرض این سرویس به ثانیه — استعلام سبک، از تنظیم سراسری */
    private static int defaultTimeout() {
        return ApiIrConfig.timeoutSeconds;
    }

    /**
     * ساختار data در پاسخ استعلام رنگ چک
     *
     * @param chequeColor     نام رنگ چک
     * @param chequeColorCode کد رنگ: سفید=1 زرد=2 نارنجی=3 قهوه‌ای=4 قرمز=5
     */
    public record ChequeColorData(
            String chequeColor,
            int chequeColorCode) {
    }

    /**
     * @param nationalCode   کد ملی یا شناسه ملی
     * @param isCompany      حقوقی یا حقیقی
     * @param timeoutSeconds مهلت پاسخ به ثانیه؛ پیش‌فرض این سرویس ۳۰ ثانیه
     * @return مقدار data از نوع {@link ChequeColorData} است
     */
    public static ApiResult<ChequeColorData> post(String nationalCode, boolean isCompany, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("nationalCode", nationalCode);
        body.put("isCompany", isCompany);

        return ApiIrClient.send(URL, body, ChequeColorData.class, timeoutSeconds);
    }

    /** نسخه‌ی کوتاه با مهلت پیش‌فرض این سرویس */
    public static ApiResult<ChequeColorData> post(String nationalCode, boolean isCompany) {
        return post(nationalCode, isCompany, defaultTimeout());
    }

    /** نسخه‌ی کوتاه برای شخص حقیقی (isCompany = false) */
    public static ApiResult<ChequeColorData> post(String nationalCode) {
        return post(nationalCode, false);
    }
}

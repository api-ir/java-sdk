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

/** استعلام داشتن یا نداشتن شماره ثنا برای شخص حقیقی یا حقوقی */
public final class SanaService {

    private static final String URL = "https://s.api.ir/api/sw1/Sana";

    private SanaService() {
    }

    /**
     * استعلام داشتن یا نداشتن شماره ثنا برای شخص حقیقی یا حقوقی
     *
     * @param nationalCode   کد ملی یا شناسه ملی
     * @param isCompany      شخص حقوقی true و شخص حقیقی false
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return مقدار data() برابر true یعنی ثبت‌نام ثنا دارد
     */
    public static ApiResult<Boolean> post(String nationalCode, boolean isCompany, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("nationalCode", nationalCode);
        body.put("isCompany", isCompany);

        return ApiIrClient.send(URL, body, Boolean.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @param nationalCode کد ملی یا شناسه ملی
     * @param isCompany    شخص حقوقی true و شخص حقیقی false
     * @return مقدار data() برابر true یعنی ثبت‌نام ثنا دارد
     */
    public static ApiResult<Boolean> post(String nationalCode, boolean isCompany) {
        return post(nationalCode, isCompany, ApiIrConfig.timeoutSeconds);
    }
}

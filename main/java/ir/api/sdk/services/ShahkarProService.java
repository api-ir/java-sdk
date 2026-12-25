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

/** نسخه Pro شاهکار با پایداری بالاتر، مناسب سازمان‌ها و کسب‌وکارهای بزرگ */
public final class ShahkarProService {

    private static final String URL = "https://s.api.ir/api/sw1/ShahkarPro";

    private ShahkarProService() {
    }

    /**
     * نسخه Pro شاهکار با پایداری بالاتر، مناسب سازمان‌ها و کسب‌وکارهای بزرگ
     *
     * @param nationalCode   کد ملی یا شناسه ملی
     * @param mobile         شماره موبایل با قالب 09120001111
     * @param isCompany      شخص حقوقی true و شخص حقیقی false
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return مقدار data() برابر true یعنی تطابق دارد
     */
    public static ApiResult<Boolean> post(String nationalCode, String mobile, boolean isCompany, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("nationalCode", nationalCode);
        body.put("mobile", mobile);
        body.put("isCompany", isCompany);

        return ApiIrClient.send(URL, body, Boolean.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @param nationalCode کد ملی یا شناسه ملی
     * @param mobile       شماره موبایل با قالب 09120001111
     * @param isCompany    شخص حقوقی true و شخص حقیقی false
     * @return مقدار data() برابر true یعنی تطابق دارد
     */
    public static ApiResult<Boolean> post(String nationalCode, String mobile, boolean isCompany) {
        return post(nationalCode, mobile, isCompany, ApiIrConfig.timeoutSeconds);
    }
}

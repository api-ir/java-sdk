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

/** نسخه Lite شاهکار؛ تطبیق کد ملی با موبایل، مناسب کسب‌وکارهای کوچک */
public final class ShahkarLiteService {

    private static final String URL = "https://s.api.ir/api/sw1/ShahkarLite";

    private ShahkarLiteService() {
    }

    /**
     * نسخه Lite شاهکار؛ تطبیق کد ملی با موبایل، مناسب کسب‌وکارهای کوچک
     *
     * @param nationalCode   کد ملی
     * @param mobile         شماره موبایل با قالب 09120001111
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return مقدار data() برابر true یعنی تطابق دارد
     */
    public static ApiResult<Boolean> post(String nationalCode, String mobile, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("nationalCode", nationalCode);
        body.put("mobile", mobile);

        return ApiIrClient.send(URL, body, Boolean.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @param nationalCode کد ملی
     * @param mobile       شماره موبایل با قالب 09120001111
     * @return مقدار data() برابر true یعنی تطابق دارد
     */
    public static ApiResult<Boolean> post(String nationalCode, String mobile) {
        return post(nationalCode, mobile, ApiIrConfig.timeoutSeconds);
    }
}

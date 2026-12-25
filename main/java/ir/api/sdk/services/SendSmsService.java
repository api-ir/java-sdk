/*
 * API.IR Java SDK
 * ارسال پیامک خدماتی
 *
 * https://api.ir
 */
package ir.api.sdk.services;

import ir.api.sdk.ApiIrClient;
import ir.api.sdk.ApiIrConfig;
import ir.api.sdk.ApiResult;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** ارسال انواع پیامک با خط اختصاصی و خدماتی به فهرستی از شماره‌ها */
public final class SendSmsService {

    private static final String URL = "https://s.api.ir/api/sw1/SendSms";

    private SendSmsService() {
    }

    /**
     * ارسال انواع پیامک با خط اختصاصی و خدماتی به فهرستی از شماره‌ها
     *
     * @param message        متن پیامک
     * @param mobiles        فهرست شماره‌های موبایل
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return نتیجه در data()
     */
    public static ApiResult<Integer> post(String message, List<String> mobiles, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("message", message);
        body.put("mobiles", mobiles);

        return ApiIrClient.send(URL, body, Integer.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @param message متن پیامک
     * @param mobiles فهرست شماره‌های موبایل
     * @return نتیجه در data()
     */
    public static ApiResult<Integer> post(String message, List<String> mobiles) {
        return post(message, mobiles, ApiIrConfig.timeoutSeconds);
    }
}

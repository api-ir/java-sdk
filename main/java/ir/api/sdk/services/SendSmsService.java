/*
 * API.IR Java SDK
 * ارسال پیامک خدماتی
 *
 * https://api.ir
 */

package ir.api.sdk.services;

import ir.api.sdk.ApiIrClient;
import ir.api.sdk.ApiResult;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** ارسال انواع پیامک به تمامی شماره‌ها با خط اختصاصی و خدماتی. */
public final class SendSmsService {

    private static final String URL = "https://s.api.ir/api/sw1/SendSms";

    private SendSmsService() {
    }

    /** مهلت پیش‌فرض این سرویس به ثانیه — ارسال گروهی به فهرستی از شماره‌ها */
    private static int defaultTimeout() {
        return 120;
    }

    /**
     * @param message        متن پیامک
     * @param mobiles        موبایل‌ها به‌صورت لیست
     * @param timeoutSeconds مهلت پاسخ به ثانیه؛ پیش‌فرض این سرویس ۱۲۰ ثانیه
     * @return مقدار data از نوع Integer است
     */
    public static ApiResult<Integer> post(String message, List<String> mobiles, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("message", message);
        body.put("mobiles", mobiles);

        return ApiIrClient.send(URL, body, Integer.class, timeoutSeconds);
    }

    /** نسخه‌ی کوتاه با مهلت پیش‌فرض این سرویس */
    public static ApiResult<Integer> post(String message, List<String> mobiles) {
        return post(message, mobiles, defaultTimeout());
    }
}

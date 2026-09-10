/*
 * API.IR Java SDK
 * وب سرویس تماس تلفنی
 *
 * https://api.ir
 */

package ir.api.sdk.services;

import ir.api.sdk.ApiIrClient;
import ir.api.sdk.ApiResult;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * برقراری تماس با مشتری و اعلام پیام‌های طولانی از طریق تماس. تماس تلفنی بلک‌لیست ندارد
 * و به تمامی شماره‌های ثابت و همراه قابل ارسال است.
 */
public final class CallService {

    private static final String URL = "https://s.api.ir/api/sw1/Call";

    private CallService() {
    }

    /** مهلت پیش‌فرض این سرویس به ثانیه — ارسال گروهی به فهرستی از شماره‌ها، پردازش زمان‌بر */
    private static int defaultTimeout() {
        return 120;
    }

    /**
     * @param voiceID        شناسه فایل صوتی
     * @param numbers        لیستی از شماره موبایل‌ها یا تلفن‌های ثابت
     * @param timeoutSeconds مهلت پاسخ به ثانیه؛ پیش‌فرض این سرویس ۱۲۰ ثانیه
     * @return مقدار data از نوع Boolean است
     */
    public static ApiResult<Boolean> post(String voiceID, List<String> numbers, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("voiceID", voiceID);
        body.put("numbers", numbers);

        return ApiIrClient.send(URL, body, Boolean.class, timeoutSeconds);
    }

    /** نسخه‌ی کوتاه با مهلت پیش‌فرض این سرویس */
    public static ApiResult<Boolean> post(String voiceID, List<String> numbers) {
        return post(voiceID, numbers, defaultTimeout());
    }
}

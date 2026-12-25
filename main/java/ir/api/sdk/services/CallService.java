/*
 * API.IR Java SDK
 * وب سرویس تماس تلفنی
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

/** برقراری تماس تلفنی و پخش پیام صوتی برای فهرستی از شماره‌ها */
public final class CallService {

    private static final String URL = "https://s.api.ir/api/sw1/Call";

    private CallService() {
    }

    /**
     * برقراری تماس تلفنی و پخش پیام صوتی برای فهرستی از شماره‌ها
     *
     * @param voiceID        شناسه فایل صوتی
     * @param numbers        فهرست شماره‌های موبایل یا تلفن ثابت
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return مقدار data() برابر true یعنی تماس ثبت شد
     */
    public static ApiResult<Boolean> post(String voiceID, List<String> numbers, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("voiceID", voiceID);
        body.put("numbers", numbers);

        return ApiIrClient.send(URL, body, Boolean.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @param voiceID شناسه فایل صوتی
     * @param numbers فهرست شماره‌های موبایل یا تلفن ثابت
     * @return مقدار data() برابر true یعنی تماس ثبت شد
     */
    public static ApiResult<Boolean> post(String voiceID, List<String> numbers) {
        return post(voiceID, numbers, ApiIrConfig.timeoutSeconds);
    }
}

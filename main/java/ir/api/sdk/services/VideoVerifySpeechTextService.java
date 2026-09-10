/*
 * API.IR Java SDK
 * دریافت متن تصادفی ورودی احراز ویدئویی
 *
 * https://api.ir
 */

package ir.api.sdk.services;

import ir.api.sdk.ApiIrClient;
import ir.api.sdk.ApiIrConfig;
import ir.api.sdk.ApiResult;

import java.util.Map;

/** با هر بار اجرا، متنی تصادفی برای خواندن در احراز ویدئویی تولید می‌کند. */
public final class VideoVerifySpeechTextService {

    private static final String URL = "https://s.api.ir/api/sw1/VideoVerifySpeechText";

    private VideoVerifySpeechTextService() {
    }

    /** مهلت پیش‌فرض این سرویس به ثانیه — تولید یک متن کوتاه، از تنظیم سراسری */
    private static int defaultTimeout() {
        return ApiIrConfig.timeoutSeconds;
    }

    /**
     * این سرویس ورودی ندارد و بدنه‌ی {@code {}} ارسال می‌شود.
     *
     * @param timeoutSeconds مهلت پاسخ به ثانیه؛ پیش‌فرض این سرویس ۳۰ ثانیه
     * @return مقدار data از نوع String است (متن تصادفی)
     */
    public static ApiResult<String> post(int timeoutSeconds) {
        Map<String, Object> body = Map.of();

        return ApiIrClient.send(URL, body, String.class, timeoutSeconds);
    }

    /** نسخه‌ی کوتاه با مهلت پیش‌فرض این سرویس */
    public static ApiResult<String> post() {
        return post(defaultTimeout());
    }
}

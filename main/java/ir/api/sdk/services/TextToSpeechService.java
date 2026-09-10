/*
 * API.IR Java SDK
 * تبدیل متن به صوت با هوش مصنوعی بومی
 *
 * https://api.ir
 */

package ir.api.sdk.services;

import ir.api.sdk.ApiIrClient;
import ir.api.sdk.ApiResult;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * تبدیل متن‌های کوتاه به صوت با هوش مصنوعی. این هوش مصنوعی بومی است، در اینترنت ملی هم
 * کار می‌کند و به ارتباط بین‌المللی وابسته نیست.
 */
public final class TextToSpeechService {

    private static final String URL = "https://s.api.ir/api/sw1/TextToSpeech";

    private TextToSpeechService() {
    }

    /** مهلت پیش‌فرض این سرویس به ثانیه — تولید صوت با هوش مصنوعی، پردازش زمان‌بر */
    private static int defaultTimeout() {
        return 120;
    }

    /**
     * @param text           متن پیام
     * @param male           صدای گوینده آقا باشد یا خیر؟
     * @param ttsEngine      موتور هوشمند=1 موتور با هوش مصنوعی بومی=2 هوش مصنوعی خارجی=3
     * @param timeoutSeconds مهلت پاسخ به ثانیه؛ پیش‌فرض این سرویس ۱۲۰ ثانیه
     * @return مقدار data از نوع String است
     */
    public static ApiResult<String> post(String text, boolean male, int ttsEngine, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("text", text);
        body.put("male", male);
        body.put("ttsEngine", ttsEngine);

        return ApiIrClient.send(URL, body, String.class, timeoutSeconds);
    }

    /** نسخه‌ی کوتاه با مهلت پیش‌فرض این سرویس */
    public static ApiResult<String> post(String text, boolean male, int ttsEngine) {
        return post(text, male, ttsEngine, defaultTimeout());
    }
}

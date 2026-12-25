/*
 * API.IR Java SDK
 * تبدیل متن به صوت با هوش مصنوعی بومی
 *
 * https://api.ir
 */
package ir.api.sdk.services;

import ir.api.sdk.ApiIrClient;
import ir.api.sdk.ApiIrConfig;
import ir.api.sdk.ApiResult;

import java.util.LinkedHashMap;
import java.util.Map;

/** تبدیل متن کوتاه به صوت با هوش مصنوعی بومی */
public final class TextToSpeechService {

    private static final String URL = "https://s.api.ir/api/sw1/TextToSpeech";

    private TextToSpeechService() {
    }

    /**
     * تبدیل متن کوتاه به صوت با هوش مصنوعی بومی
     *
     * @param text           متن کوتاه برای تبدیل به صوت
     * @param male           صدای گوینده‌ی آقا true و خانم false
     * @param ttsEngine      موتور تبدیل؛ مقدارها در نکته آمده است
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return نتیجه در data()
     */
    public static ApiResult<String> post(String text, boolean male, int ttsEngine, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("text", text);
        body.put("male", male);
        body.put("ttsEngine", ttsEngine);

        return ApiIrClient.send(URL, body, String.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @param text      متن کوتاه برای تبدیل به صوت
     * @param male      صدای گوینده‌ی آقا true و خانم false
     * @param ttsEngine موتور تبدیل؛ مقدارها در نکته آمده است
     * @return نتیجه در data()
     */
    public static ApiResult<String> post(String text, boolean male, int ttsEngine) {
        return post(text, male, ttsEngine, ApiIrConfig.timeoutSeconds);
    }
}

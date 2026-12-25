/*
 * API.IR Java SDK
 * احراز ویدئویی بایومتریک
 *
 * https://api.ir
 */
package ir.api.sdk.services;

import com.fasterxml.jackson.annotation.JsonProperty;
import ir.api.sdk.ApiIrClient;
import ir.api.sdk.ApiIrConfig;
import ir.api.sdk.ApiResult;

/** احراز هویت بایومتریک ویدئویی با تطبیق چهره، زنده‌سنجی و گفتار */
public final class VideoVerifyService {

    private static final String URL = "https://s.api.ir/api/sw1/VideoVerify";

    private VideoVerifyService() {
    }

    /**
     * ورودی سرویس VideoVerify؛ مقدار اختیاری می‌تواند null باشد
     *
     * @param nationalCode      کد ملی
     * @param birthDate         تاریخ تولد شمسی با قالب 1370/1/1
     * @param serialNumber      سریال پشت کارت ملی یا کد رهگیری رسید آن؛ دست‌کم ۵ نویسه
     * @param videoBase64       ویدئوی سلفی با قالب Base64، حداکثر ۵ مگابایت
     * @param speechText        متنی که کاربر هنگام ضبط ویدئو می‌خواند؛ دست‌کم ۱۰ نویسه
     * @param matchingThreshold حد آستانه‌ی تطبیق چهره
     * @param livenessThreshold حد آستانه‌ی زنده‌سنجی
     * @param speechThreshold   حد آستانه‌ی تطبیق گفتار
     */
    public record VideoVerifyRequest(
            String nationalCode,
            String birthDate,
            String serialNumber,
            String videoBase64,
            String speechText,
            Integer matchingThreshold,
            Integer livenessThreshold,
            Integer speechThreshold) {

        /** ساخت ورودی فقط با مقدارهای اجباری */
        public static VideoVerifyRequest of(
                String nationalCode,
                String birthDate,
                String serialNumber,
                String videoBase64,
                String speechText) {
            return new VideoVerifyRequest(
                    nationalCode, birthDate, serialNumber, videoBase64, speechText, null, null, null);
        }
    }

    /**
     * نتیجه‌ی احراز ویدئویی بایومتریک
     *
     * @param matchingScore   میزان تطبیق چهره
     * @param isMatch         تطبیق
     * @param livenessScore   میزان تطبیق زنده سنجی
     * @param isLiveness      زنده بودن
     * @param speechScore     میزان تطبیق گفتار
     * @param isSpeechMatched تطبیق گفتار
     * @param isPassed        نتیجه نهایی
     */
    public record VideoVerifyData(
            int matchingScore,
            @JsonProperty("isMatch") boolean isMatch,
            int livenessScore,
            @JsonProperty("isLiveness") boolean isLiveness,
            int speechScore,
            @JsonProperty("isSpeechMatched") boolean isSpeechMatched,
            @JsonProperty("isPassed") boolean isPassed) {
    }

    /**
     * احراز هویت بایومتریک ویدئویی با تطبیق چهره، زنده‌سنجی و گفتار
     *
     * @param request        ورودی سرویس
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return نتیجه در data()، مثل data().isPassed()
     */
    public static ApiResult<VideoVerifyData> post(VideoVerifyRequest request, int timeoutSeconds) {
        return ApiIrClient.send(URL, request, VideoVerifyData.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @param request ورودی سرویس
     * @return نتیجه در data()، مثل data().isPassed()
     */
    public static ApiResult<VideoVerifyData> post(VideoVerifyRequest request) {
        return post(request, ApiIrConfig.timeoutSeconds);
    }
}

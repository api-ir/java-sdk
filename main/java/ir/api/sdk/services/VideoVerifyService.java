/*
 * API.IR Java SDK
 * احراز ویدئویی بایومتریک
 *
 * https://api.ir
 */

package ir.api.sdk.services;

import com.fasterxml.jackson.annotation.JsonProperty;

import ir.api.sdk.ApiIrClient;
import ir.api.sdk.ApiResult;

/**
 * احراز هویت بایومتریک +Live: فیلم کوتاه از چهره‌ی فرد با اطلاعات هویتی و تصویر کارت ملی
 * مقایسه می‌شود، زنده‌سنجی انجام می‌شود و تطبیق متن خوانده‌شده نیز بررسی می‌گردد.
 */
public final class VideoVerifyService {

    private static final String URL = "https://s.api.ir/api/sw1/VideoVerify";

    private VideoVerifyService() {
    }

    /** مهلت پیش‌فرض این سرویس به ثانیه — ارسال ویدئوی Base64 (تا ۵ مگابایت) و پردازش بایومتریک زمان‌بر */
    private static int defaultTimeout() {
        return 180;
    }

    /**
     * ورودی سرویس احراز ویدئویی (بیش از پنج پارامتر → record ورودی).
     * نام هر جزء دقیقاً همان کلید JSON در OpenAPI است.
     *
     * @param nationalCode      کد ملی
     * @param birthDate         تاریخ تولد به فرمت 1370/1/1
     * @param serialNumber      سریال پشت کارت ملی یا رهگیری رسید کارت ملی (حداقل ۵ نویسه)
     * @param videoBase64       ویدئوی سلفی کاربر به‌صورت Base64 و حداکثر ۵ مگابایت
     * @param speechText        متن تصادفی که فرد هنگام ضبط می‌خواند؛ از VideoVerifySpeechText دریافت کنید (حداقل ۱۰ نویسه)
     * @param matchingThreshold حد آستانه‌ی تطبیق چهره (اختیاری؛ پیش‌فرض ۸۰)
     * @param livenessThreshold حد آستانه‌ی زنده‌سنجی (اختیاری؛ پیش‌فرض ۸۰)
     * @param speechThreshold   حد آستانه‌ی تطبیق گفتار (اختیاری؛ پیش‌فرض ۵۰)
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

        /** ساخت ورودی با حد آستانه‌های پیش‌فرض OpenAPI (۸۰ / ۸۰ / ۵۰) */
        public static VideoVerifyRequest of(
                String nationalCode, String birthDate, String serialNumber,
                String videoBase64, String speechText) {
            return new VideoVerifyRequest(
                    nationalCode, birthDate, serialNumber, videoBase64, speechText, 80, 80, 50);
        }
    }

    /**
     * ساختار data در پاسخ احراز ویدئویی
     *
     * @param matchingScore   میزان تطبیق چهره
     * @param isMatch         تطبیق چهره
     * @param livenessScore   میزان تطبیق زنده‌سنجی
     * @param isLiveness      زنده بودن
     * @param speechScore     میزان تطبیق گفتار
     * @param isSpeechMatched تطبیق گفتار
     * @param isPassed        نتیجه‌ی نهایی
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
     * @param request        ورودی سرویس؛ برای مقادیر پیش‌فرض از {@link VideoVerifyRequest#of} استفاده کنید
     * @param timeoutSeconds مهلت پاسخ به ثانیه؛ پیش‌فرض این سرویس ۱۸۰ ثانیه
     * @return مقدار data از نوع {@link VideoVerifyData} است
     */
    public static ApiResult<VideoVerifyData> post(VideoVerifyRequest request, int timeoutSeconds) {
        return ApiIrClient.send(URL, request, VideoVerifyData.class, timeoutSeconds);
    }

    /** نسخه‌ی کوتاه با مهلت پیش‌فرض این سرویس */
    public static ApiResult<VideoVerifyData> post(VideoVerifyRequest request) {
        return post(request, defaultTimeout());
    }
}

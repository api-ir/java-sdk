/*
 * API.IR Java SDK
 * سرویس دریافت لوکیشن با کدپستی
 *
 * https://api.ir
 */

package ir.api.sdk.services;

import com.fasterxml.jackson.annotation.JsonProperty;

import ir.api.sdk.ApiIrClient;
import ir.api.sdk.ApiIrConfig;
import ir.api.sdk.ApiResult;

import java.util.LinkedHashMap;
import java.util.Map;

/** استعلام و دریافت لوکیشن با کد پستی؛ برای تحویل و ارسال مرسولات پستی و راهنمایی پیک. */
public final class PostalCodeLocationService {

    private static final String URL = "https://s.api.ir/api/sw1/PostalCodeLocation";

    private PostalCodeLocationService() {
    }

    /** مهلت پیش‌فرض این سرویس به ثانیه — استعلام سبک، از تنظیم سراسری */
    private static int defaultTimeout() {
        return ApiIrConfig.timeoutSeconds;
    }

    /**
     * ساختار data در پاسخ دریافت لوکیشن با کدپستی
     *
     * @param mapUrl    لینک نمایش لوکیشن
     * @param lat       عرض جغرافیایی
     * @param longitude طول جغرافیایی — کلید JSON آن {@code long} است (کلمه‌ی رزروشده در جاوا)
     */
    public record PostalCodeLocationData(
            String mapUrl,
            double lat,
            @JsonProperty("long") double longitude) {
    }

    /**
     * @param postalCode     کد پستی
     * @param timeoutSeconds مهلت پاسخ به ثانیه؛ پیش‌فرض این سرویس ۳۰ ثانیه
     * @return مقدار data از نوع {@link PostalCodeLocationData} است
     */
    public static ApiResult<PostalCodeLocationData> post(String postalCode, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("postalCode", postalCode);

        return ApiIrClient.send(URL, body, PostalCodeLocationData.class, timeoutSeconds);
    }

    /** نسخه‌ی کوتاه با مهلت پیش‌فرض این سرویس */
    public static ApiResult<PostalCodeLocationData> post(String postalCode) {
        return post(postalCode, defaultTimeout());
    }
}

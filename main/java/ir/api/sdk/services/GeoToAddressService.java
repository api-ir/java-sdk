/*
 * API.IR Java SDK
 * تبدیل لوکیشن به آدرس
 *
 * https://api.ir
 */

package ir.api.sdk.services;

import ir.api.sdk.ApiIrClient;
import ir.api.sdk.ApiIrConfig;
import ir.api.sdk.ApiResult;

import java.util.LinkedHashMap;
import java.util.Map;

/** با دریافت مختصات Latitude و Longitude، استان، شهر و آدرس نقطه را برمی‌گرداند. */
public final class GeoToAddressService {

    private static final String URL = "https://s.api.ir/api/sw1/GeoToAddress";

    private GeoToAddressService() {
    }

    /** مهلت پیش‌فرض این سرویس به ثانیه — استعلام سبک، از تنظیم سراسری */
    private static int defaultTimeout() {
        return ApiIrConfig.timeoutSeconds;
    }

    /**
     * ساختار data در پاسخ تبدیل لوکیشن به آدرس
     *
     * @param province استان
     * @param city     شهر
     * @param address  آدرس
     */
    public record GeoToAddressData(
            String province,
            String city,
            String address) {
    }

    /**
     * @param latitude       طول جغرافیایی (Latitude)
     * @param longitude      عرض جغرافیایی (Longitude)
     * @param timeoutSeconds مهلت پاسخ به ثانیه؛ پیش‌فرض این سرویس ۳۰ ثانیه
     * @return مقدار data از نوع {@link GeoToAddressData} است
     */
    public static ApiResult<GeoToAddressData> post(double latitude, double longitude, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("latitude", latitude);
        body.put("longitude", longitude);

        return ApiIrClient.send(URL, body, GeoToAddressData.class, timeoutSeconds);
    }

    /** نسخه‌ی کوتاه با مهلت پیش‌فرض این سرویس */
    public static ApiResult<GeoToAddressData> post(double latitude, double longitude) {
        return post(latitude, longitude, defaultTimeout());
    }
}

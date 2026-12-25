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

/** تبدیل مختصات جغرافیایی به استان، شهر و آدرس */
public final class GeoToAddressService {

    private static final String URL = "https://s.api.ir/api/sw1/GeoToAddress";

    private GeoToAddressService() {
    }

    /**
     * نتیجه‌ی تبدیل لوکیشن به آدرس
     *
     * @param province استان
     * @param city     شهر
     * @param address  آدرس
     */
    public record GeoToAddressData(String province, String city, String address) {
    }

    /**
     * تبدیل مختصات جغرافیایی به استان، شهر و آدرس
     *
     * @param latitude       مختصات Latitude
     * @param longitude      مختصات Longitude
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return نتیجه در data()، مثل data().city()
     */
    public static ApiResult<GeoToAddressData> post(double latitude, double longitude, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("latitude", latitude);
        body.put("longitude", longitude);

        return ApiIrClient.send(URL, body, GeoToAddressData.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @param latitude  مختصات Latitude
     * @param longitude مختصات Longitude
     * @return نتیجه در data()، مثل data().city()
     */
    public static ApiResult<GeoToAddressData> post(double latitude, double longitude) {
        return post(latitude, longitude, ApiIrConfig.timeoutSeconds);
    }
}

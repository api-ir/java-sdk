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

/** دریافت موقعیت جغرافیایی یک کد پستی */
public final class PostalCodeLocationService {

    private static final String URL = "https://s.api.ir/api/sw1/PostalCodeLocation";

    private PostalCodeLocationService() {
    }

    /**
     * نتیجه‌ی سرویس دریافت لوکیشن با کدپستی
     *
     * @param mapUrl    لینک نمایش لوکیشن
     * @param lat       عرض جغرافیایی
     * @param longitude طول جغرافیایی
     */
    public record PostalCodeLocationData(String mapUrl, double lat, @JsonProperty("long") double longitude) {
    }

    /**
     * دریافت موقعیت جغرافیایی یک کد پستی
     *
     * @param postalCode     کد پستی ۱۰ رقمی
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return نتیجه در data()، مثل data().mapUrl()
     */
    public static ApiResult<PostalCodeLocationData> post(String postalCode, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("postalCode", postalCode);

        return ApiIrClient.send(URL, body, PostalCodeLocationData.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @param postalCode کد پستی ۱۰ رقمی
     * @return نتیجه در data()، مثل data().mapUrl()
     */
    public static ApiResult<PostalCodeLocationData> post(String postalCode) {
        return post(postalCode, ApiIrConfig.timeoutSeconds);
    }
}

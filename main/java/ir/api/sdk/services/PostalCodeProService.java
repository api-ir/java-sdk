/*
 * API.IR Java SDK
 * سرویس استعلام کدپستی نسخه Pro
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

/** استعلام آدرس دقیق کد پستی به‌همراه موقعیت جغرافیایی */
public final class PostalCodeProService {

    private static final String URL = "https://s.api.ir/api/sw1/PostalCodePro";

    private PostalCodeProService() {
    }

    /**
     * نتیجه‌ی سرویس استعلام کدپستی نسخه Pro
     *
     * @param province     استان
     * @param city         شهر
     * @param town         شهرستان / بخش
     * @param district     منطقه / ناحیه
     * @param street       خیابان اصلی
     * @param street2      خیابان فرعی / کوچه
     * @param number       پلاک
     * @param floor        طبقه
     * @param sideFloor    جهت طبقه (مثلاً شرقی یا غربی)
     * @param buildingName نام ساختمان
     * @param description  توضیحات تکمیلی
     * @param address      آدرس
     * @param mapUrl       لینک نمایش لوکیشن
     * @param lat          عرض جغرافیایی
     * @param longitude    طول جغرافیایی
     */
    public record PostalCodeProData(
            String province,
            String city,
            String town,
            String district,
            String street,
            String street2,
            String number,
            String floor,
            String sideFloor,
            String buildingName,
            String description,
            String address,
            String mapUrl,
            double lat,
            @JsonProperty("long") double longitude) {
    }

    /**
     * استعلام آدرس دقیق کد پستی به‌همراه موقعیت جغرافیایی
     *
     * @param postalCode     کد پستی ۱۰ رقمی
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return نتیجه در data()، مثل data().address()
     */
    public static ApiResult<PostalCodeProData> post(String postalCode, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("postalCode", postalCode);

        return ApiIrClient.send(URL, body, PostalCodeProData.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @param postalCode کد پستی ۱۰ رقمی
     * @return نتیجه در data()، مثل data().address()
     */
    public static ApiResult<PostalCodeProData> post(String postalCode) {
        return post(postalCode, ApiIrConfig.timeoutSeconds);
    }
}

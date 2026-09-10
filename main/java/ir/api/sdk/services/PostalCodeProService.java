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

/** استعلام آدرس دقیق یک کد پستی از پست به‌همراه لوکیشن (نسخه Pro). */
public final class PostalCodeProService {

    private static final String URL = "https://s.api.ir/api/sw1/PostalCodePro";

    private PostalCodeProService() {
    }

    /** مهلت پیش‌فرض این سرویس به ثانیه — استعلام سبک، از تنظیم سراسری */
    private static int defaultTimeout() {
        return ApiIrConfig.timeoutSeconds;
    }

    /**
     * ساختار data در پاسخ استعلام کدپستی Pro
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
     * @param longitude    طول جغرافیایی — کلید JSON آن {@code long} است (کلمه‌ی رزروشده در جاوا)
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
     * @param postalCode     کد پستی
     * @param timeoutSeconds مهلت پاسخ به ثانیه؛ پیش‌فرض این سرویس ۳۰ ثانیه
     * @return مقدار data از نوع {@link PostalCodeProData} است
     */
    public static ApiResult<PostalCodeProData> post(String postalCode, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("postalCode", postalCode);

        return ApiIrClient.send(URL, body, PostalCodeProData.class, timeoutSeconds);
    }

    /** نسخه‌ی کوتاه با مهلت پیش‌فرض این سرویس */
    public static ApiResult<PostalCodeProData> post(String postalCode) {
        return post(postalCode, defaultTimeout());
    }
}

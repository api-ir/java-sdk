/*
 * API.IR Java SDK
 * سرویس استعلام کدپستی
 *
 * https://api.ir
 */

package ir.api.sdk.services;

import ir.api.sdk.ApiIrClient;
import ir.api.sdk.ApiIrConfig;
import ir.api.sdk.ApiResult;

import java.util.LinkedHashMap;
import java.util.Map;

/** استعلام آدرس دقیق یک کد پستی از پست. */
public final class PostalCodeInfoService {

    private static final String URL = "https://s.api.ir/api/sw1/PostalCodeInfo";

    private PostalCodeInfoService() {
    }

    /** مهلت پیش‌فرض این سرویس به ثانیه — استعلام سبک، از تنظیم سراسری */
    private static int defaultTimeout() {
        return ApiIrConfig.timeoutSeconds;
    }

    /**
     * ساختار data در پاسخ استعلام کدپستی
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
     */
    public record PostalCodeInfoData(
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
            String address) {
    }

    /**
     * @param postalCode     کد پستی
     * @param timeoutSeconds مهلت پاسخ به ثانیه؛ پیش‌فرض این سرویس ۳۰ ثانیه
     * @return مقدار data از نوع {@link PostalCodeInfoData} است
     */
    public static ApiResult<PostalCodeInfoData> post(String postalCode, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("postalCode", postalCode);

        return ApiIrClient.send(URL, body, PostalCodeInfoData.class, timeoutSeconds);
    }

    /** نسخه‌ی کوتاه با مهلت پیش‌فرض این سرویس */
    public static ApiResult<PostalCodeInfoData> post(String postalCode) {
        return post(postalCode, defaultTimeout());
    }
}

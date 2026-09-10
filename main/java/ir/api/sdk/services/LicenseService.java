/*
 * API.IR Java SDK
 * استعلام اعتبار مجوز شغلی
 *
 * https://api.ir
 */

package ir.api.sdk.services;

import ir.api.sdk.ApiIrClient;
import ir.api.sdk.ApiIrConfig;
import ir.api.sdk.ApiResult;

import java.util.LinkedHashMap;
import java.util.Map;

/** استعلام اعتبار مجوز شغلی (پروانه کسب) شخصی یا شرکتی و اطمینان از معتبر بودن مجوز صنفی. */
public final class LicenseService {

    private static final String URL = "https://s.api.ir/api/sw1/License";

    private LicenseService() {
    }

    /** مهلت پیش‌فرض این سرویس به ثانیه — استعلام سبک، از تنظیم سراسری */
    private static int defaultTimeout() {
        return ApiIrConfig.timeoutSeconds;
    }

    /**
     * ساختار data در پاسخ استعلام مجوز شغلی
     *
     * @param title        عنوان مجوز
     * @param trackingCode کد پیگیری مجوز
     * @param isuuer       صادرکننده‌ی مجوز (املای فیلد دقیقاً مطابق OpenAPI)
     * @param fullName     نام کامل
     * @param fatherName   نام پدر
     * @param nationalCode کد ملی
     * @param phone        تلفن
     * @param issueDate    تاریخ صدور
     * @param expireDate   تاریخ انقضا
     * @param province     استان
     * @param city         شهر
     * @param address      آدرس
     * @param postalCode   کد پستی
     */
    public record LicenseData(
            String title,
            String trackingCode,
            String isuuer,
            String fullName,
            String fatherName,
            String nationalCode,
            String phone,
            String issueDate,
            String expireDate,
            String province,
            String city,
            String address,
            String postalCode) {
    }

    /**
     * @param trackingCode   کد پیگیری مجوز
     * @param timeoutSeconds مهلت پاسخ به ثانیه؛ پیش‌فرض این سرویس ۳۰ ثانیه
     * @return مقدار data از نوع {@link LicenseData} است
     */
    public static ApiResult<LicenseData> post(String trackingCode, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("trackingCode", trackingCode);

        return ApiIrClient.send(URL, body, LicenseData.class, timeoutSeconds);
    }

    /** نسخه‌ی کوتاه با مهلت پیش‌فرض این سرویس */
    public static ApiResult<LicenseData> post(String trackingCode) {
        return post(trackingCode, defaultTimeout());
    }
}

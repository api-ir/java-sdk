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

/** استعلام اعتبار مجوز شغلی (پروانه کسب) با کد پیگیری */
public final class LicenseService {

    private static final String URL = "https://s.api.ir/api/sw1/License";

    private LicenseService() {
    }

    /**
     * نتیجه‌ی استعلام اعتبار مجوز شغلی
     *
     * @param title        عنوان مجوز
     * @param trackingCode کد پیگیری مجوز
     * @param isuuer       صادر کننده مجوز
     * @param fullName     نام کامل
     * @param fatherName   نام پدر
     * @param nationalCode کد ملی
     * @param phone        تلفن
     * @param issueDate    تاریخ صدور
     * @param expireDate   تاریخ انقضاء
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
     * استعلام اعتبار مجوز شغلی (پروانه کسب) با کد پیگیری
     *
     * @param trackingCode   کد پیگیری مجوز
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return نتیجه در data()، مثل data().title()
     */
    public static ApiResult<LicenseData> post(String trackingCode, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("trackingCode", trackingCode);

        return ApiIrClient.send(URL, body, LicenseData.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @param trackingCode کد پیگیری مجوز
     * @return نتیجه در data()، مثل data().title()
     */
    public static ApiResult<LicenseData> post(String trackingCode) {
        return post(trackingCode, ApiIrConfig.timeoutSeconds);
    }
}

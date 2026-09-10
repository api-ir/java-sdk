/*
 * API.IR Java SDK
 * استعلام گواهینامه رانندگی جدید
 *
 * https://api.ir
 */

package ir.api.sdk.services;

import ir.api.sdk.ApiIrClient;
import ir.api.sdk.ApiIrConfig;
import ir.api.sdk.ApiResult;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** استعلام گواهینامه‌ی رانندگی (نسخه‌ی جدید): بررسی اعتبار گواهینامه‌ی فرد. */
public final class DrivingLicenseService {

    private static final String URL = "https://s.api.ir/api/sw1/DrivingLicense";

    private DrivingLicenseService() {
    }

    /** مهلت پیش‌فرض این سرویس به ثانیه — استعلام سبک، از تنظیم سراسری */
    private static int defaultTimeout() {
        return ApiIrConfig.timeoutSeconds;
    }

    /**
     * یک گواهینامه
     *
     * @param nationalCode  کد ملی دارنده گواهینامه
     * @param firstName     نام
     * @param lastName      نام خانوادگی
     * @param licenseNumber شماره گواهینامه
     * @param licenseStatus وضعیت گواهینامه
     * @param licenseType   نوع گواهینامه
     * @param requestDate   تاریخ درخواست
     * @param confirmDate   تاریخ تایید
     * @param issueDate     تاریخ صدور گواهینامه
     * @param printDate     تاریخ چاپ
     * @param validityYears مدت اعتبار به سال
     * @param postalBarcode بارکد پستی گواهینامه
     */
    public record DrivingLicenseItem(
            String nationalCode,
            String firstName,
            String lastName,
            String licenseNumber,
            String licenseStatus,
            String licenseType,
            String requestDate,
            String confirmDate,
            String issueDate,
            String printDate,
            String validityYears,
            String postalBarcode) {
    }

    /**
     * ساختار data در پاسخ استعلام گواهینامه جدید
     *
     * @param licenses گواهینامه‌ها
     */
    public record DrivingLicenseData(List<DrivingLicenseItem> licenses) {
    }

    /**
     * @param nationalCode   کد ملی یا شناسه ملی
     * @param mobile         موبایل با فرمت 09120001111
     * @param timeoutSeconds مهلت پاسخ به ثانیه؛ پیش‌فرض این سرویس ۳۰ ثانیه
     * @return مقدار data از نوع {@link DrivingLicenseData} است
     */
    public static ApiResult<DrivingLicenseData> post(String nationalCode, String mobile, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("nationalCode", nationalCode);
        body.put("mobile", mobile);

        return ApiIrClient.send(URL, body, DrivingLicenseData.class, timeoutSeconds);
    }

    /** نسخه‌ی کوتاه با مهلت پیش‌فرض این سرویس */
    public static ApiResult<DrivingLicenseData> post(String nationalCode, String mobile) {
        return post(nationalCode, mobile, defaultTimeout());
    }
}

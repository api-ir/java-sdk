/*
 * API.IR Java SDK
 * استعلام اعتبار پروانه پزشکی
 *
 * https://api.ir
 */
package ir.api.sdk.services;

import com.fasterxml.jackson.annotation.JsonProperty;
import ir.api.sdk.ApiIrClient;
import ir.api.sdk.ApiIrConfig;
import ir.api.sdk.ApiResult;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** استعلام اعتبار پروانه پزشکی */
public final class MedicalLicenseService {

    private static final String URL = "https://s.api.ir/api/sw1/MedicalLicense";

    private MedicalLicenseService() {
    }

    /**
     * نتیجه‌ی استعلام اعتبار پروانه پزشکی
     *
     * @param firstName      نام
     * @param lastName       نام خانوادگی
     * @param medicalCode    کد نظام پزشکی
     * @param degree         مدرک تحصیلی
     * @param city           شهر
     * @param membershipType نوع عضویت
     * @param licenses       لیست مجوزها
     */
    public record MedicalLicenseData(
            String firstName,
            String lastName,
            String medicalCode,
            String degree,
            String city,
            String membershipType,
            List<LicenseInfo> licenses) {
    }

    /**
     * بخشی از نتیجه: LicenseInfo
     *
     * @param licenseType   نوع مجوز
     * @param licenseCity   شهر مجوز
     * @param relatedDegree مدرک مرتبط
     * @param expireDate    تاریخ انقضا
     * @param qrCodeBase64  تصویر کد QR به صورت Base64
     * @param isActive      وضعیت فعال بودن
     */
    public record LicenseInfo(
            String licenseType,
            String licenseCity,
            String relatedDegree,
            String expireDate,
            String qrCodeBase64,
            @JsonProperty("isActive") Boolean isActive) {
    }

    /**
     * استعلام اعتبار پروانه پزشکی
     *
     * @param medicalCode    کد پیگیری مجوز
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return نتیجه در data()، مثل data().firstName()
     */
    public static ApiResult<MedicalLicenseData> post(String medicalCode, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("medicalCode", medicalCode);

        return ApiIrClient.send(URL, body, MedicalLicenseData.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @param medicalCode کد پیگیری مجوز
     * @return نتیجه در data()، مثل data().firstName()
     */
    public static ApiResult<MedicalLicenseData> post(String medicalCode) {
        return post(medicalCode, ApiIrConfig.timeoutSeconds);
    }
}

/*
 * API.IR Java SDK
 * استعلام شخص حقوقی
 *
 * https://api.ir
 */
package ir.api.sdk.services;

import ir.api.sdk.ApiIrClient;
import ir.api.sdk.ApiIrConfig;
import ir.api.sdk.ApiResult;

import java.util.LinkedHashMap;
import java.util.Map;

/** استعلام اطلاعات ثبتی شخص حقوقی با شناسه ملی */
public final class CompanyInfoService {

    private static final String URL = "https://s.api.ir/api/sw1/CompanyInfo";

    private CompanyInfoService() {
    }

    /**
     * نتیجه‌ی استعلام شخص حقوقی
     *
     * @param companyType    نوع شرکت
     * @param name           نام شرکت
     * @param nationalID     شناسه ملی
     * @param registerNumber شماره ثبت
     * @param registerDate   تاریخ ثبت
     * @param active         وضعیت فعال بودن
     * @param address        آدرس ثبتی
     * @param postalCode     کد پستی
     * @param province       استان
     * @param city           شهر
     * @param endDate        تاریخ انحلال
     */
    public record CompanyInfoData(
            String companyType,
            String name,
            Long nationalID,
            Integer registerNumber,
            String registerDate,
            boolean active,
            String address,
            String postalCode,
            String province,
            String city,
            String endDate) {
    }

    /**
     * استعلام اطلاعات ثبتی شخص حقوقی با شناسه ملی
     *
     * @param nationalID     شناسه ملی شرکت
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return نتیجه در data()، مثل data().name()
     */
    public static ApiResult<CompanyInfoData> post(String nationalID, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("nationalID", nationalID);

        return ApiIrClient.send(URL, body, CompanyInfoData.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @param nationalID شناسه ملی شرکت
     * @return نتیجه در data()، مثل data().name()
     */
    public static ApiResult<CompanyInfoData> post(String nationalID) {
        return post(nationalID, ApiIrConfig.timeoutSeconds);
    }
}

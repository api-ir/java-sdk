/*
 * API.IR Java SDK
 * استعلام وضعیت اتباع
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

/** استعلام اعتبار کارت اتباع از مراجع انتظامی */
public final class NationalityStatusService {

    private static final String URL = "https://s.api.ir/api/sw1/NationalityStatus";

    private NationalityStatusService() {
    }

    /**
     * نتیجه‌ی استعلام وضعیت اتباع
     *
     * @param id               شناسه
     * @param uniqeCode        کد یکتا
     * @param fidaCode         کد فیدا
     * @param birthDate        تاریخ تولد میلادی
     * @param birthDatePersian تاریخ تولد شمسی
     * @param firstName        نام
     * @param lastName         نام خانوادگی
     * @param fatherName       نام پدر
     * @param grandFatherName  نام پدر بزرگ
     * @param gender           جنسیت
     * @param provinceID       شناسه استان
     * @param province         نام استان
     * @param nationalityID    شناسه ملیت
     * @param nationalityName  نام ملیت
     * @param status           وضعیت
     * @param familyID         شناسه خانواده
     * @param exit             خروج؟
     * @param identityCode     کد شناسایی
     * @param relative         relative
     * @param education        تحصیلات
     * @param isActive         فعال
     * @param deleteAt         حذف شده؟
     */
    public record NationalityStatusData(
            int id,
            long uniqeCode,
            long fidaCode,
            String birthDate,
            String birthDatePersian,
            String firstName,
            String lastName,
            String fatherName,
            String grandFatherName,
            int gender,
            int provinceID,
            String province,
            int nationalityID,
            String nationalityName,
            int status,
            long familyID,
            boolean exit,
            long identityCode,
            int relative,
            int education,
            @JsonProperty("isActive") boolean isActive,
            String deleteAt) {
    }

    /**
     * استعلام اعتبار کارت اتباع از مراجع انتظامی
     *
     * @param code           کد تبعه، متناسب با codeType
     * @param codeType       نوع کد؛ مقدارها در نکته آمده است
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return نتیجه در data()، مثل data().firstName()
     */
    public static ApiResult<NationalityStatusData> post(String code, int codeType, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("code", code);
        body.put("codeType", codeType);

        return ApiIrClient.send(URL, body, NationalityStatusData.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @param code     کد تبعه، متناسب با codeType
     * @param codeType نوع کد؛ مقدارها در نکته آمده است
     * @return نتیجه در data()، مثل data().firstName()
     */
    public static ApiResult<NationalityStatusData> post(String code, int codeType) {
        return post(code, codeType, ApiIrConfig.timeoutSeconds);
    }
}

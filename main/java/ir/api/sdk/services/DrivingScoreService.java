/*
 * API.IR Java SDK
 * استعلام نمره منفی گواهینامه
 *
 * https://api.ir
 */
package ir.api.sdk.services;

import ir.api.sdk.ApiIrClient;
import ir.api.sdk.ApiIrConfig;
import ir.api.sdk.ApiResult;

import java.util.LinkedHashMap;
import java.util.Map;

/** استعلام نمره منفی گواهینامه و اجازه‌ی رانندگی */
public final class DrivingScoreService {

    private static final String URL = "https://s.api.ir/api/sw1/DrivingScore";

    private DrivingScoreService() {
    }

    /**
     * نتیجه‌ی استعلام نمره منفی گواهینامه
     *
     * @param licenseNumber   شماره گواهینامه
     * @param negativeScore   امتیاز منفی گواهینامه
     * @param drivePermission اجازه رانندگی
     */
    public record DrivingScoreData(String licenseNumber, Integer negativeScore, Boolean drivePermission) {
    }

    /**
     * استعلام نمره منفی گواهینامه و اجازه‌ی رانندگی
     *
     * @param nationalCode   کد ملی
     * @param mobile         شماره موبایل با قالب 09120001111
     * @param licenseNumber  شماره گواهینامه
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return نتیجه در data()، مثل data().licenseNumber()
     */
    public static ApiResult<DrivingScoreData> post(
            String nationalCode,
            String mobile,
            String licenseNumber,
            int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("nationalCode", nationalCode);
        body.put("mobile", mobile);
        body.put("licenseNumber", licenseNumber);

        return ApiIrClient.send(URL, body, DrivingScoreData.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @param nationalCode  کد ملی
     * @param mobile        شماره موبایل با قالب 09120001111
     * @param licenseNumber شماره گواهینامه
     * @return نتیجه در data()، مثل data().licenseNumber()
     */
    public static ApiResult<DrivingScoreData> post(String nationalCode, String mobile, String licenseNumber) {
        return post(nationalCode, mobile, licenseNumber, ApiIrConfig.timeoutSeconds);
    }
}

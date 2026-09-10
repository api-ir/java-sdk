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

/**
 * اطلاعات نمرات منفی ثبت‌شده روی گواهینامه‌ی رانندگی؛ بررسی وضعیت تخلفات
 * و امتیاز باقی‌مانده‌ی گواهینامه.
 */
public final class DrivingScoreService {

    private static final String URL = "https://s.api.ir/api/sw1/DrivingScore";

    private DrivingScoreService() {
    }

    /** مهلت پیش‌فرض این سرویس به ثانیه — استعلام سبک، از تنظیم سراسری */
    private static int defaultTimeout() {
        return ApiIrConfig.timeoutSeconds;
    }

    /**
     * ساختار data در پاسخ استعلام نمره منفی گواهینامه
     *
     * @param licenseNumber شماره گواهینامه
     * @param negativeScore امتیاز منفی گواهینامه
     * @param offenseCount  تعداد خلافی
     * @param rule          حکم یا قانون مرتبط با وضعیت گواهینامه
     */
    public record DrivingScoreData(
            String licenseNumber,
            Integer negativeScore,
            Integer offenseCount,
            String rule) {
    }

    /**
     * @param nationalCode   کد ملی
     * @param mobile         شماره موبایل
     * @param licenseNumber  شماره گواهینامه
     * @param timeoutSeconds مهلت پاسخ به ثانیه؛ پیش‌فرض این سرویس ۳۰ ثانیه
     * @return مقدار data از نوع {@link DrivingScoreData} است
     */
    public static ApiResult<DrivingScoreData> post(
            String nationalCode, String mobile, String licenseNumber, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("nationalCode", nationalCode);
        body.put("mobile", mobile);
        body.put("licenseNumber", licenseNumber);

        return ApiIrClient.send(URL, body, DrivingScoreData.class, timeoutSeconds);
    }

    /** نسخه‌ی کوتاه با مهلت پیش‌فرض این سرویس */
    public static ApiResult<DrivingScoreData> post(String nationalCode, String mobile, String licenseNumber) {
        return post(nationalCode, mobile, licenseNumber, defaultTimeout());
    }
}

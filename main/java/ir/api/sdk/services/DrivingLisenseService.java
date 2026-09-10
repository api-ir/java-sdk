/*
 * API.IR Java SDK
 * استعلام گواهینامه رانندگی قدیم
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

/**
 * استعلام گواهینامه‌ی رانندگی (نسخه‌ی قدیم): بررسی اعتبار گواهینامه‌ی فرد.
 * نام کلاس دقیقاً مطابق املای مسیر OpenAPI ({@code DrivingLisense}) است.
 */
public final class DrivingLisenseService {

    private static final String URL = "https://s.api.ir/api/sw1/DrivingLisense";

    private DrivingLisenseService() {
    }

    /** مهلت پیش‌فرض این سرویس به ثانیه — استعلام سبک، از تنظیم سراسری */
    private static int defaultTimeout() {
        return ApiIrConfig.timeoutSeconds;
    }

    /**
     * یک گواهینامه
     *
     * @param nationalCode  کد ملی
     * @param firstName     نام
     * @param lastName      نام خانوادگی
     * @param title         عنوان گواهینامه
     * @param requestDate   تاریخ درخواست
     * @param confirmDate   تاریخ تایید
     * @param printDate     تاریخ چاپ
     * @param postalBarcode بارکد پستی
     * @param rahvarStatus  وضعیت راهور
     * @param lisenseNumber شماره گواهینامه (املای فیلد دقیقاً مطابق OpenAPI)
     * @param validYears    مدت اعتبار به سال
     */
    public record DrivingData(
            String nationalCode,
            String firstName,
            String lastName,
            String title,
            String requestDate,
            String confirmDate,
            String printDate,
            String postalBarcode,
            String rahvarStatus,
            String lisenseNumber,
            String validYears) {
    }

    /**
     * ساختار data در پاسخ استعلام گواهینامه قدیم
     *
     * @param lisenses گواهینامه‌ها (املای فیلد دقیقاً مطابق OpenAPI)
     */
    public record DrivingLisenseData(List<DrivingData> lisenses) {
    }

    /**
     * @param nationalCode   کد ملی یا شناسه ملی
     * @param mobile         موبایل با فرمت 09120001111
     * @param timeoutSeconds مهلت پاسخ به ثانیه؛ پیش‌فرض این سرویس ۳۰ ثانیه
     * @return مقدار data از نوع {@link DrivingLisenseData} است
     */
    public static ApiResult<DrivingLisenseData> post(String nationalCode, String mobile, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("nationalCode", nationalCode);
        body.put("mobile", mobile);

        return ApiIrClient.send(URL, body, DrivingLisenseData.class, timeoutSeconds);
    }

    /** نسخه‌ی کوتاه با مهلت پیش‌فرض این سرویس */
    public static ApiResult<DrivingLisenseData> post(String nationalCode, String mobile) {
        return post(nationalCode, mobile, defaultTimeout());
    }
}

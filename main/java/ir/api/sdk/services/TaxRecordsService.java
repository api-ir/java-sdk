/*
 * API.IR Java SDK
 * استعلام پرونده ها مالیاتی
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

/** استعلام پرونده یا پرونده‌های مالیاتی و وضعیت ثبت‌نام اشخاص حقیقی یا حقوقی. */
public final class TaxRecordsService {

    private static final String URL = "https://s.api.ir/api/sw1/TaxRecords";

    private TaxRecordsService() {
    }

    /** مهلت پیش‌فرض این سرویس به ثانیه — استعلام سبک، از تنظیم سراسری */
    private static int defaultTimeout() {
        return ApiIrConfig.timeoutSeconds;
    }

    /**
     * یک پرونده‌ی مالیاتی
     *
     * @param name               نام پرونده
     * @param economicCode       کد اقتصادی
     * @param registrationStatus وضعیت ثبت‌نام
     * @param registrationStep   گام ثبت‌نام
     */
    public record TaxRecord(
            String name,
            String economicCode,
            String registrationStatus,
            String registrationStep) {
    }

    /**
     * ساختار data در پاسخ استعلام پرونده‌های مالیاتی
     *
     * @param records لیست پرونده‌ها
     */
    public record TaxRecordsData(List<TaxRecord> records) {
    }

    /**
     * @param inquiryCode    شماره ملی حقیقی / شناسه ملی حقوقی / شماره فراگیر / شماره رهگیری / شماره اقتصادی
     * @param timeoutSeconds مهلت پاسخ به ثانیه؛ پیش‌فرض این سرویس ۳۰ ثانیه
     * @return مقدار data از نوع {@link TaxRecordsData} است
     */
    public static ApiResult<TaxRecordsData> post(String inquiryCode, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("inquiryCode", inquiryCode);

        return ApiIrClient.send(URL, body, TaxRecordsData.class, timeoutSeconds);
    }

    /** نسخه‌ی کوتاه با مهلت پیش‌فرض این سرویس */
    public static ApiResult<TaxRecordsData> post(String inquiryCode) {
        return post(inquiryCode, defaultTimeout());
    }
}

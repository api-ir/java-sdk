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

/** استعلام پرونده‌های مالیاتی و وضعیت ثبت‌نام اشخاص حقیقی و حقوقی */
public final class TaxRecordsService {

    private static final String URL = "https://s.api.ir/api/sw1/TaxRecords";

    private TaxRecordsService() {
    }

    /**
     * نتیجه‌ی استعلام پرونده ها مالیاتی
     *
     * @param records لیست پرونده ها
     */
    public record TaxRecordsData(List<TaxRecord> records) {
    }

    /**
     * بخشی از نتیجه: TaxRecord
     *
     * @param name               نام پرونده
     * @param economicCode       کد اقتصادی
     * @param registrationStatus وضعیت ثبت نام
     * @param registrationStep   گام ثبت نام
     */
    public record TaxRecord(
            String name,
            String economicCode,
            String registrationStatus,
            String registrationStep) {
    }

    /**
     * استعلام پرونده‌های مالیاتی و وضعیت ثبت‌نام اشخاص حقیقی و حقوقی
     *
     * @param inquiryCode    شماره ملی، شناسه ملی، شماره فراگیر، شماره رهگیری یا شماره اقتصادی
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return نتیجه در data()، مثل data().records()
     */
    public static ApiResult<TaxRecordsData> post(String inquiryCode, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("inquiryCode", inquiryCode);

        return ApiIrClient.send(URL, body, TaxRecordsData.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @param inquiryCode شماره ملی، شناسه ملی، شماره فراگیر، شماره رهگیری یا شماره اقتصادی
     * @return نتیجه در data()، مثل data().records()
     */
    public static ApiResult<TaxRecordsData> post(String inquiryCode) {
        return post(inquiryCode, ApiIrConfig.timeoutSeconds);
    }
}

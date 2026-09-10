/*
 * API.IR Java SDK
 * استعلام مشخصات چک صیادی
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
 * با شناسه‌ی چک صیادی، جزئیاتی مانند نام دارنده، شماره شبا، شماره سریال، تاریخ صدور
 * و نوع چک را به‌صورت امن و قابل اعتماد دریافت کنید.
 */
public final class ChequeInfoService {

    private static final String URL = "https://s.api.ir/api/sw1/ChequeInfo";

    private ChequeInfoService() {
    }

    /** مهلت پیش‌فرض این سرویس به ثانیه — استعلام سبک، از تنظیم سراسری */
    private static int defaultTimeout() {
        return ApiIrConfig.timeoutSeconds;
    }

    /**
     * ساختار data در پاسخ استعلام مشخصات چک صیادی
     *
     * @param iban           شماره شبا دارنده چک
     * @param issuedDate     تاریخ صدور دسته چک
     * @param expirationDate تاریخ انقضای دسته چک
     * @param serialNumber   شماره سریال
     * @param seriesNumber   شماره سری
     * @param chequeType     نوع چک (BANS: عادی، CHD: الکترونیک، CHS: موردی، CHT: بانکی)
     * @param branchCode     کد شعبه
     * @param name           نام و نام خانوادگی دارنده دسته چک
     */
    public record ChequeInfoData(
            String iban,
            String issuedDate,
            String expirationDate,
            String serialNumber,
            String seriesNumber,
            String chequeType,
            String branchCode,
            String name) {
    }

    /**
     * @param chequeID       شناسه چک صیاد
     * @param timeoutSeconds مهلت پاسخ به ثانیه؛ پیش‌فرض این سرویس ۳۰ ثانیه
     * @return مقدار data از نوع {@link ChequeInfoData} است
     */
    public static ApiResult<ChequeInfoData> post(String chequeID, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("chequeID", chequeID);

        return ApiIrClient.send(URL, body, ChequeInfoData.class, timeoutSeconds);
    }

    /** نسخه‌ی کوتاه با مهلت پیش‌فرض این سرویس */
    public static ApiResult<ChequeInfoData> post(String chequeID) {
        return post(chequeID, defaultTimeout());
    }
}

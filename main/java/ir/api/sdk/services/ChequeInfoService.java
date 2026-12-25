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

/** استعلام مشخصات کامل چک صیادی با شناسه چک */
public final class ChequeInfoService {

    private static final String URL = "https://s.api.ir/api/sw1/ChequeInfo";

    private ChequeInfoService() {
    }

    /**
     * نتیجه‌ی استعلام مشخصات چک صیادی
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
     * استعلام مشخصات کامل چک صیادی با شناسه چک
     *
     * @param chequeID       شناسه چک صیادی
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return نتیجه در data()، مثل data().name()
     */
    public static ApiResult<ChequeInfoData> post(String chequeID, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("chequeID", chequeID);

        return ApiIrClient.send(URL, body, ChequeInfoData.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @param chequeID شناسه چک صیادی
     * @return نتیجه در data()، مثل data().name()
     */
    public static ApiResult<ChequeInfoData> post(String chequeID) {
        return post(chequeID, ApiIrConfig.timeoutSeconds);
    }
}

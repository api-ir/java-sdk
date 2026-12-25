/*
 * API.IR Java SDK
 * استعلام رنگ چک صیادی
 *
 * https://api.ir
 */
package ir.api.sdk.services;

import ir.api.sdk.ApiIrClient;
import ir.api.sdk.ApiIrConfig;
import ir.api.sdk.ApiResult;

import java.util.LinkedHashMap;
import java.util.Map;

/** استعلام رنگ چک صیادی برای سنجش ریسک معامله */
public final class ChequeColorService {

    private static final String URL = "https://s.api.ir/api/sw1/ChequeColor";

    private ChequeColorService() {
    }

    /**
     * نتیجه‌ی استعلام رنگ چک صیادی
     *
     * @param chequeColor     کد رنگ چک
     * @param chequeColorCode سفید=1 زرد=2 نارنجی=3 قهوه‌ای=4 قرمز=5
     */
    public record ChequeColorData(String chequeColor, int chequeColorCode) {
    }

    /**
     * استعلام رنگ چک صیادی برای سنجش ریسک معامله
     *
     * @param nationalCode   کد ملی یا شناسه ملی
     * @param isCompany      شخص حقوقی true و شخص حقیقی false
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return نتیجه در data()، مثل data().chequeColor()
     */
    public static ApiResult<ChequeColorData> post(String nationalCode, boolean isCompany, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("nationalCode", nationalCode);
        body.put("isCompany", isCompany);

        return ApiIrClient.send(URL, body, ChequeColorData.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @param nationalCode کد ملی یا شناسه ملی
     * @param isCompany    شخص حقوقی true و شخص حقیقی false
     * @return نتیجه در data()، مثل data().chequeColor()
     */
    public static ApiResult<ChequeColorData> post(String nationalCode, boolean isCompany) {
        return post(nationalCode, isCompany, ApiIrConfig.timeoutSeconds);
    }
}

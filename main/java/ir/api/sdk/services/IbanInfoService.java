/*
 * API.IR Java SDK
 * استعلام نام دارنده شبا
 *
 * https://api.ir
 */
package ir.api.sdk.services;

import ir.api.sdk.ApiIrClient;
import ir.api.sdk.ApiIrConfig;
import ir.api.sdk.ApiResult;

import java.util.LinkedHashMap;
import java.util.Map;

/** استعلام نام شخص، نام بانک و فعال بودن شبا */
public final class IbanInfoService {

    private static final String URL = "https://s.api.ir/api/sw1/IbanInfo";

    private IbanInfoService() {
    }

    /**
     * نتیجه‌ی استعلام نام دارنده شبا
     *
     * @param name     نام
     * @param bankName نام بانک
     * @param active   فعال است؟
     */
    public record IbanInfoData(String name, String bankName, boolean active) {
    }

    /**
     * استعلام نام شخص، نام بانک و فعال بودن شبا
     *
     * @param iban           شماره شبا ۲۶ نویسه‌ای با پیشوند IR
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return نتیجه در data()، مثل data().name()
     */
    public static ApiResult<IbanInfoData> post(String iban, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("iban", iban);

        return ApiIrClient.send(URL, body, IbanInfoData.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @param iban شماره شبا ۲۶ نویسه‌ای با پیشوند IR
     * @return نتیجه در data()، مثل data().name()
     */
    public static ApiResult<IbanInfoData> post(String iban) {
        return post(iban, ApiIrConfig.timeoutSeconds);
    }
}

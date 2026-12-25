/*
 * API.IR Java SDK
 * استعلام تعداد چک برگشتی Lite
 *
 * https://api.ir
 */
package ir.api.sdk.services;

import ir.api.sdk.ApiIrClient;
import ir.api.sdk.ApiIrConfig;
import ir.api.sdk.ApiResult;

import java.util.LinkedHashMap;
import java.util.Map;

/** استعلام فقط تعداد چک‌های برگشتی فرد */
public final class UnpaidChequeLiteService {

    private static final String URL = "https://s.api.ir/api/sw1/UnpaidChequeLite";

    private UnpaidChequeLiteService() {
    }

    /**
     * نتیجه‌ی استعلام تعداد چک برگشتی Lite
     *
     * @param count تعداد چک برگشتی
     */
    public record UnpaidChequeLiteData(Integer count) {
    }

    /**
     * استعلام فقط تعداد چک‌های برگشتی فرد
     *
     * @param nationalCode   کد ملی
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return نتیجه در data()، مثل data().count()
     */
    public static ApiResult<UnpaidChequeLiteData> post(String nationalCode, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("nationalCode", nationalCode);

        return ApiIrClient.send(URL, body, UnpaidChequeLiteData.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @param nationalCode کد ملی
     * @return نتیجه در data()، مثل data().count()
     */
    public static ApiResult<UnpaidChequeLiteData> post(String nationalCode) {
        return post(nationalCode, ApiIrConfig.timeoutSeconds);
    }
}

/*
 * API.IR Java SDK
 * استعلام تعداد چک برگشتی
 *
 * https://api.ir
 */
package ir.api.sdk.services;

import ir.api.sdk.ApiIrClient;
import ir.api.sdk.ApiIrConfig;
import ir.api.sdk.ApiResult;

import java.util.LinkedHashMap;
import java.util.Map;

/** استعلام تعداد و مبلغ چک‌های برگشتی (سطح ۲) */
public final class UnpaidChequeService {

    private static final String URL = "https://s.api.ir/api/sw1/UnpaidCheque";

    private UnpaidChequeService() {
    }

    /**
     * نتیجه‌ی استعلام تعداد چک برگشتی
     *
     * @param count            تعداد چک برگشتی
     * @param sumAmount        جمع مبلغ چک های برگشتی
     * @param sumBouncedAmount جمع مبلغ برگشتی چک ها
     */
    public record UnpaidChequeData(Integer count, Long sumAmount, Long sumBouncedAmount) {
    }

    /**
     * استعلام تعداد و مبلغ چک‌های برگشتی (سطح ۲)
     *
     * @param nationalCode   کد ملی
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return نتیجه در data()، مثل data().count()
     */
    public static ApiResult<UnpaidChequeData> post(String nationalCode, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("nationalCode", nationalCode);

        return ApiIrClient.send(URL, body, UnpaidChequeData.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @param nationalCode کد ملی
     * @return نتیجه در data()، مثل data().count()
     */
    public static ApiResult<UnpaidChequeData> post(String nationalCode) {
        return post(nationalCode, ApiIrConfig.timeoutSeconds);
    }
}

/*
 * API.IR Java SDK
 * وب سرویس قبض گاز
 *
 * https://api.ir
 */
package ir.api.sdk.services;

import ir.api.sdk.ApiIrClient;
import ir.api.sdk.ApiIrConfig;
import ir.api.sdk.ApiResult;

import java.util.LinkedHashMap;
import java.util.Map;

/** بررسی وضعیت پرداخت و بدهی قبض گاز */
public final class GasBillService {

    private static final String URL = "https://s.api.ir/api/sw1/GasBill";

    private GasBillService() {
    }

    /**
     * نتیجه‌ی وب سرویس قبض گاز
     *
     * @param amount مبلغ
     * @param billID شناسه قبض
     * @param payID  شناسه پرداخت
     * @param date   تاریخ
     */
    public record GasBillData(
            long amount,
            String billID,
            String payID,
            String date) {
    }

    /**
     * بررسی وضعیت پرداخت و بدهی قبض گاز
     *
     * @param billID         شناسه قبض
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return نتیجه در data()، مثل data().amount()
     */
    public static ApiResult<GasBillData> post(String billID, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("billID", billID);

        return ApiIrClient.send(URL, body, GasBillData.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @param billID شناسه قبض
     * @return نتیجه در data()، مثل data().amount()
     */
    public static ApiResult<GasBillData> post(String billID) {
        return post(billID, ApiIrConfig.timeoutSeconds);
    }
}

/*
 * API.IR Java SDK
 * وب سرویس قبض آب
 *
 * https://api.ir
 */
package ir.api.sdk.services;

import ir.api.sdk.ApiIrClient;
import ir.api.sdk.ApiIrConfig;
import ir.api.sdk.ApiResult;

import java.util.LinkedHashMap;
import java.util.Map;

/** بررسی وضعیت پرداخت و بدهی قبض آب */
public final class WatterBillService {

    private static final String URL = "https://s.api.ir/api/sw1/WatterBill";

    private WatterBillService() {
    }

    /**
     * نتیجه‌ی وب سرویس قبض آب
     *
     * @param amount مبلغ
     * @param billID شناسه قبض
     * @param payID  شناسه پرداخت
     * @param date   تاریخ
     */
    public record WatterBillData(
            long amount,
            String billID,
            String payID,
            String date) {
    }

    /**
     * بررسی وضعیت پرداخت و بدهی قبض آب
     *
     * @param billID         شناسه قبض
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return نتیجه در data()، مثل data().amount()
     */
    public static ApiResult<WatterBillData> post(String billID, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("billID", billID);

        return ApiIrClient.send(URL, body, WatterBillData.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @param billID شناسه قبض
     * @return نتیجه در data()، مثل data().amount()
     */
    public static ApiResult<WatterBillData> post(String billID) {
        return post(billID, ApiIrConfig.timeoutSeconds);
    }
}

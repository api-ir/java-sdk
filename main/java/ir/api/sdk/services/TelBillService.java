/*
 * API.IR Java SDK
 * وب سرویس قبض تلفن ثابت
 *
 * https://api.ir
 */
package ir.api.sdk.services;

import ir.api.sdk.ApiIrClient;
import ir.api.sdk.ApiIrConfig;
import ir.api.sdk.ApiResult;

import java.util.LinkedHashMap;
import java.util.Map;

/** بررسی وضعیت پرداخت و بدهی قبض تلفن ثابت */
public final class TelBillService {

    private static final String URL = "https://s.api.ir/api/sw1/TelBill";

    private TelBillService() {
    }

    /**
     * نتیجه‌ی وب سرویس قبض تلفن ثابت
     *
     * @param amount مبلغ
     * @param billID شناسه قبض
     * @param payID  شناسه پرداخت
     * @param date   تاریخ
     */
    public record TelBillData(
            long amount,
            String billID,
            String payID,
            String date) {
    }

    /**
     * بررسی وضعیت پرداخت و بدهی قبض تلفن ثابت
     *
     * @param tel            شماره تلفن ثابت همراه با کد شهر
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return نتیجه در data()، مثل data().amount()
     */
    public static ApiResult<TelBillData> post(String tel, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("tel", tel);

        return ApiIrClient.send(URL, body, TelBillData.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @param tel شماره تلفن ثابت همراه با کد شهر
     * @return نتیجه در data()، مثل data().amount()
     */
    public static ApiResult<TelBillData> post(String tel) {
        return post(tel, ApiIrConfig.timeoutSeconds);
    }
}

/*
 * API.IR Java SDK
 * وب سرویس قبض موبایل
 *
 * https://api.ir
 */
package ir.api.sdk.services;

import ir.api.sdk.ApiIrClient;
import ir.api.sdk.ApiIrConfig;
import ir.api.sdk.ApiResult;

import java.util.LinkedHashMap;
import java.util.Map;

/** بررسی وضعیت پرداخت و بدهی قبض موبایل */
public final class MobileBillService {

    private static final String URL = "https://s.api.ir/api/sw1/MobileBill";

    private MobileBillService() {
    }

    /**
     * نتیجه‌ی وب سرویس قبض موبایل
     *
     * @param amount مبلغ
     * @param billID شناسه قبض
     * @param payID  شناسه پرداخت
     * @param date   تاریخ
     */
    public record MobileBillData(
            long amount,
            String billID,
            String payID,
            String date) {
    }

    /**
     * بررسی وضعیت پرداخت و بدهی قبض موبایل
     *
     * @param mobile         شماره موبایل
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return نتیجه در data()، مثل data().amount()
     */
    public static ApiResult<MobileBillData> post(String mobile, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("mobile", mobile);

        return ApiIrClient.send(URL, body, MobileBillData.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @param mobile شماره موبایل
     * @return نتیجه در data()، مثل data().amount()
     */
    public static ApiResult<MobileBillData> post(String mobile) {
        return post(mobile, ApiIrConfig.timeoutSeconds);
    }
}

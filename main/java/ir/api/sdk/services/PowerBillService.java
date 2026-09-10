/*
 * API.IR Java SDK
 * وب سرویس قبض برق
 *
 * https://api.ir
 */

package ir.api.sdk.services;

import ir.api.sdk.ApiIrClient;
import ir.api.sdk.ApiIrConfig;
import ir.api.sdk.ApiResult;

import java.util.LinkedHashMap;
import java.util.Map;

/** ارائه‌ی وضعیت پرداخت قبوض برق و بدهی‌های مشترک. */
public final class PowerBillService {

    private static final String URL = "https://s.api.ir/api/sw1/PowerBill";

    private PowerBillService() {
    }

    /** مهلت پیش‌فرض این سرویس به ثانیه — استعلام سبک، از تنظیم سراسری */
    private static int defaultTimeout() {
        return ApiIrConfig.timeoutSeconds;
    }

    /**
     * ساختار data در پاسخ قبض برق
     *
     * @param amount مبلغ
     * @param billID شناسه قبض
     * @param payID  شناسه پرداخت
     * @param date   تاریخ
     */
    public record PowerBillData(
            long amount,
            String billID,
            String payID,
            String date) {
    }

    /**
     * @param billID         شناسه قبض
     * @param timeoutSeconds مهلت پاسخ به ثانیه؛ پیش‌فرض این سرویس ۳۰ ثانیه
     * @return مقدار data از نوع {@link PowerBillData} است
     */
    public static ApiResult<PowerBillData> post(String billID, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("billID", billID);

        return ApiIrClient.send(URL, body, PowerBillData.class, timeoutSeconds);
    }

    /** نسخه‌ی کوتاه با مهلت پیش‌فرض این سرویس */
    public static ApiResult<PowerBillData> post(String billID) {
        return post(billID, defaultTimeout());
    }
}

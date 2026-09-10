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

/** ارائه‌ی دقیق وضعیت پرداخت و بدهی‌های قبوض گاز مشترکین. */
public final class GasBillService {

    private static final String URL = "https://s.api.ir/api/sw1/GasBill";

    private GasBillService() {
    }

    /** مهلت پیش‌فرض این سرویس به ثانیه — استعلام سبک، از تنظیم سراسری */
    private static int defaultTimeout() {
        return ApiIrConfig.timeoutSeconds;
    }

    /**
     * ساختار data در پاسخ قبض گاز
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
     * @param billID         شناسه قبض
     * @param timeoutSeconds مهلت پاسخ به ثانیه؛ پیش‌فرض این سرویس ۳۰ ثانیه
     * @return مقدار data از نوع {@link GasBillData} است
     */
    public static ApiResult<GasBillData> post(String billID, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("billID", billID);

        return ApiIrClient.send(URL, body, GasBillData.class, timeoutSeconds);
    }

    /** نسخه‌ی کوتاه با مهلت پیش‌فرض این سرویس */
    public static ApiResult<GasBillData> post(String billID) {
        return post(billID, defaultTimeout());
    }
}

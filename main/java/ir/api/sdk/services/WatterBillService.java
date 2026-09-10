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

/**
 * بررسی وضعیت پرداخت قبوض آب مشترکین و اطلاعات بدهی‌ها و پرداخت‌ها.
 * نام کلاس دقیقاً مطابق املای مسیر OpenAPI ({@code WatterBill}) است.
 */
public final class WatterBillService {

    private static final String URL = "https://s.api.ir/api/sw1/WatterBill";

    private WatterBillService() {
    }

    /** مهلت پیش‌فرض این سرویس به ثانیه — استعلام سبک، از تنظیم سراسری */
    private static int defaultTimeout() {
        return ApiIrConfig.timeoutSeconds;
    }

    /**
     * ساختار data در پاسخ قبض آب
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
     * @param billID         شناسه قبض
     * @param timeoutSeconds مهلت پاسخ به ثانیه؛ پیش‌فرض این سرویس ۳۰ ثانیه
     * @return مقدار data از نوع {@link WatterBillData} است
     */
    public static ApiResult<WatterBillData> post(String billID, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("billID", billID);

        return ApiIrClient.send(URL, body, WatterBillData.class, timeoutSeconds);
    }

    /** نسخه‌ی کوتاه با مهلت پیش‌فرض این سرویس */
    public static ApiResult<WatterBillData> post(String billID) {
        return post(billID, defaultTimeout());
    }
}

/*
 * API.IR Java SDK
 * وب سرویس قبض آب با جزئیات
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
 * استعلام وضعیت پرداخت قبوض آب مشترکین به‌همراه مشخصات اشتراک.
 * نام کلاس دقیقاً مطابق املای مسیر OpenAPI ({@code WatterBillInfo}) است.
 */
public final class WatterBillInfoService {

    private static final String URL = "https://s.api.ir/api/sw1/WatterBillInfo";

    private WatterBillInfoService() {
    }

    /** مهلت پیش‌فرض این سرویس به ثانیه — استعلام سبک، از تنظیم سراسری */
    private static int defaultTimeout() {
        return ApiIrConfig.timeoutSeconds;
    }

    /**
     * مشخصات اشتراک
     *
     * @param ownerName          نام مشترک
     * @param address            آدرس
     * @param postalCode         کد پستی
     * @param usageType          نوع اشتراک/مصرف
     * @param meterNumber        شماره/سریال کنتور
     * @param fileNumber         شماره پرونده
     * @param city               شهر
     * @param capacity           ظرفیت اشتراک (مثلاً ۲۵ آمپر یا ۱۰ متر مکعب)
     * @param previousReadDate   تاریخ قرائت قبلی
     * @param currentReadDate    تاریخ قرائت فعلی
     * @param currentConsumption مصرف دوره‌ی جاری
     * @param previousNumber     رقم قبلی کنتور
     * @param currentNumber      رقم فعلی کنتور
     */
    public record BillInfo(
            String ownerName,
            String address,
            String postalCode,
            String usageType,
            String meterNumber,
            String fileNumber,
            String city,
            Integer capacity,
            String previousReadDate,
            String currentReadDate,
            Integer currentConsumption,
            Integer previousNumber,
            Integer currentNumber) {
    }

    /**
     * ساختار data در پاسخ قبض آب با جزئیات
     *
     * @param info   مشخصات اشتراک (ممکن است null باشد)
     * @param print  متن چاپی قبض
     * @param amount مبلغ
     * @param billID شناسه قبض
     * @param payID  شناسه پرداخت
     * @param date   تاریخ
     */
    public record WatterBillInfoData(
            BillInfo info,
            String print,
            long amount,
            String billID,
            String payID,
            String date) {
    }

    /**
     * @param billID         شناسه قبض
     * @param timeoutSeconds مهلت پاسخ به ثانیه؛ پیش‌فرض این سرویس ۳۰ ثانیه
     * @return مقدار data از نوع {@link WatterBillInfoData} است
     */
    public static ApiResult<WatterBillInfoData> post(String billID, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("billID", billID);

        return ApiIrClient.send(URL, body, WatterBillInfoData.class, timeoutSeconds);
    }

    /** نسخه‌ی کوتاه با مهلت پیش‌فرض این سرویس */
    public static ApiResult<WatterBillInfoData> post(String billID) {
        return post(billID, defaultTimeout());
    }
}

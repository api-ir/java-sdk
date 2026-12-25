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

/** وضعیت پرداخت قبض آب به‌همراه مشخصات مشترک */
public final class WatterBillInfoService {

    private static final String URL = "https://s.api.ir/api/sw1/WatterBillInfo";

    private WatterBillInfoService() {
    }

    /**
     * نتیجه‌ی وب سرویس قبض آب با جزئیات
     *
     * @param info   info
     * @param print  print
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
     * بخشی از نتیجه: BillInfo
     *
     * @param ownerName          نام مشترک
     * @param address            آدرس
     * @param postalCode         کد پستی
     * @param usageType          نوع اشتراک/مصرف
     * @param meterNumber        شماره/سریال کنتور
     * @param fileNumber         شمارنده پرونده
     * @param city               شهر
     * @param capacity           ظرفیت اشتراک مثلا 25 آمپر یا 10 متر مکعب
     * @param previousReadDate   تاریخ قرائت قبلی
     * @param currentReadDate    تاریخ قرائت فعلی
     * @param currentConsumption مصرف دوره جاری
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
     * وضعیت پرداخت قبض آب به‌همراه مشخصات مشترک
     *
     * @param billID         شناسه قبض
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return نتیجه در data()، مثل data().amount()
     */
    public static ApiResult<WatterBillInfoData> post(String billID, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("billID", billID);

        return ApiIrClient.send(URL, body, WatterBillInfoData.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @param billID شناسه قبض
     * @return نتیجه در data()، مثل data().amount()
     */
    public static ApiResult<WatterBillInfoData> post(String billID) {
        return post(billID, ApiIrConfig.timeoutSeconds);
    }
}

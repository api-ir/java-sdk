/*
 * API.IR Java SDK
 * وب سرویس قبض گاز با جزئیات
 *
 * https://api.ir
 */
package ir.api.sdk.services;

import ir.api.sdk.ApiIrClient;
import ir.api.sdk.ApiIrConfig;
import ir.api.sdk.ApiResult;

import java.util.LinkedHashMap;
import java.util.Map;

/** وضعیت پرداخت قبض گاز به‌همراه مشخصات اشتراک */
public final class GasBillInfoService {

    private static final String URL = "https://s.api.ir/api/sw1/GasBillInfo";

    private GasBillInfoService() {
    }

    /**
     * نتیجه‌ی وب سرویس قبض گاز با جزئیات
     *
     * @param info   info
     * @param print  print
     * @param amount مبلغ
     * @param billID شناسه قبض
     * @param payID  شناسه پرداخت
     * @param date   تاریخ
     */
    public record GasBillInfoData(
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
     * وضعیت پرداخت قبض گاز به‌همراه مشخصات اشتراک
     *
     * @param billID         شناسه اشتراک
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return نتیجه در data()، مثل data().amount()
     */
    public static ApiResult<GasBillInfoData> post(String billID, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("billID", billID);

        return ApiIrClient.send(URL, body, GasBillInfoData.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @param billID شناسه اشتراک
     * @return نتیجه در data()، مثل data().amount()
     */
    public static ApiResult<GasBillInfoData> post(String billID) {
        return post(billID, ApiIrConfig.timeoutSeconds);
    }
}

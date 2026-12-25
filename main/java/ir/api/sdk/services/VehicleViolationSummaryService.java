/*
 * API.IR Java SDK
 * وب سرویس استعلام جمعی خلافی خودرو
 *
 * https://api.ir
 */
package ir.api.sdk.services;

import ir.api.sdk.ApiIrClient;
import ir.api.sdk.ApiIrConfig;
import ir.api.sdk.ApiResult;

import java.util.LinkedHashMap;
import java.util.Map;

/** استعلام جمع خلافی‌های خودرو با شناسه قبض و پرداخت */
public final class VehicleViolationSummaryService {

    private static final String URL = "https://s.api.ir/api/sw1/VehicleViolationSummary";

    private VehicleViolationSummaryService() {
    }

    /**
     * نتیجه‌ی وب سرویس استعلام جمعی خلافی خودرو
     *
     * @param plateChar                شماره پلاک به فرمت نمایشی
     * @param priceStatus              وضعیت بدهی
     * @param pageCount                تعداد صفحات
     * @param billID                   شناسه قبض کل
     * @param payID                    شناسه پرداخت کل
     * @param warningPrice             مبلغ کل تخلفات (ریال)
     * @param inquiryPrice             مبلغ کل استعلام (ریال)
     * @param enforcementInquiryNumber شماره استعلام اجراییات
     */
    public record VehicleViolationSummaryData(
            String plateChar,
            String priceStatus,
            Long pageCount,
            String billID,
            String payID,
            String warningPrice,
            String inquiryPrice,
            String enforcementInquiryNumber) {
    }

    /**
     * استعلام جمع خلافی‌های خودرو با شناسه قبض و پرداخت
     *
     * @param nationalCode   کد ملی
     * @param mobile         شماره موبایل با قالب 09120001111
     * @param plateNumber    پلاک خودرو
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return نتیجه در data()، مثل data().warningPrice()
     */
    public static ApiResult<VehicleViolationSummaryData> post(
            String nationalCode,
            String mobile,
            String plateNumber,
            int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("nationalCode", nationalCode);
        body.put("mobile", mobile);
        body.put("plateNumber", plateNumber);

        return ApiIrClient.send(URL, body, VehicleViolationSummaryData.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @param nationalCode کد ملی
     * @param mobile       شماره موبایل با قالب 09120001111
     * @param plateNumber  پلاک خودرو
     * @return نتیجه در data()، مثل data().warningPrice()
     */
    public static ApiResult<VehicleViolationSummaryData> post(String nationalCode, String mobile, String plateNumber) {
        return post(nationalCode, mobile, plateNumber, ApiIrConfig.timeoutSeconds);
    }
}

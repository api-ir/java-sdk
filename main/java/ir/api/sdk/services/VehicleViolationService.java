/*
 * API.IR Java SDK
 * وب سرویس استعلام خلافی خودرو
 *
 * https://api.ir
 */
package ir.api.sdk.services;

import ir.api.sdk.ApiIrClient;
import ir.api.sdk.ApiIrConfig;
import ir.api.sdk.ApiResult;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** استعلام خلافی‌های خودرو با جزئیات هر تخلف */
public final class VehicleViolationService {

    private static final String URL = "https://s.api.ir/api/sw1/VehicleViolation";

    private VehicleViolationService() {
    }

    /**
     * نتیجه‌ی وب سرویس استعلام خلافی خودرو
     *
     * @param warnings                 لیست تخلفات خودرو
     * @param plateDictation           شماره پلاک به حروف
     * @param plateChar                شماره پلاک به فرمت نمایشی
     * @param complaintStatus          وضعیت شکایت
     * @param complaintDescription     شکایت
     * @param updateDate               جریمه‌ها تا این تاریخ (تاریخ به‌روزرسانی سیستم)
     * @param inquiryDate              تاریخ استعلام
     * @param inquiryTime              زمان استعلام
     * @param priceStatus              وضعیت بدهی
     * @param pageCount                تعداد صفحات
     * @param trackingCode             شناسه پیگیری
     * @param billID                   شناسه قبض کل
     * @param payID                    شناسه پرداخت کل
     * @param warningPrice             مبلغ کل تخلفات (ریال)
     * @param inquiryPrice             مبلغ کل استعلام (ریال)
     * @param enforcementInquiryNumber شماره استعلام اجراییات
     * @param warningId                شناسه تخلف
     * @param inquiryPriceDictation    مبلغ کل استعلام به حروف
     */
    public record VehicleViolationData(
            List<VehicleViolationItem> warnings,
            String plateDictation,
            String plateChar,
            String complaintStatus,
            String complaintDescription,
            String updateDate,
            String inquiryDate,
            String inquiryTime,
            String priceStatus,
            Long pageCount,
            String trackingCode,
            String billID,
            String payID,
            String warningPrice,
            String inquiryPrice,
            String enforcementInquiryNumber,
            String warningId,
            String inquiryPriceDictation) {
    }

    /**
     * بخشی از نتیجه: VehicleViolationItem
     *
     * @param serialNumber          شماره سریال تخلف
     * @param violationOccureDate   تاریخ وقوع تخلف
     * @param violationOccureTime   ساعت وقوع تخلف
     * @param violationDeliveryType violationDeliveryType
     * @param violationAddress      محل وقوع تخلف
     * @param violationType         violationType
     * @param finalPrice            مبلغ نهایی تخلف (ریال)
     * @param billID                شناسه قبض
     * @param payID                 شناسه پرداخت
     * @param hasImage              وضعیت تصویر
     * @param warningID             شناسه تخلف
     * @param investigationAbility  توانایی تحقیق
     * @param warningDetailID       شناسه جزئیات تخلف
     */
    public record VehicleViolationItem(
            String serialNumber,
            String violationOccureDate,
            String violationOccureTime,
            VehicleViolationDeliveryType violationDeliveryType,
            String violationAddress,
            VehicleViolationType violationType,
            String finalPrice,
            String billID,
            String payID,
            String hasImage,
            String warningID,
            String investigationAbility,
            String warningDetailID) {
    }

    /**
     * بخشی از نتیجه: VehicleViolationDeliveryType
     *
     * @param description نوع جریمه تخلف
     */
    public record VehicleViolationDeliveryType(String description) {
    }

    /**
     * بخشی از نتیجه: VehicleViolationType
     *
     * @param code        شناسه نوع تخلف
     * @param description شرح نوع تخلف
     */
    public record VehicleViolationType(String code, String description) {
    }

    /**
     * استعلام خلافی‌های خودرو با جزئیات هر تخلف
     *
     * @param nationalCode   کد ملی
     * @param mobile         شماره موبایل با قالب 09120001111
     * @param plateNumber    پلاک خودرو
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return نتیجه در data()، مثل data().warnings()
     */
    public static ApiResult<VehicleViolationData> post(
            String nationalCode,
            String mobile,
            String plateNumber,
            int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("nationalCode", nationalCode);
        body.put("mobile", mobile);
        body.put("plateNumber", plateNumber);

        return ApiIrClient.send(URL, body, VehicleViolationData.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @param nationalCode کد ملی
     * @param mobile       شماره موبایل با قالب 09120001111
     * @param plateNumber  پلاک خودرو
     * @return نتیجه در data()، مثل data().warnings()
     */
    public static ApiResult<VehicleViolationData> post(String nationalCode, String mobile, String plateNumber) {
        return post(nationalCode, mobile, plateNumber, ApiIrConfig.timeoutSeconds);
    }
}

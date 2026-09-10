/*
 * API.IR Java SDK
 * وب سرویس استعلام خلافی خودرو
 *
 * https://api.ir
 */

package ir.api.sdk.services;

import com.fasterxml.jackson.annotation.JsonProperty;

import ir.api.sdk.ApiIrClient;
import ir.api.sdk.ApiIrConfig;
import ir.api.sdk.ApiResult;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** استعلام میزان خلافی‌های خودرو. */
public final class VehicleViolationService {

    private static final String URL = "https://s.api.ir/api/sw1/VehicleViolation";

    private VehicleViolationService() {
    }

    /** مهلت پیش‌فرض این سرویس به ثانیه — استعلام سبک، از تنظیم سراسری */
    private static int defaultTimeout() {
        return ApiIrConfig.timeoutSeconds;
    }

    /**
     * یک خلافی
     *
     * @param id            شناسه پرداخت
     * @param type          نوع تخلف
     * @param description   شرح نوع ثبت تخلف
     * @param code          کد تخلف
     * @param price         مبلغ خلافی
     * @param city          شهر محل وقوع تخلف
     * @param location      آدرس محدوده تخلف
     * @param serial        پلاک کدشده
     * @param dataValue     مقدار داده‌ی اضافی
     * @param barcode       بارکد قبض
     * @param license       شماره پلاک خودرو
     * @param billId        شناسه قبض
     * @param paymentId     شناسه پرداخت
     * @param date          تاریخ شمسی وقوع تخلف
     * @param dateEn        تاریخ میلادی وقوع تخلف
     * @param isPayable     قابلیت پرداخت جریمه
     * @param policemanCode کد پلیس ثبت‌کننده تخلف
     * @param hasImage      وضعیت ثبت تصویر توسط دوربین
     */
    public record OffenseItem(
            String id,
            String type,
            String description,
            String code,
            int price,
            String city,
            String location,
            String serial,
            String dataValue,
            String barcode,
            String license,
            String billId,
            String paymentId,
            String date,
            String dateEn,
            @JsonProperty("isPayable") Boolean isPayable,
            String policemanCode,
            Boolean hasImage) {
    }

    /**
     * ساختار data در پاسخ استعلام خلافی خودرو
     *
     * @param violations  لیست خلافی‌های خودرو
     * @param totalAmount مبلغ کل جریمه‌ها
     * @param count       تعداد
     */
    public record VehicleViolationData(
            List<OffenseItem> violations,
            int totalAmount,
            int count) {
    }

    /**
     * @param nationalCode   کد ملی
     * @param mobile         شماره موبایل
     * @param plateNumber    پلاک به فرمت «ایران 11 – 1111 ب 11»
     * @param timeoutSeconds مهلت پاسخ به ثانیه؛ پیش‌فرض این سرویس ۳۰ ثانیه
     * @return مقدار data از نوع {@link VehicleViolationData} است
     */
    public static ApiResult<VehicleViolationData> post(
            String nationalCode, String mobile, String plateNumber, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("nationalCode", nationalCode);
        body.put("mobile", mobile);
        body.put("plateNumber", plateNumber);

        return ApiIrClient.send(URL, body, VehicleViolationData.class, timeoutSeconds);
    }

    /** نسخه‌ی کوتاه با مهلت پیش‌فرض این سرویس */
    public static ApiResult<VehicleViolationData> post(String nationalCode, String mobile, String plateNumber) {
        return post(nationalCode, mobile, plateNumber, defaultTimeout());
    }
}

/*
 * API.IR Java SDK
 * استعلام مشخصات و مدل خودرو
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
 * با دریافت کد ملی و شماره پلاک، شماره موتور، شماره شاسی، شماره VIN و مدل خودرو را
 * برمی‌گرداند. پلاک را از چپ به راست وارد کنید (نمونه: 11188ب12).
 */
public final class VehicleInfoService {

    private static final String URL = "https://s.api.ir/api/sw1/VehicleInfo";

    private VehicleInfoService() {
    }

    /** مهلت پیش‌فرض این سرویس به ثانیه — استعلام سبک، از تنظیم سراسری */
    private static int defaultTimeout() {
        return ApiIrConfig.timeoutSeconds;
    }

    /**
     * ساختار data در پاسخ استعلام مشخصات خودرو
     *
     * @param name          نام خودرو
     * @param engineNumber  شماره موتور
     * @param chassisNumber شماره شاسی
     * @param vin           شماره VIN
     * @param model         مدل
     */
    public record VehicleInfoData(
            String name,
            String engineNumber,
            String chassisNumber,
            String vin,
            int model) {
    }

    /**
     * @param nationalCode   کد ملی
     * @param plateNumber    پلاک به فرمت «ایران 11 – 1111 ب 11»
     * @param timeoutSeconds مهلت پاسخ به ثانیه؛ پیش‌فرض این سرویس ۳۰ ثانیه
     * @return مقدار data از نوع {@link VehicleInfoData} است
     */
    public static ApiResult<VehicleInfoData> post(String nationalCode, String plateNumber, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("nationalCode", nationalCode);
        body.put("plateNumber", plateNumber);

        return ApiIrClient.send(URL, body, VehicleInfoData.class, timeoutSeconds);
    }

    /** نسخه‌ی کوتاه با مهلت پیش‌فرض این سرویس */
    public static ApiResult<VehicleInfoData> post(String nationalCode, String plateNumber) {
        return post(nationalCode, plateNumber, defaultTimeout());
    }
}

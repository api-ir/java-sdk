/*
 * API.IR Java SDK
 * احراز مالکیت و مشخصات و مدل خودرو
 *
 * https://api.ir
 */
package ir.api.sdk.services;

import ir.api.sdk.ApiIrClient;
import ir.api.sdk.ApiIrConfig;
import ir.api.sdk.ApiResult;

import java.util.LinkedHashMap;
import java.util.Map;

/** استعلام مدل، سیستم، کاربری و رنگ خودرو با کد یک‌بارمصرف مالک */
public final class VehicleInfoService {

    private static final String URL = "https://s.api.ir/api/sw1/VehicleInfo";

    private VehicleInfoService() {
    }

    /**
     * نتیجه‌ی احراز مالکیت و مشخصات و مدل خودرو
     *
     * @param model    سال تولید خودرو
     * @param tip      tip
     * @param system   system
     * @param usage    usage
     * @param subUsage subUsage
     * @param color    color
     */
    public record VehicleInfoData(
            String model,
            VehicleInfoTip tip,
            VehicleInfoSystem system,
            VehicleInfoUsage usage,
            VehicleInfoSubUsage subUsage,
            VehicleInfoColor color) {
    }

    /**
     * بخشی از نتیجه: VehicleInfoTip
     *
     * @param code        شناسه تیپ
     * @param description مدل موتور
     */
    public record VehicleInfoTip(String code, String description) {
    }

    /**
     * بخشی از نتیجه: VehicleInfoSystem
     *
     * @param code        شناسه/کد سیستم
     * @param description شرح سیستم
     */
    public record VehicleInfoSystem(String code, String description) {
    }

    /**
     * بخشی از نتیجه: VehicleInfoUsage
     *
     * @param code        شناسه/کد کاربری
     * @param description شرح کاربری
     */
    public record VehicleInfoUsage(String code, String description) {
    }

    /**
     * بخشی از نتیجه: VehicleInfoSubUsage
     *
     * @param code        شناسه زیرکاربری
     * @param description شرح زیرکاربری
     */
    public record VehicleInfoSubUsage(String code, String description) {
    }

    /**
     * بخشی از نتیجه: VehicleInfoColor
     *
     * @param code        شناسه/کد رنگ
     * @param description شرح رنگ
     */
    public record VehicleInfoColor(String code, String description) {
    }

    /**
     * استعلام مدل، سیستم، کاربری و رنگ خودرو با کد یک‌بارمصرف مالک
     *
     * @param nationalCode   کد ملی
     * @param otpCode        کد یک‌بارمصرفی که VehicleInfoOtp برای مالک فرستاده است
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return نتیجه در data()، مثل data().model()
     */
    public static ApiResult<VehicleInfoData> post(String nationalCode, String otpCode, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("nationalCode", nationalCode);
        body.put("otpCode", otpCode);

        return ApiIrClient.send(URL, body, VehicleInfoData.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @param nationalCode کد ملی
     * @param otpCode      کد یک‌بارمصرفی که VehicleInfoOtp برای مالک فرستاده است
     * @return نتیجه در data()، مثل data().model()
     */
    public static ApiResult<VehicleInfoData> post(String nationalCode, String otpCode) {
        return post(nationalCode, otpCode, ApiIrConfig.timeoutSeconds);
    }
}

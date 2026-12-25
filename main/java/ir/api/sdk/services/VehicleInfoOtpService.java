/*
 * API.IR Java SDK
 * سرویس رمز OTP دریافت مشخصات و مدل خودرو
 *
 * https://api.ir
 */
package ir.api.sdk.services;

import ir.api.sdk.ApiIrClient;
import ir.api.sdk.ApiIrConfig;
import ir.api.sdk.ApiResult;

import java.util.LinkedHashMap;
import java.util.Map;

/** ارسال کد یک‌بارمصرف به مالک خودرو، پیش‌نیاز VehicleInfo */
public final class VehicleInfoOtpService {

    private static final String URL = "https://s.api.ir/api/sw1/VehicleInfoOtp";

    private VehicleInfoOtpService() {
    }

    /**
     * نتیجه‌ی سرویس رمز OTP دریافت مشخصات و مدل خودرو
     */
    public record VehicleInfoOtpData() {
    }

    /**
     * ارسال کد یک‌بارمصرف به مالک خودرو، پیش‌نیاز VehicleInfo
     *
     * @param nationalCode   کد ملی مالک خودرو
     * @param cardNumber     شماره بارکد پشت کارت خودرو
     * @param documentNumber شماره سند خودرو
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return نتیجه فقط با success() مشخص می‌شود
     */
    public static ApiResult<VehicleInfoOtpData> post(
            String nationalCode,
            String cardNumber,
            String documentNumber,
            int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("nationalCode", nationalCode);
        body.put("cardNumber", cardNumber);
        body.put("documentNumber", documentNumber);

        return ApiIrClient.send(URL, body, VehicleInfoOtpData.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @param nationalCode   کد ملی مالک خودرو
     * @param cardNumber     شماره بارکد پشت کارت خودرو
     * @param documentNumber شماره سند خودرو
     * @return نتیجه فقط با success() مشخص می‌شود
     */
    public static ApiResult<VehicleInfoOtpData> post(String nationalCode, String cardNumber, String documentNumber) {
        return post(nationalCode, cardNumber, documentNumber, ApiIrConfig.timeoutSeconds);
    }
}

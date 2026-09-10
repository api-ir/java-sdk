/*
 * API.IR Java SDK
 * استعلام تاریخچه پلاک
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

/**
 * با شماره پلاک و کد ملی مالک، تاریخچه‌ی کامل پلاک، مدل خودرو، سال ساخت و تاریخ نصب
 * و جداسازی آن را در یک نگاه مشاهده کنید.
 */
public final class PlateHistoryService {

    private static final String URL = "https://s.api.ir/api/sw1/PlateHistory";

    private PlateHistoryService() {
    }

    /** مهلت پیش‌فرض این سرویس به ثانیه — استعلام سبک، از تنظیم سراسری */
    private static int defaultTimeout() {
        return ApiIrConfig.timeoutSeconds;
    }

    /**
     * یک رکورد تاریخچه‌ی پلاک
     *
     * @param vehicleSystem سیستم خودرو
     * @param vehicleType   نوع وسیله نقلیه
     * @param installDate   تاریخ نصب پلاک
     * @param detachDate    تاریخ فک پلاک
     * @param vehicleModel  سال وسیله نقلیه
     */
    public record PlateHistoryItem(
            String vehicleSystem,
            String vehicleType,
            String installDate,
            String detachDate,
            String vehicleModel) {
    }

    /**
     * ساختار data در پاسخ استعلام تاریخچه پلاک
     *
     * @param plateHistory تاریخچه پلاک
     * @param description  شرح / وضعیت پلاک
     * @param serialNumber شماره سریال پلاک
     */
    public record PlateHistoryData(
            List<PlateHistoryItem> plateHistory,
            String description,
            String serialNumber) {
    }

    /**
     * @param nationalCode   کد ملی
     * @param plateNumber    پلاک به فرمت «ایران 11 – 1111 ب 11»
     * @param timeoutSeconds مهلت پاسخ به ثانیه؛ پیش‌فرض این سرویس ۳۰ ثانیه
     * @return مقدار data از نوع {@link PlateHistoryData} است
     */
    public static ApiResult<PlateHistoryData> post(String nationalCode, String plateNumber, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("nationalCode", nationalCode);
        body.put("plateNumber", plateNumber);

        return ApiIrClient.send(URL, body, PlateHistoryData.class, timeoutSeconds);
    }

    /** نسخه‌ی کوتاه با مهلت پیش‌فرض این سرویس */
    public static ApiResult<PlateHistoryData> post(String nationalCode, String plateNumber) {
        return post(nationalCode, plateNumber, defaultTimeout());
    }
}

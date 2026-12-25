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

/** تاریخچه‌ی پلاک، مدل خودرو و تاریخ نصب و فک */
public final class PlateHistoryService {

    private static final String URL = "https://s.api.ir/api/sw1/PlateHistory";

    private PlateHistoryService() {
    }

    /**
     * نتیجه‌ی استعلام تاریخچه پلاک
     *
     * @param plateHistory تاریخچه پلاک
     * @param description  شرح / وضعیت پلاک
     * @param serialNumber شماره سریال پلاک
     */
    public record PlateHistoryData(List<PlateHistoryItem> plateHistory, String description, String serialNumber) {
    }

    /**
     * بخشی از نتیجه: PlateHistoryItem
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
     * تاریخچه‌ی پلاک، مدل خودرو و تاریخ نصب و فک
     *
     * @param nationalCode   کد ملی
     * @param plateNumber    پلاک خودرو
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return نتیجه در data()، مثل data().plateHistory()
     */
    public static ApiResult<PlateHistoryData> post(String nationalCode, String plateNumber, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("nationalCode", nationalCode);
        body.put("plateNumber", plateNumber);

        return ApiIrClient.send(URL, body, PlateHistoryData.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @param nationalCode کد ملی
     * @param plateNumber  پلاک خودرو
     * @return نتیجه در data()، مثل data().plateHistory()
     */
    public static ApiResult<PlateHistoryData> post(String nationalCode, String plateNumber) {
        return post(nationalCode, plateNumber, ApiIrConfig.timeoutSeconds);
    }
}

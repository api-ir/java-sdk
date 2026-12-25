/*
 * API.IR Java SDK
 * وب سرویس معاینه فنی خودرو
 *
 * https://api.ir
 */
package ir.api.sdk.services;

import ir.api.sdk.ApiIrClient;
import ir.api.sdk.ApiIrConfig;
import ir.api.sdk.ApiResult;

import java.util.LinkedHashMap;
import java.util.Map;

/** استعلام معاینه فنی خودرو یا موتورسیکلت و تاریخ انقضای آن */
public final class TechnicalInspectionService {

    private static final String URL = "https://s.api.ir/api/sw1/TechnicalInspection";

    private TechnicalInspectionService() {
    }

    /**
     * نتیجه‌ی وب سرویس معاینه فنی خودرو
     *
     * @param vehicle           وسیله نقلیه
     * @param model             سال ساخت خودرو
     * @param statusDescription شرح وضعیت معاینه فنی
     * @param testType          نوع آزمون معاینه فنی
     * @param expirationDate    تاریخ انقضای معاینه فنی
     */
    public record TechnicalInspectionData(
            String vehicle,
            String model,
            String statusDescription,
            String testType,
            String expirationDate) {
    }

    /**
     * استعلام معاینه فنی خودرو یا موتورسیکلت و تاریخ انقضای آن
     *
     * @param plateNumber    پلاک خودرو یا موتورسیکلت
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return نتیجه در data()، مثل data().statusDescription()
     */
    public static ApiResult<TechnicalInspectionData> post(String plateNumber, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("plateNumber", plateNumber);

        return ApiIrClient.send(URL, body, TechnicalInspectionData.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @param plateNumber پلاک خودرو یا موتورسیکلت
     * @return نتیجه در data()، مثل data().statusDescription()
     */
    public static ApiResult<TechnicalInspectionData> post(String plateNumber) {
        return post(plateNumber, ApiIrConfig.timeoutSeconds);
    }
}

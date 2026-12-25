/*
 * API.IR Java SDK
 * استعلام کارت و سند خودرو
 *
 * https://api.ir
 */
package ir.api.sdk.services;

import com.fasterxml.jackson.annotation.JsonProperty;
import ir.api.sdk.ApiIrClient;
import ir.api.sdk.ApiIrConfig;
import ir.api.sdk.ApiResult;

import java.util.LinkedHashMap;
import java.util.Map;

/** استعلام وضعیت کارت خودرو و سند مالکیت */
public final class VehicleDocumentService {

    private static final String URL = "https://s.api.ir/api/sw1/VehicleDocument";

    private VehicleDocumentService() {
    }

    /**
     * نتیجه‌ی استعلام کارت و سند خودرو
     *
     * @param cardStatus            cardStatus
     * @param cardIssuanceDate      تاریخ صدور کارت خودرو
     * @param cardPrintDate         تاریخ چاپ کارت خودرو
     * @param isSmartCard           هوشمند بودن کارت خودرو (true: کارت هوشمند، false: کارت قدیمی کاغذی)
     * @param cardType              cardType
     * @param cardPostalBarcode     بارکد پستی کارت خودرو
     * @param documentStatus        وضعیت سند خودرو (0: چاپ نشده، 1: چاپ شده)
     * @param documentIssuanceDate  تاریخ صدور سند خودرو
     * @param documentPrintDate     تاریخ چاپ سند خودرو
     * @param documentType          documentType
     * @param documentPostalBarcode بارکد پستی سند خودرو
     */
    public record VehicleDocumentData(
            VehicleDocumentCardStatus cardStatus,
            String cardIssuanceDate,
            String cardPrintDate,
            @JsonProperty("isSmartCard") Boolean isSmartCard,
            VehicleDocumentCardType cardType,
            String cardPostalBarcode,
            Long documentStatus,
            String documentIssuanceDate,
            String documentPrintDate,
            VehicleDocumentDocumentType documentType,
            String documentPostalBarcode) {
    }

    /**
     * بخشی از نتیجه: VehicleDocumentCardStatus
     *
     * @param code        شناسه وضعیت کارت
     * @param description شرح وضعیت کارت
     */
    public record VehicleDocumentCardStatus(String code, String description) {
    }

    /**
     * بخشی از نتیجه: VehicleDocumentCardType
     *
     * @param code        شناسه نوع کارت
     * @param description شرح نوع کارت
     */
    public record VehicleDocumentCardType(String code, String description) {
    }

    /**
     * بخشی از نتیجه: VehicleDocumentDocumentType
     *
     * @param code        شناسه نوع سند
     * @param description شرح نوع سند
     */
    public record VehicleDocumentDocumentType(String code, String description) {
    }

    /**
     * استعلام وضعیت کارت خودرو و سند مالکیت
     *
     * @param nationalCode   کد ملی
     * @param plateNumber    پلاک خودرو
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return نتیجه در data()، مثل data().cardIssuanceDate()
     */
    public static ApiResult<VehicleDocumentData> post(String nationalCode, String plateNumber, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("nationalCode", nationalCode);
        body.put("plateNumber", plateNumber);

        return ApiIrClient.send(URL, body, VehicleDocumentData.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @param nationalCode کد ملی
     * @param plateNumber  پلاک خودرو
     * @return نتیجه در data()، مثل data().cardIssuanceDate()
     */
    public static ApiResult<VehicleDocumentData> post(String nationalCode, String plateNumber) {
        return post(nationalCode, plateNumber, ApiIrConfig.timeoutSeconds);
    }
}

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

/**
 * اطلاعات کارت خودرو و سند مالکیت برای تایید صحت و اعتبار مدارک مالکیت وسیله نقلیه؛
 * جلوگیری از جعل مدارک در معاملات و نقل‌وانتقالات. فرمت صحیح پلاک: 635ب11ایران20
 */
public final class VehicleCardService {

    private static final String URL = "https://s.api.ir/api/sw1/VehicleCard";

    private VehicleCardService() {
    }

    /** مهلت پیش‌فرض این سرویس به ثانیه — استعلام سبک، از تنظیم سراسری */
    private static int defaultTimeout() {
        return ApiIrConfig.timeoutSeconds;
    }

    /**
     * وضعیت کارت
     *
     * @param id          شناسه
     * @param description شرح
     */
    public record CardStatus(int id, String description) {
    }

    /**
     * نوع کارت
     *
     * @param id          شناسه
     * @param description شرح
     */
    public record CardType(int id, String description) {
    }

    /**
     * نوع سند
     *
     * @param id          شناسه
     * @param description شرح
     */
    public record DocumentType(int id, String description) {
    }

    /**
     * ساختار data در پاسخ استعلام کارت و سند خودرو
     *
     * @param cardPostalBarcode    بارکد پستی کارت
     * @param cardStatus           وضعیت کارت
     * @param cardIssuanceDate     تاریخ صدور کارت
     * @param cardPrintDate        تاریخ چاپ کارت
     * @param isSmart              کارت هوشمند هست یا نه
     * @param cardType             نوع کارت
     * @param documentStatus       وضعیت سند
     * @param documentIssuanceDate تاریخ صدور سند
     * @param documentPrintDate    تاریخ چاپ سند
     * @param documentType         نوع سند
     */
    public record VehicleCardData(
            String cardPostalBarcode,
            CardStatus cardStatus,
            String cardIssuanceDate,
            String cardPrintDate,
            @JsonProperty("isSmart") boolean isSmart,
            CardType cardType,
            int documentStatus,
            String documentIssuanceDate,
            String documentPrintDate,
            DocumentType documentType) {
    }

    /**
     * @param nationalCode   کد ملی
     * @param plateNumber    پلاک به فرمت «ایران 11 – 1111 ب 11»
     * @param timeoutSeconds مهلت پاسخ به ثانیه؛ پیش‌فرض این سرویس ۳۰ ثانیه
     * @return مقدار data از نوع {@link VehicleCardData} است
     */
    public static ApiResult<VehicleCardData> post(String nationalCode, String plateNumber, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("nationalCode", nationalCode);
        body.put("plateNumber", plateNumber);

        return ApiIrClient.send(URL, body, VehicleCardData.class, timeoutSeconds);
    }

    /** نسخه‌ی کوتاه با مهلت پیش‌فرض این سرویس */
    public static ApiResult<VehicleCardData> post(String nationalCode, String plateNumber) {
        return post(nationalCode, plateNumber, defaultTimeout());
    }
}

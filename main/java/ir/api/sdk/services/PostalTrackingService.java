/*
 * API.IR Java SDK
 * سرویس رهیگیری بسته پستی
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

/** پیگیری وضعیت و رویدادهای مرسوله‌ی پستی با کد رهگیری */
public final class PostalTrackingService {

    private static final String URL = "https://s.api.ir/api/sw1/PostalTracking";

    private PostalTrackingService() {
    }

    /**
     * نتیجه‌ی سرویس رهیگیری بسته پستی
     *
     * @param postType              نوع ارسال
     * @param sourcePostOffice      دفتر پست مبدا
     * @param source                مبدا
     * @param destination           مقصد
     * @param senderName            فرستنده
     * @param receiverName          گیرنده
     * @param sourcePostalCode      کدپستی مبدا
     * @param destinationPostalCode کدپستی مقصد
     * @param weight                وزن
     * @param totalAmount           هزینه
     * @param details               جزئیات
     */
    public record PostalTrackingData(
            String postType,
            String sourcePostOffice,
            String source,
            String destination,
            String senderName,
            String receiverName,
            String sourcePostalCode,
            String destinationPostalCode,
            String weight,
            String totalAmount,
            List<PostalTrackingItem> details) {
    }

    /**
     * بخشی از نتیجه: PostalTrackingItem
     *
     * @param date       تاریخ
     * @param event      رویداد
     * @param id         شماره
     * @param postalNode موقعیت پستی
     * @param time       ساعت
     */
    public record PostalTrackingItem(
            String date,
            String event,
            String id,
            String postalNode,
            String time) {
    }

    /**
     * پیگیری وضعیت و رویدادهای مرسوله‌ی پستی با کد رهگیری
     *
     * @param trackingCode   کد رهگیری مرسوله
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return نتیجه در data()، مثل data().details()
     */
    public static ApiResult<PostalTrackingData> post(String trackingCode, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("trackingCode", trackingCode);

        return ApiIrClient.send(URL, body, PostalTrackingData.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @param trackingCode کد رهگیری مرسوله
     * @return نتیجه در data()، مثل data().details()
     */
    public static ApiResult<PostalTrackingData> post(String trackingCode) {
        return post(trackingCode, ApiIrConfig.timeoutSeconds);
    }
}

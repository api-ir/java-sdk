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

/**
 * با کد پیگیری مرسوله، نوع ارسال، مبدا و مقصد، فرستنده و گیرنده، وزن، هزینه و
 * تمامی رویدادهای مسیر بسته از تولید بارکد تا تحویل نهایی را نمایش می‌دهد.
 */
public final class PostalTrackingService {

    private static final String URL = "https://s.api.ir/api/sw1/PostalTracking";

    private PostalTrackingService() {
    }

    /** مهلت پیش‌فرض این سرویس به ثانیه — استعلام سبک، از تنظیم سراسری */
    private static int defaultTimeout() {
        return ApiIrConfig.timeoutSeconds;
    }

    /**
     * یک رویداد مسیر بسته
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
     * ساختار data در پاسخ رهگیری بسته پستی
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
     * @param details               جزئیات رویدادها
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
     * @param trackingCode   کد رهگیری مرسوله
     * @param timeoutSeconds مهلت پاسخ به ثانیه؛ پیش‌فرض این سرویس ۳۰ ثانیه
     * @return مقدار data از نوع {@link PostalTrackingData} است
     */
    public static ApiResult<PostalTrackingData> post(String trackingCode, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("trackingCode", trackingCode);

        return ApiIrClient.send(URL, body, PostalTrackingData.class, timeoutSeconds);
    }

    /** نسخه‌ی کوتاه با مهلت پیش‌فرض این سرویس */
    public static ApiResult<PostalTrackingData> post(String trackingCode) {
        return post(trackingCode, defaultTimeout());
    }
}

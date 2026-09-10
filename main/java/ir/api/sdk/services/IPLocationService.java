/*
 * API.IR Java SDK
 * وب سرویس تشخیص موقعیت IP
 *
 * https://api.ir
 */

package ir.api.sdk.services;

import ir.api.sdk.ApiIrClient;
import ir.api.sdk.ApiIrConfig;
import ir.api.sdk.ApiResult;

import java.util.LinkedHashMap;
import java.util.Map;

/** لوکیشن یک IP را برمی‌گرداند. */
public final class IPLocationService {

    private static final String URL = "https://s.api.ir/api/sw1/IPLocation";

    private IPLocationService() {
    }

    /** مهلت پیش‌فرض این سرویس به ثانیه — استعلام سبک، از تنظیم سراسری */
    private static int defaultTimeout() {
        return ApiIrConfig.timeoutSeconds;
    }

    /**
     * ساختار data در پاسخ تشخیص موقعیت IP
     *
     * @param query       آی‌پی استعلام‌شده
     * @param status      وضعیت
     * @param country     کشور
     * @param countryCode کد کشور
     * @param region      کد منطقه
     * @param regionName  نام منطقه
     * @param city        شهر
     * @param zip         کد پستی
     * @param lat         طول جغرافیایی
     * @param lon         عرض جغرافیایی
     * @param timezone    منطقه‌ی زمانی
     * @param isp         آی‌اس‌پی
     * @param org         سازمان
     * @param as          شناسه‌ی بین‌المللی سیستم شبکه
     */
    public record IPLocationData(
            String query,
            String status,
            String country,
            String countryCode,
            String region,
            String regionName,
            String city,
            String zip,
            double lat,
            double lon,
            String timezone,
            String isp,
            String org,
            String as) {
    }

    /**
     * @param ip             آی‌پی ورژن ۴
     * @param timeoutSeconds مهلت پاسخ به ثانیه؛ پیش‌فرض این سرویس ۳۰ ثانیه
     * @return مقدار data از نوع {@link IPLocationData} است
     */
    public static ApiResult<IPLocationData> post(String ip, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("ip", ip);

        return ApiIrClient.send(URL, body, IPLocationData.class, timeoutSeconds);
    }

    /** نسخه‌ی کوتاه با مهلت پیش‌فرض این سرویس */
    public static ApiResult<IPLocationData> post(String ip) {
        return post(ip, defaultTimeout());
    }
}

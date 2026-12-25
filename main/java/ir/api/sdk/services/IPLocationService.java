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

/** دریافت موقعیت جغرافیایی یک IP */
public final class IPLocationService {

    private static final String URL = "https://s.api.ir/api/sw1/IPLocation";

    private IPLocationService() {
    }

    /**
     * نتیجه‌ی وب سرویس تشخیص موقعیت IP
     *
     * @param query       آی پی استعلام شده
     * @param status      وضعیت
     * @param country     کشور
     * @param countryCode کد کشور
     * @param region      کد منطقه
     * @param regionName  نام منطقه
     * @param city        شهر
     * @param zip         کد پستی
     * @param lat         طول جغرافیایی
     * @param lon         عرض جغرافیایی
     * @param timezone    منطقه
     * @param isp         آی اس پی
     * @param org         سازمان
     * @param as          شناسه بین‌المللی سیستم شبکه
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
     * دریافت موقعیت جغرافیایی یک IP
     *
     * @param ip             نشانی IP نسخه‌ی ۴
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return نتیجه در data()، مثل data().country()
     */
    public static ApiResult<IPLocationData> post(String ip, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("ip", ip);

        return ApiIrClient.send(URL, body, IPLocationData.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @param ip نشانی IP نسخه‌ی ۴
     * @return نتیجه در data()، مثل data().country()
     */
    public static ApiResult<IPLocationData> post(String ip) {
        return post(ip, ApiIrConfig.timeoutSeconds);
    }
}

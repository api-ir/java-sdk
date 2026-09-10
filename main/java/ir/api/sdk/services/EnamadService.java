/*
 * API.IR Java SDK
 * استعلام دارنده اینماد
 *
 * https://api.ir
 */

package ir.api.sdk.services;

import ir.api.sdk.ApiIrClient;
import ir.api.sdk.ApiIrConfig;
import ir.api.sdk.ApiResult;

import java.util.LinkedHashMap;
import java.util.Map;

/** استعلام وضعیت نماد اعتماد الکترونیکی (اینماد) یک وب‌سایت. */
public final class EnamadService {

    private static final String URL = "https://s.api.ir/api/sw1/Enamad";

    private EnamadService() {
    }

    /** مهلت پیش‌فرض این سرویس به ثانیه — استعلام سبک، از تنظیم سراسری */
    private static int defaultTimeout() {
        return ApiIrConfig.timeoutSeconds;
    }

    /**
     * ساختار data در پاسخ استعلام اینماد
     *
     * @param domain   نام دامنه
     * @param title    عنوان
     * @param province استان
     * @param city     شهر
     * @param star     تعداد ستاره
     * @param addDate  تاریخ ثبت
     * @param expDate  تاریخ انقضا
     */
    public record EnamadData(
            String domain,
            String title,
            String province,
            String city,
            Integer star,
            String addDate,
            String expDate) {
    }

    /**
     * @param domain         نام دامنه
     * @param timeoutSeconds مهلت پاسخ به ثانیه؛ پیش‌فرض این سرویس ۳۰ ثانیه
     * @return مقدار data از نوع {@link EnamadData} است
     */
    public static ApiResult<EnamadData> post(String domain, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("domain", domain);

        return ApiIrClient.send(URL, body, EnamadData.class, timeoutSeconds);
    }

    /** نسخه‌ی کوتاه با مهلت پیش‌فرض این سرویس */
    public static ApiResult<EnamadData> post(String domain) {
        return post(domain, defaultTimeout());
    }
}

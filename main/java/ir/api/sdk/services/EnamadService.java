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

/** استعلام وضعیت نماد اعتماد الکترونیکی یک وب‌سایت */
public final class EnamadService {

    private static final String URL = "https://s.api.ir/api/sw1/Enamad";

    private EnamadService() {
    }

    /**
     * نتیجه‌ی استعلام دارنده اینماد
     *
     * @param domain   domain
     * @param title    title
     * @param province province
     * @param city     city
     * @param star     star
     * @param addDate  addDate
     * @param expDate  expDate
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
     * استعلام وضعیت نماد اعتماد الکترونیکی یک وب‌سایت
     *
     * @param domain         نام دامنه
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return نتیجه در data()، مثل data().title()
     */
    public static ApiResult<EnamadData> post(String domain, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("domain", domain);

        return ApiIrClient.send(URL, body, EnamadData.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @param domain نام دامنه
     * @return نتیجه در data()، مثل data().title()
     */
    public static ApiResult<EnamadData> post(String domain) {
        return post(domain, ApiIrConfig.timeoutSeconds);
    }
}

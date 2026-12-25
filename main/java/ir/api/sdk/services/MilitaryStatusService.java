/*
 * API.IR Java SDK
 * استعلام خدمت سربازی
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

/** استعلام وضعیت نظام وظیفه با کد ملی و تاریخ تولد */
public final class MilitaryStatusService {

    private static final String URL = "https://s.api.ir/api/sw1/MilitaryStatus";

    private MilitaryStatusService() {
    }

    /**
     * نتیجه‌ی استعلام خدمت سربازی
     *
     * @param isAllowed مجاز بودن شخص از نظر وضعیت نظام وظیفه
     */
    public record MilitaryStatusData(@JsonProperty("isAllowed") boolean isAllowed) {
    }

    /**
     * استعلام وضعیت نظام وظیفه با کد ملی و تاریخ تولد
     *
     * @param nationalCode   کد ملی
     * @param birthDate      تاریخ تولد شمسی با قالب 1370/05/20
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return نتیجه در data()، مثل data().isAllowed()
     */
    public static ApiResult<MilitaryStatusData> post(String nationalCode, String birthDate, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("nationalCode", nationalCode);
        body.put("birthDate", birthDate);

        return ApiIrClient.send(URL, body, MilitaryStatusData.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @param nationalCode کد ملی
     * @param birthDate    تاریخ تولد شمسی با قالب 1370/05/20
     * @return نتیجه در data()، مثل data().isAllowed()
     */
    public static ApiResult<MilitaryStatusData> post(String nationalCode, String birthDate) {
        return post(nationalCode, birthDate, ApiIrConfig.timeoutSeconds);
    }
}

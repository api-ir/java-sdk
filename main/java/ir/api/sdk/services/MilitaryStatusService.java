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

/**
 * با دریافت کد ملی و تاریخ تولد، وضعیت نظام وظیفه را ارائه می‌دهد؛ برای احراز اصالت
 * و بررسی وضعیت خدمت در فرآیندهای استخدامی و اداری.
 */
public final class MilitaryStatusService {

    private static final String URL = "https://s.api.ir/api/sw1/MilitaryStatus";

    private MilitaryStatusService() {
    }

    /** مهلت پیش‌فرض این سرویس به ثانیه — استعلام سبک، از تنظیم سراسری */
    private static int defaultTimeout() {
        return ApiIrConfig.timeoutSeconds;
    }

    /**
     * ساختار data در پاسخ استعلام خدمت سربازی
     *
     * @param isAllowed مجاز بودن شخص از نظر وضعیت نظام وظیفه
     */
    public record MilitaryStatusData(@JsonProperty("isAllowed") boolean isAllowed) {
    }

    /**
     * @param nationalCode   کد ملی شخص جهت استعلام وضعیت نظام وظیفه
     * @param birthDate      تاریخ تولد شخص به فرمت yyyy/mm/dd
     * @param timeoutSeconds مهلت پاسخ به ثانیه؛ پیش‌فرض این سرویس ۳۰ ثانیه
     * @return مقدار data از نوع {@link MilitaryStatusData} است
     */
    public static ApiResult<MilitaryStatusData> post(String nationalCode, String birthDate, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("nationalCode", nationalCode);
        body.put("birthDate", birthDate);

        return ApiIrClient.send(URL, body, MilitaryStatusData.class, timeoutSeconds);
    }

    /** نسخه‌ی کوتاه با مهلت پیش‌فرض این سرویس */
    public static ApiResult<MilitaryStatusData> post(String nationalCode, String birthDate) {
        return post(nationalCode, birthDate, defaultTimeout());
    }
}

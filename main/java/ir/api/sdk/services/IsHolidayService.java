/*
 * API.IR Java SDK
 * استعلام تعطیلی امروز
 *
 * https://api.ir
 */
package ir.api.sdk.services;

import ir.api.sdk.ApiIrClient;
import ir.api.sdk.ApiIrConfig;
import ir.api.sdk.ApiResult;

import java.util.LinkedHashMap;
import java.util.Map;

/** تعیین تعطیل بودن امروز برای اجرا یا توقف سرویس‌ها */
public final class IsHolidayService {

    private static final String URL = "https://s.api.ir/api/sw1/IsHoliday";

    private IsHolidayService() {
    }

    /**
     * تعیین تعطیل بودن امروز برای اجرا یا توقف سرویس‌ها
     *
     * @param weekend        تعطیلات آخر هفته هم در نظر گرفته شود
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return مقدار data() برابر true یعنی امروز تعطیل است
     */
    public static ApiResult<Boolean> post(Boolean weekend, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("weekend", weekend);

        return ApiIrClient.send(URL, body, Boolean.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @param weekend تعطیلات آخر هفته هم در نظر گرفته شود
     * @return مقدار data() برابر true یعنی امروز تعطیل است
     */
    public static ApiResult<Boolean> post(Boolean weekend) {
        return post(weekend, ApiIrConfig.timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه بدون ورودی‌های اختیاری
     *
     * @return مقدار data() برابر true یعنی امروز تعطیل است
     */
    public static ApiResult<Boolean> post() {
        return post(null);
    }
}

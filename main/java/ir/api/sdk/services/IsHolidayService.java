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

/**
 * تعیین وضعیت تعطیل بودن امروز؛ برای اجرا یا توقف برخی سرویس‌ها در روزهای تعطیل کاربرد دارد.
 */
public final class IsHolidayService {

    private static final String URL = "https://s.api.ir/api/sw1/IsHoliday";

    /** پیش‌فرض OpenAPI: تعطیلات آخر هفته هم لحاظ شود */
    private static final boolean DEFAULT_WEEKEND = true;

    private IsHolidayService() {
    }

    /** مهلت پیش‌فرض این سرویس به ثانیه — استعلام سبک، از تنظیم سراسری */
    private static int defaultTimeout() {
        return ApiIrConfig.timeoutSeconds;
    }

    /**
     * @param weekend        تعطیلات آخر هفته هم لحاظ شود؟
     * @param timeoutSeconds مهلت پاسخ به ثانیه؛ پیش‌فرض این سرویس ۳۰ ثانیه
     * @return مقدار data از نوع Boolean است (true یعنی امروز تعطیل است)
     */
    public static ApiResult<Boolean> post(boolean weekend, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("weekend", weekend);

        return ApiIrClient.send(URL, body, Boolean.class, timeoutSeconds);
    }

    /** نسخه‌ی کوتاه با مهلت پیش‌فرض این سرویس */
    public static ApiResult<Boolean> post(boolean weekend) {
        return post(weekend, defaultTimeout());
    }

    /** نسخه‌ی کوتاه با مقدار پیش‌فرض (weekend = true) */
    public static ApiResult<Boolean> post() {
        return post(DEFAULT_WEEKEND);
    }
}

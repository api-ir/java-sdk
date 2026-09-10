/*
 * API.IR Java SDK
 * وب سرویس دریافت IP برنامه (کلاینت)
 *
 * https://api.ir
 */

package ir.api.sdk.services;

import ir.api.sdk.ApiIrClient;
import ir.api.sdk.ApiIrConfig;
import ir.api.sdk.ApiResult;

import java.util.Map;

/**
 * شناسه‌ی IP شما را برمی‌گرداند؛ برای بررسی اتصال به اینترنت، تنظیمات دیگر
 * یا محدودیت IP روی کلیدها کاربرد دارد.
 */
public final class MyIPService {

    private static final String URL = "https://s.api.ir/api/sw1/MyIP";

    private MyIPService() {
    }

    /** مهلت پیش‌فرض این سرویس به ثانیه — پاسخ رشته‌ای کوتاه، از تنظیم سراسری */
    private static int defaultTimeout() {
        return ApiIrConfig.timeoutSeconds;
    }

    /**
     * این سرویس ورودی ندارد و بدنه‌ی {@code {}} ارسال می‌شود.
     *
     * @param timeoutSeconds مهلت پاسخ به ثانیه؛ پیش‌فرض این سرویس ۳۰ ثانیه
     * @return مقدار data از نوع String است (IP برنامه)
     */
    public static ApiResult<String> post(int timeoutSeconds) {
        Map<String, Object> body = Map.of();

        return ApiIrClient.send(URL, body, String.class, timeoutSeconds);
    }

    /** نسخه‌ی کوتاه با مهلت پیش‌فرض این سرویس */
    public static ApiResult<String> post() {
        return post(defaultTimeout());
    }
}

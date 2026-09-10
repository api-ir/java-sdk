/*
 * API.IR Java SDK
 * وب سرویس بگراند پویا برنامه
 *
 * https://api.ir
 */

package ir.api.sdk.services;

import ir.api.sdk.ApiIrClient;
import ir.api.sdk.ApiIrConfig;
import ir.api.sdk.ApiResult;

import java.util.Map;

/** ارائه‌ی روزانه‌ی تصاویر پس‌زمینه‌ی جدید از سراسر جهان برای جذاب‌تر کردن محیط نرم‌افزار و سایت. */
public final class WallpaperService {

    private static final String URL = "https://s.api.ir/api/sw1/Wallpaper";

    private WallpaperService() {
    }

    /** مهلت پیش‌فرض این سرویس به ثانیه — پاسخ رشته‌ای کوتاه، از تنظیم سراسری */
    private static int defaultTimeout() {
        return ApiIrConfig.timeoutSeconds;
    }

    /**
     * این سرویس ورودی ندارد و بدنه‌ی {@code {}} ارسال می‌شود.
     *
     * @param timeoutSeconds مهلت پاسخ به ثانیه؛ پیش‌فرض این سرویس ۳۰ ثانیه
     * @return مقدار data از نوع String است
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

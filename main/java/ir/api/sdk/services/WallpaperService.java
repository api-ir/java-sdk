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

import java.util.LinkedHashMap;
import java.util.Map;

/** دریافت روزانه‌ی تصویر پس‌زمینه‌ی جدید برای نرم‌افزار یا سایت */
public final class WallpaperService {

    private static final String URL = "https://s.api.ir/api/sw1/Wallpaper";

    private WallpaperService() {
    }

    /**
     * دریافت روزانه‌ی تصویر پس‌زمینه‌ی جدید برای نرم‌افزار یا سایت
     *
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return نتیجه در data()
     */
    public static ApiResult<String> post(int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();

        return ApiIrClient.send(URL, body, String.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @return نتیجه در data()
     */
    public static ApiResult<String> post() {
        return post(ApiIrConfig.timeoutSeconds);
    }
}

/*
 * API.IR Java SDK
 * Echo — سرویس تست و پیاده‌سازی رایگان (Sandbox)
 *
 * https://api.ir
 */

package ir.api.sdk.services;

import ir.api.sdk.ApiIrClient;
import ir.api.sdk.ApiIrConfig;
import ir.api.sdk.ApiResult;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * سرویس Echo برای تمرین، تست، دیباگ و پیاده‌سازی صحیح و رایگان وب‌سرویس‌ها پیش از
 * پیاده‌سازی عملیاتی. ساختار آن با دیگر وب‌سرویس‌ها یکسان است.
 */
public final class EchoService {

    private static final String URL = "https://s.api.ir/api/Sandbox/Echo";

    private EchoService() {
    }

    /** مهلت پیش‌فرض این سرویس به ثانیه — سرویس سبک تست، از تنظیم سراسری */
    private static int defaultTimeout() {
        return ApiIrConfig.timeoutSeconds;
    }

    /**
     * ساختار data در پاسخ Echo
     *
     * @param greeting    دیتای نمونه‌ی رشته‌ای: پیام خوش‌آمدگویی
     * @param job         دیتای نمونه‌ی رشته‌ای: شغل
     * @param quirks      دیتای نمونه‌ی لیست: خصوصیات
     * @param tokenStatus دیتای نمونه‌ی بولین: وضعیت توکن/کلید
     */
    public record EchoData(
            String greeting,
            String job,
            List<String> quirks,
            boolean tokenStatus) {
    }

    /**
     * @param name           نام شما؟
     * @param timeoutSeconds مهلت پاسخ به ثانیه؛ پیش‌فرض این سرویس ۳۰ ثانیه
     * @return مقدار data از نوع {@link EchoData} است
     */
    public static ApiResult<EchoData> post(String name, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("name", name);

        return ApiIrClient.send(URL, body, EchoData.class, timeoutSeconds);
    }

    /** نسخه‌ی کوتاه با مهلت پیش‌فرض این سرویس */
    public static ApiResult<EchoData> post(String name) {
        return post(name, defaultTimeout());
    }
}

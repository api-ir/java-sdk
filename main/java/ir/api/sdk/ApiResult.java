/*
 * API.IR Java SDK
 * قرارداد خروجی همه‌ی سرویس‌ها
 *
 * https://api.ir
 */

package ir.api.sdk;

/**
 * نتیجه‌ی یکسان همه‌ی فراخوانی‌های api.ir
 *
 * <p>همیشه اول {@link #success()} را بررسی کنید، سپس در صورت {@code null} نبودن
 * {@link #data()}، مقدار آن را بخوانید.</p>
 *
 * @param success  فقط وقتی true است که سرویس هم true برگردانده باشد
 * @param code     فیلد code سرویس
 * @param message  در حالت خطا هرگز null نیست
 * @param data     فیلد data سرویس
 * @param <T>      نوع فیلد data
 */
public record ApiResult<T>(
        boolean success,
        int code,
        String message,
        T data) {

    /** ساخت خروجی خطا با همان ساختار پاسخ موفق */
    public static <T> ApiResult<T> fail(String message, int code) {
        return new ApiResult<>(false, code, message, null);
    }

    /** ساخت خروجی خطای اتصال یا پاسخ غیرقابل تبدیل */
    public static <T> ApiResult<T> fail(String message) {
        return fail(message, 0);
    }

    /** نسخه‌ای از همین نتیجه با پیام متفاوت */
    public ApiResult<T> withMessage(String newMessage) {
        return new ApiResult<>(success, code, newMessage, data);
    }
}

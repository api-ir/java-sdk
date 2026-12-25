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
 * @param <T>      نوع نتیجه‌ی سرویس
 * @param success  فقط وقتی true است که success سرویس true باشد
 * @param code     فیلد code سرویس
 * @param message  فیلد message سرویس، یا دلیل خطایی که SDK تشخیص داده است
 * @param data     فیلد data سرویس؛ در حالت خطا خالی است
 */
public record ApiResult<T>(
        boolean success,
        int code,
        String message,
        T data) {

    /**
     * ساخت خروجی خطا با همان ساختار پاسخ موفق
     *
     * @param <T>     نوع نتیجه‌ی سرویس
     * @param message متن خطا
     * @param code    کد خطا
     * @return خروجی ناموفق با data خالی
     */
    public static <T> ApiResult<T> fail(String message, int code) {
        return new ApiResult<>(false, code, message, null);
    }

    /**
     * ساخت خروجی خطای اتصال یا پاسخ غیرقابل تبدیل
     *
     * @param <T>     نوع نتیجه‌ی سرویس
     * @param message متن خطا
     * @return خروجی ناموفق با کد صفر و data خالی
     */
    public static <T> ApiResult<T> fail(String message) {
        return fail(message, 0);
    }

    /**
     * نسخه‌ای از همین نتیجه با پیام متفاوت
     *
     * @param newMessage پیام جدید
     * @return نتیجه‌ی جدید با همان success، code و data
     */
    public ApiResult<T> withMessage(String newMessage) {
        return new ApiResult<>(success, code, newMessage, data);
    }
}

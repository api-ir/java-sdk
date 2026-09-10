/*
 * API.IR Java SDK
 * استعلام تسهیلات فعال بانکی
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
 * مشاهده‌ی تسهیلات و وام‌های فعال مشتری: مجموع وام‌های دریافتی، مانده‌ی بدهی و
 * تسهیلات سررسیدگذشته یا معوق؛ برای اعتبارسنجی و تصمیم‌گیری مالی.
 */
public final class ActiveLoansService {

    private static final String URL = "https://s.api.ir/api/sw1/ActiveLoans";

    private ActiveLoansService() {
    }

    /** مهلت پیش‌فرض این سرویس به ثانیه — استعلام سبک، از تنظیم سراسری */
    private static int defaultTimeout() {
        return ApiIrConfig.timeoutSeconds;
    }

    /**
     * جزئیات تسهیلات
     *
     * @param nationalCode           کد ملی کاربر
     * @param name                   نام و نام خانوادگی کاربر
     * @param totalAmount            مجموع مبلغ تسهیلات
     * @param debtTotalAmount        مجموع تسهیلات مانده
     * @param pastExpiredTotalAmount مانده‌ی سررسیدگذشته
     * @param deferredTotalAmount    مانده‌ی معوق
     * @param suspiciousTotalAmount  مانده‌ی مشکوک‌الوصول
     * @param dishonored             مبلغ تسهیلات یا تعهدات برگشتی
     */
    public record ActiveLoansDetails(
            String nationalCode,
            String name,
            long totalAmount,
            long debtTotalAmount,
            long pastExpiredTotalAmount,
            long deferredTotalAmount,
            long suspiciousTotalAmount,
            long dishonored) {
    }

    /**
     * ساختار data در پاسخ استعلام تسهیلات فعال
     *
     * @param count تعداد تسهیلات فعال کاربر
     * @param info  جزئیات (ممکن است null باشد)
     */
    public record ActiveLoansData(
            int count,
            ActiveLoansDetails info) {
    }

    /**
     * @param nationalCode   کد ملی یا شناسه ملی
     * @param timeoutSeconds مهلت پاسخ به ثانیه؛ پیش‌فرض این سرویس ۳۰ ثانیه
     * @return مقدار data از نوع {@link ActiveLoansData} است
     */
    public static ApiResult<ActiveLoansData> post(String nationalCode, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("nationalCode", nationalCode);

        return ApiIrClient.send(URL, body, ActiveLoansData.class, timeoutSeconds);
    }

    /** نسخه‌ی کوتاه با مهلت پیش‌فرض این سرویس */
    public static ApiResult<ActiveLoansData> post(String nationalCode) {
        return post(nationalCode, defaultTimeout());
    }
}

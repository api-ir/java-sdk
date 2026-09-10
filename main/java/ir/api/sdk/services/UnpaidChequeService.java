/*
 * API.IR Java SDK
 * استعلام تعداد چک برگشتی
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
 * استعلام تعداد و مبلغ چک‌های برگشت‌خورده؛ برای ارزیابی و مدیریت ریسک اعتباری مشتریان.
 * این سرویس به کسب‌وکارها در سطح ۲ قابل ارائه است.
 */
public final class UnpaidChequeService {

    private static final String URL = "https://s.api.ir/api/sw1/UnpaidCheque";

    private UnpaidChequeService() {
    }

    /** مهلت پیش‌فرض این سرویس به ثانیه — استعلام سبک، از تنظیم سراسری */
    private static int defaultTimeout() {
        return ApiIrConfig.timeoutSeconds;
    }

    /**
     * ساختار data در پاسخ استعلام چک برگشتی
     *
     * @param count            تعداد چک برگشتی
     * @param sumAmount        جمع مبلغ چک‌های برگشتی
     * @param sumBouncedAmount جمع مبلغ برگشتی چک‌ها
     */
    public record UnpaidChequeData(
            Integer count,
            Long sumAmount,
            Long sumBouncedAmount) {
    }

    /**
     * @param nationalCode   کد ملی
     * @param timeoutSeconds مهلت پاسخ به ثانیه؛ پیش‌فرض این سرویس ۳۰ ثانیه
     * @return مقدار data از نوع {@link UnpaidChequeData} است
     */
    public static ApiResult<UnpaidChequeData> post(String nationalCode, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("nationalCode", nationalCode);

        return ApiIrClient.send(URL, body, UnpaidChequeData.class, timeoutSeconds);
    }

    /** نسخه‌ی کوتاه با مهلت پیش‌فرض این سرویس */
    public static ApiResult<UnpaidChequeData> post(String nationalCode) {
        return post(nationalCode, defaultTimeout());
    }
}

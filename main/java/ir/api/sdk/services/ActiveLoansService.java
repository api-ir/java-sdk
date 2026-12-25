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

/** استعلام تسهیلات و وام‌های فعال، مانده بدهی و معوقات */
public final class ActiveLoansService {

    private static final String URL = "https://s.api.ir/api/sw1/ActiveLoans";

    private ActiveLoansService() {
    }

    /**
     * نتیجه‌ی استعلام تسهیلات فعال بانکی
     *
     * @param count تعداد تسهیلات فعال کاربر
     * @param info  info
     */
    public record ActiveLoansData(int count, ActiveLoansDetails info) {
    }

    /**
     * بخشی از نتیجه: ActiveLoansDetails
     *
     * @param nationalCode           کد ملی کاربر
     * @param name                   نام و نام خانوادگی کاربر
     * @param totalAmount            مجموع مبلغ تسهیلات
     * @param debtTotalAmount        مجموع تسهیلات مانده
     * @param pastExpiredTotalAmount مانده سررسید گذشته
     * @param deferredTotalAmount    مانده معوق
     * @param suspiciousTotalAmount  مانده مشکوک‌الوصول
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
     * استعلام تسهیلات و وام‌های فعال، مانده بدهی و معوقات
     *
     * @param nationalCode   کد ملی یا شناسه ملی
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return نتیجه در data()، مثل data().count()
     */
    public static ApiResult<ActiveLoansData> post(String nationalCode, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("nationalCode", nationalCode);

        return ApiIrClient.send(URL, body, ActiveLoansData.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @param nationalCode کد ملی یا شناسه ملی
     * @return نتیجه در data()، مثل data().count()
     */
    public static ApiResult<ActiveLoansData> post(String nationalCode) {
        return post(nationalCode, ApiIrConfig.timeoutSeconds);
    }
}

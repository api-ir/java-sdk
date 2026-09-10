/*
 * API.IR Java SDK
 * استعلام تعداد چک برگشتی پرو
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
 * نسخه‌ی پرو چک برگشتی: علاوه بر تعداد و مبلغ، لیست چک‌ها به‌همراه اطلاعات شعبه‌ی
 * برگشت‌دهنده برگردانده می‌شود. این نسخه فقط به شرکت‌ها و سازمان‌ها قابل ارائه است.
 */
public final class UnpaidChequeProService {

    private static final String URL = "https://s.api.ir/api/sw1/UnpaidChequePro";

    private UnpaidChequeProService() {
    }

    /** مهلت پیش‌فرض این سرویس به ثانیه — استعلام سبک، از تنظیم سراسری */
    private static int defaultTimeout() {
        return ApiIrConfig.timeoutSeconds;
    }

    /**
     * یک چک برگشتی
     *
     * @param accountNumber         شماره حساب مربوط به چک
     * @param amount                مبلغ چک برگشتی
     * @param bouncedAmount         مبلغ برگشتی
     * @param bankCode              کد بانک صادرکننده چک
     * @param branchCode            کد شعبه صادرکننده چک
     * @param branchDescription     نام و شعبه بانک صادرکننده چک
     * @param dishonoringBranchName نام شعبه برگشت‌زننده
     * @param dishonorReason        دلیل برگشت چک
     * @param branchCodeBounced     کد شعبه برگشت‌زننده
     * @param chequeDate            تاریخ وصول چک
     * @param backDate              تاریخ برگشت چک
     * @param chequeID              کد رهگیری / شناسه چک
     * @param chequeNumber          شماره چک
     */
    public record ChequeItem(
            String accountNumber,
            String amount,
            String bouncedAmount,
            String bankCode,
            String branchCode,
            String branchDescription,
            String dishonoringBranchName,
            String dishonorReason,
            String branchCodeBounced,
            String chequeDate,
            String backDate,
            String chequeID,
            String chequeNumber) {
    }

    /**
     * ساختار data در پاسخ استعلام چک برگشتی پرو
     *
     * @param nationalCode کد ملی کاربر
     * @param legalId      شناسه ملی شخص حقوقی
     * @param name         نام و نام خانوادگی کاربر
     * @param count        تعداد چک برگشتی
     * @param chequeList   لیست چک‌های برگشتی کاربر
     */
    public record UnpaidChequeProData(
            String nationalCode,
            String legalId,
            String name,
            Integer count,
            List<ChequeItem> chequeList) {
    }

    /**
     * @param nationalCode   کد ملی
     * @param timeoutSeconds مهلت پاسخ به ثانیه؛ پیش‌فرض این سرویس ۳۰ ثانیه
     * @return مقدار data از نوع {@link UnpaidChequeProData} است
     */
    public static ApiResult<UnpaidChequeProData> post(String nationalCode, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("nationalCode", nationalCode);

        return ApiIrClient.send(URL, body, UnpaidChequeProData.class, timeoutSeconds);
    }

    /** نسخه‌ی کوتاه با مهلت پیش‌فرض این سرویس */
    public static ApiResult<UnpaidChequeProData> post(String nationalCode) {
        return post(nationalCode, defaultTimeout());
    }
}

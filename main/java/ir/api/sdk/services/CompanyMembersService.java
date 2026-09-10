/*
 * API.IR Java SDK
 * استعلام اعضای هیئت مدیره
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
 * فهرست اعضای هیئت مدیره‌ی یک شرکت یا سازمان همراه با سمت‌ها و سهامداران؛
 * برای بررسی ساختار مدیریتی، بازرسین و هیئت مدیره.
 */
public final class CompanyMembersService {

    private static final String URL = "https://s.api.ir/api/sw1/CompanyMembers";

    private CompanyMembersService() {
    }

    /** مهلت پیش‌فرض این سرویس به ثانیه — استعلام سبک، از تنظیم سراسری */
    private static int defaultTimeout() {
        return ApiIrConfig.timeoutSeconds;
    }

    /**
     * عضو هیئت مدیره
     *
     * @param nationalID کد ملی یا شناسه ملی
     * @param firstName  نام شخص حقیقی یا نام شرکت
     * @param lastName   نام خانوادگی (فقط برای شخص حقیقی)
     * @param roleCode   کد عددی سمت
     * @param roleName   نام سمت
     */
    public record BoardMember(
            String nationalID,
            String firstName,
            String lastName,
            int roleCode,
            String roleName) {
    }

    /**
     * سهامدار
     *
     * @param nationalID کد ملی یا شناسه ملی
     * @param firstName  نام شخص حقیقی یا نام شرکت
     * @param lastName   نام خانوادگی (فقط برای شخص حقیقی)
     * @param percentage درصد سهام
     */
    public record Shareholder(
            String nationalID,
            String firstName,
            String lastName,
            double percentage) {
    }

    /**
     * ساختار data در پاسخ استعلام اعضای هیئت مدیره
     *
     * @param boardMembers اعضای شرکت
     * @param shareHolders سهامداران
     */
    public record CompanyMembersData(
            List<BoardMember> boardMembers,
            List<Shareholder> shareHolders) {
    }

    /**
     * @param nationalID     شناسه ملی شرکت
     * @param timeoutSeconds مهلت پاسخ به ثانیه؛ پیش‌فرض این سرویس ۳۰ ثانیه
     * @return مقدار data از نوع {@link CompanyMembersData} است
     */
    public static ApiResult<CompanyMembersData> post(String nationalID, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("nationalID", nationalID);

        return ApiIrClient.send(URL, body, CompanyMembersData.class, timeoutSeconds);
    }

    /** نسخه‌ی کوتاه با مهلت پیش‌فرض این سرویس */
    public static ApiResult<CompanyMembersData> post(String nationalID) {
        return post(nationalID, defaultTimeout());
    }
}

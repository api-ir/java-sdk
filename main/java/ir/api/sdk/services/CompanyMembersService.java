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

/** فهرست اعضای هیئت مدیره و سهامداران شرکت با سمت‌ها */
public final class CompanyMembersService {

    private static final String URL = "https://s.api.ir/api/sw1/CompanyMembers";

    private CompanyMembersService() {
    }

    /**
     * نتیجه‌ی استعلام اعضای هیئت مدیره
     *
     * @param boardMembers اعضاء شرکت
     * @param shareHolders سهامدار
     */
    public record CompanyMembersData(List<BoardMember> boardMembers, List<Shareholder> shareHolders) {
    }

    /**
     * بخشی از نتیجه: BoardMember
     *
     * @param nationalID کد ملی یا شناسه ملی
     * @param firstName  نام شخص حقیقی یا نام شرکت
     * @param lastName   نام خانوادگی فقط برای شخص حقیقی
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
     * بخشی از نتیجه: Shareholder
     *
     * @param nationalID کد ملی یا شناسه ملی
     * @param firstName  نام شخص حقیقی یا نام شرکت
     * @param lastName   نام خانوادگی فقط برای شخص حقیقی
     * @param percentage در صد سهام
     */
    public record Shareholder(
            String nationalID,
            String firstName,
            String lastName,
            double percentage) {
    }

    /**
     * فهرست اعضای هیئت مدیره و سهامداران شرکت با سمت‌ها
     *
     * @param nationalID     شناسه ملی شرکت
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return نتیجه در data()، مثل data().boardMembers()
     */
    public static ApiResult<CompanyMembersData> post(String nationalID, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("nationalID", nationalID);

        return ApiIrClient.send(URL, body, CompanyMembersData.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @param nationalID شناسه ملی شرکت
     * @return نتیجه در data()، مثل data().boardMembers()
     */
    public static ApiResult<CompanyMembersData> post(String nationalID) {
        return post(nationalID, ApiIrConfig.timeoutSeconds);
    }
}

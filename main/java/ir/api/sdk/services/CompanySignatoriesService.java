/*
 * API.IR Java SDK
 * استعلام صاحبین حق امضا شرکت‌ها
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
 * فهرست افرادی که طبق روزنامه رسمی در یک شرکت یا سازمان حق امضا دارند؛
 * تایید قراردادها و امضای اسناد تنها توسط امضادار معتبر است.
 */
public final class CompanySignatoriesService {

    private static final String URL = "https://s.api.ir/api/sw1/CompanySignatories";

    private CompanySignatoriesService() {
    }

    /** مهلت پیش‌فرض این سرویس به ثانیه — استعلام سبک، از تنظیم سراسری */
    private static int defaultTimeout() {
        return ApiIrConfig.timeoutSeconds;
    }

    /**
     * امضای تعهدآور
     *
     * @param name             نام فرد یا شرکت
     * @param title            سمت
     * @param obligatoryStatus وضعیت امضای تعهدآور
     * @param personID         شناسه ملی یا کد ملی
     */
    public record ObligatorySignature(
            String name,
            String title,
            Boolean obligatoryStatus,
            String personID) {
    }

    /**
     * امضای عادی
     *
     * @param name         نام فرد یا شرکت
     * @param title        سمت
     * @param normalStatus وضعیت امضای عادی
     * @param personID     شناسه ملی یا کد ملی
     */
    public record NormalSignature(
            String name,
            String title,
            Boolean normalStatus,
            String personID) {
    }

    /**
     * امضای تعهدآور و عادی
     *
     * @param name     نام فرد یا شرکت
     * @param title    سمت
     * @param personID شناسه ملی یا کد ملی
     */
    public record ObligatoryAndNormalSignature(
            String name,
            String title,
            String personID) {
    }

    /**
     * دارندگان حق امضا
     *
     * @param obligatorySignature          امضاهای تعهدآور
     * @param normalSignature              امضاهای عادی
     * @param obligatoryAndNormalSignature امضاهای تعهدآور و عادی
     */
    public record Signholders(
            List<ObligatorySignature> obligatorySignature,
            List<NormalSignature> normalSignature,
            List<ObligatoryAndNormalSignature> obligatoryAndNormalSignature) {
    }

    /**
     * شخص
     *
     * @param title        نام
     * @param nationalCode کد ملی
     */
    public record Person(
            String title,
            String nationalCode) {
    }

    /**
     * سمت
     *
     * @param title      عنوان کامل سمت
     * @param firstRole  سمت اول
     * @param secondRole سمت دوم
     */
    public record Position(
            String title,
            String firstRole,
            String secondRole) {
    }

    /**
     * عضو هیئت مدیره / سهامدار
     *
     * @param startDate تاریخ آغاز
     * @param endDate   تا تاریخ
     * @param byNewsID  شناسه روزنامه
     * @param person    شخص
     * @param position  سمت
     */
    public record SignatoryMember(
            String startDate,
            String endDate,
            long byNewsID,
            Person person,
            Position position) {
    }

    /**
     * ساختار data در پاسخ استعلام صاحبین حق امضا
     *
     * @param allowedTopics     موضوعات مجاز
     * @param signholders       دارندگان حق امضا
     * @param signatureFullText متن کامل آگهی
     * @param newspaperDate     تاریخ روزنامه
     * @param newsletterDate    تاریخ نامه
     * @param title             نام شرکت
     * @param boardMembers      لیست اعضا و سهامداران
     */
    public record CompanySignatoriesData(
            String allowedTopics,
            Signholders signholders,
            String signatureFullText,
            String newspaperDate,
            String newsletterDate,
            String title,
            List<SignatoryMember> boardMembers) {
    }

    /**
     * @param nationalID     شناسه ملی شرکت
     * @param timeoutSeconds مهلت پاسخ به ثانیه؛ پیش‌فرض این سرویس ۳۰ ثانیه
     * @return مقدار data از نوع {@link CompanySignatoriesData} است
     */
    public static ApiResult<CompanySignatoriesData> post(String nationalID, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("nationalID", nationalID);

        return ApiIrClient.send(URL, body, CompanySignatoriesData.class, timeoutSeconds);
    }

    /** نسخه‌ی کوتاه با مهلت پیش‌فرض این سرویس */
    public static ApiResult<CompanySignatoriesData> post(String nationalID) {
        return post(nationalID, defaultTimeout());
    }
}

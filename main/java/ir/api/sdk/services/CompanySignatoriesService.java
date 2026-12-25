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

/** فهرست صاحبان حق امضای شرکت طبق روزنامه رسمی */
public final class CompanySignatoriesService {

    private static final String URL = "https://s.api.ir/api/sw1/CompanySignatories";

    private CompanySignatoriesService() {
    }

    /**
     * نتیجه‌ی استعلام صاحبین حق امضا شرکت‌ها
     *
     * @param allowedTopics     موضوعات مجاز
     * @param signholders       صاحبان امضای مجاز اجباری و معمولی
     * @param signatureFullText متن کامل اگهی
     * @param newspaperDate     تاریخ روزنامه
     * @param newsletterDate    تاریخ نامه
     * @param title             نام شرکت
     * @param boardMembers      لیست اعضا سهام داران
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
     * بخشی از نتیجه: Signholders
     *
     * @param obligatorySignature          obligatorySignature
     * @param normalSignature              normalSignature
     * @param obligatoryAndNormalSignature obligatoryAndNormalSignature
     */
    public record Signholders(
            List<ObligatorySignature> obligatorySignature,
            List<NormalSignature> normalSignature,
            List<ObligatoryAndNormalSignature> obligatoryAndNormalSignature) {
    }

    /**
     * بخشی از نتیجه: ObligatorySignature
     *
     * @param name             نام فرد یا شرکت
     * @param title            سمت
     * @param obligatoryStatus obligatoryStatus
     * @param personID         شناسه ملی یا کد ملی
     */
    public record ObligatorySignature(
            String name,
            String title,
            Boolean obligatoryStatus,
            String personID) {
    }

    /**
     * بخشی از نتیجه: NormalSignature
     *
     * @param name         نام فرد یا شرکت
     * @param title        سمت
     * @param normalStatus normalStatus
     * @param personID     شناسه ملی یا کد ملی
     */
    public record NormalSignature(
            String name,
            String title,
            Boolean normalStatus,
            String personID) {
    }

    /**
     * بخشی از نتیجه: ObligatoryAndNormalSignature
     *
     * @param name     نام فرد یا شرکت
     * @param title    سمت
     * @param personID شناسه ملی یا کد ملی
     */
    public record ObligatoryAndNormalSignature(String name, String title, String personID) {
    }

    /**
     * بخشی از نتیجه: SignatoryMember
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
     * بخشی از نتیجه: Person
     *
     * @param title        title
     * @param nationalCode کد ملی
     */
    public record Person(String title, String nationalCode) {
    }

    /**
     * بخشی از نتیجه: Position
     *
     * @param title      title
     * @param firstRole  firstRole
     * @param secondRole secondRole
     */
    public record Position(String title, String firstRole, String secondRole) {
    }

    /**
     * فهرست صاحبان حق امضای شرکت طبق روزنامه رسمی
     *
     * @param nationalID     شناسه ملی شرکت
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return نتیجه در data()، مثل data().title()
     */
    public static ApiResult<CompanySignatoriesData> post(String nationalID, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("nationalID", nationalID);

        return ApiIrClient.send(URL, body, CompanySignatoriesData.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @param nationalID شناسه ملی شرکت
     * @return نتیجه در data()، مثل data().title()
     */
    public static ApiResult<CompanySignatoriesData> post(String nationalID) {
        return post(nationalID, ApiIrConfig.timeoutSeconds);
    }
}

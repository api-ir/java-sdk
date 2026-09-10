/*
 * API.IR Java SDK
 * استعلام اگهی های روزنامه رسمی
 *
 * https://api.ir
 */

package ir.api.sdk.services;

import com.fasterxml.jackson.core.type.TypeReference;

import ir.api.sdk.ApiIrClient;
import ir.api.sdk.ApiIrConfig;
import ir.api.sdk.ApiResult;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * استعلام اطلاعات آگهی‌های منتشرشده در روزنامه‌های رسمی و محلی شرکت‌ها؛
 * برای بررسی صحت آگهی‌ها، اطلاع‌رسانی قانونی و پیگیری موضوعات مرتبط با کسب‌وکارها.
 */
public final class CompanyNewspapersService {

    private static final String URL = "https://s.api.ir/api/sw1/CompanyNewspapers";

    private CompanyNewspapersService() {
    }

    /** مهلت پیش‌فرض این سرویس به ثانیه — استعلام سبک، از تنظیم سراسری */
    private static int defaultTimeout() {
        return ApiIrConfig.timeoutSeconds;
    }

    /**
     * یک آگهی روزنامه رسمی (هر عضو لیست data)
     *
     * @param newsID          شناسه
     * @param title           عنوان
     * @param nationalID      شناسه ملی
     * @param description     متن روزنامه
     * @param capital         مقدار افزایش/کاهش سرمایه
     * @param publicationDate تاریخ انتشار
     * @param number          شماره روزنامه
     * @param city            شهر روزنامه
     * @param page            صفحه روزنامه
     * @param letterDate      تاریخ نامه
     * @param letterNumber    شماره نامه
     */
    public record CompanyNewspaper(
            Long newsID,
            String title,
            String nationalID,
            String description,
            Long capital,
            String publicationDate,
            String number,
            String city,
            Integer page,
            String letterDate,
            String letterNumber) {
    }

    /**
     * @param nationalID     شناسه ملی شرکت
     * @param timeoutSeconds مهلت پاسخ به ثانیه؛ پیش‌فرض این سرویس ۳۰ ثانیه
     * @return مقدار data لیستی از {@link CompanyNewspaper} است
     */
    public static ApiResult<List<CompanyNewspaper>> post(String nationalID, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("nationalID", nationalID);

        return ApiIrClient.send(URL, body, new TypeReference<List<CompanyNewspaper>>() { }, timeoutSeconds);
    }

    /** نسخه‌ی کوتاه با مهلت پیش‌فرض این سرویس */
    public static ApiResult<List<CompanyNewspaper>> post(String nationalID) {
        return post(nationalID, defaultTimeout());
    }
}

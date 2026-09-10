/*
 * API.IR Java SDK
 * استعلام مشخصات هویتی 2 (همراه با تصویر کارت ملی)
 *
 * https://api.ir
 */

package ir.api.sdk.services;

import ir.api.sdk.ApiIrClient;
import ir.api.sdk.ApiResult;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * با دریافت کد ملی و تاریخ تولد صحیح، مشخصات هویتی و زنده بودن فرد را همراه با عکس کارت ملی
 * از ثبت احوال استعلام می‌کند. (ارائه‌ی این سرویس به سازمان‌ها و شرکت‌ها با ارائه‌ی مجوزهای لازم مقدور است)
 */
public final class PersonDataService {

    private static final String URL = "https://s.api.ir/api/sw1/PersonData";

    private PersonDataService() {
    }

    /** مهلت پیش‌فرض این سرویس به ثانیه — پاسخ حاوی تصویر Base64 است و حجم بیشتری دارد */
    private static int defaultTimeout() {
        return 60;
    }

    /**
     * ساختار data در پاسخ استعلام مشخصات هویتی 2
     *
     * @param nationalCode کد ملی
     * @param firstName    نام
     * @param lastName     نام خانوادگی
     * @param fatherName   نام پدر
     * @param gender       جنسیت: آقا=1 خانم=2
     * @param alive        زنده بودن
     * @param imageBase64  تصویر به فرمت Base64 در صورت وجود
     */
    public record PersonDataData(
            String nationalCode,
            String firstName,
            String lastName,
            String fatherName,
            Integer gender,
            Boolean alive,
            String imageBase64) {
    }

    /**
     * @param nationalCode   کد ملی
     * @param birthDate      تاریخ تولد به فرمت 1370/1/1
     * @param timeoutSeconds مهلت پاسخ به ثانیه؛ پیش‌فرض این سرویس ۶۰ ثانیه
     * @return مقدار data از نوع {@link PersonDataData} است
     */
    public static ApiResult<PersonDataData> post(String nationalCode, String birthDate, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("nationalCode", nationalCode);
        body.put("birthDate", birthDate);

        return ApiIrClient.send(URL, body, PersonDataData.class, timeoutSeconds);
    }

    /** نسخه‌ی کوتاه با مهلت پیش‌فرض این سرویس */
    public static ApiResult<PersonDataData> post(String nationalCode, String birthDate) {
        return post(nationalCode, birthDate, defaultTimeout());
    }
}

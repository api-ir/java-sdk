/*
 * API.IR Java SDK
 * استعلام مشخصات هویتی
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
 * با دریافت کد ملی و تاریخ تولد صحیح، مشخصات هویتی و زنده بودن فرد را از ثبت احوال
 * استعلام می‌کند. (نیاز به سطح مجوز trust level)
 */
public final class PersonInfoService {

    private static final String URL = "https://s.api.ir/api/sw1/PersonInfo";

    private PersonInfoService() {
    }

    /** مهلت پیش‌فرض این سرویس به ثانیه — استعلام سبک، از تنظیم سراسری */
    private static int defaultTimeout() {
        return ApiIrConfig.timeoutSeconds;
    }

    /**
     * ساختار data در پاسخ استعلام مشخصات هویتی
     *
     * @param nationalCode کد ملی استعلام‌شده
     * @param firstName    نام
     * @param lastName     نام خانوادگی
     * @param fatherName   نام پدر
     * @param gender       جنسیت (زن/مرد)
     * @param alive        وضعیت حیات (زنده/مرده)
     */
    public record PersonInfoData(
            String nationalCode,
            String firstName,
            String lastName,
            String fatherName,
            Integer gender,
            Boolean alive) {
    }

    /**
     * @param nationalCode   کد ملی
     * @param birthDate      تاریخ تولد به فرمت 1370/1/1
     * @param timeoutSeconds مهلت پاسخ به ثانیه؛ پیش‌فرض این سرویس ۳۰ ثانیه
     * @return مقدار data از نوع {@link PersonInfoData} است
     */
    public static ApiResult<PersonInfoData> post(String nationalCode, String birthDate, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("nationalCode", nationalCode);
        body.put("birthDate", birthDate);

        return ApiIrClient.send(URL, body, PersonInfoData.class, timeoutSeconds);
    }

    /** نسخه‌ی کوتاه با مهلت پیش‌فرض این سرویس */
    public static ApiResult<PersonInfoData> post(String nationalCode, String birthDate) {
        return post(nationalCode, birthDate, defaultTimeout());
    }
}

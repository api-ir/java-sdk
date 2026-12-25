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

/** استعلام مشخصات هویتی و زنده بودن فرد با کد ملی و تاریخ تولد */
public final class PersonInfoService {

    private static final String URL = "https://s.api.ir/api/sw1/PersonInfo";

    private PersonInfoService() {
    }

    /**
     * نتیجه‌ی استعلام مشخصات هویتی
     *
     * @param nationalCode کد ملی استعلام شده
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
     * استعلام مشخصات هویتی و زنده بودن فرد با کد ملی و تاریخ تولد
     *
     * @param nationalCode   کد ملی
     * @param birthDate      تاریخ تولد شمسی با قالب 1370/1/1
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return نتیجه در data()، مثل data().firstName()
     */
    public static ApiResult<PersonInfoData> post(String nationalCode, String birthDate, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("nationalCode", nationalCode);
        body.put("birthDate", birthDate);

        return ApiIrClient.send(URL, body, PersonInfoData.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @param nationalCode کد ملی
     * @param birthDate    تاریخ تولد شمسی با قالب 1370/1/1
     * @return نتیجه در data()، مثل data().firstName()
     */
    public static ApiResult<PersonInfoData> post(String nationalCode, String birthDate) {
        return post(nationalCode, birthDate, ApiIrConfig.timeoutSeconds);
    }
}

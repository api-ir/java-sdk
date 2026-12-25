/*
 * API.IR Java SDK
 * استعلام مشخصات هویتی 2
 *
 * https://api.ir
 */
package ir.api.sdk.services;

import ir.api.sdk.ApiIrClient;
import ir.api.sdk.ApiIrConfig;
import ir.api.sdk.ApiResult;

import java.util.LinkedHashMap;
import java.util.Map;

/** استعلام مشخصات هویتی و زنده بودن به‌همراه عکس کارت ملی */
public final class PersonDataService {

    private static final String URL = "https://s.api.ir/api/sw1/PersonData";

    private PersonDataService() {
    }

    /**
     * نتیجه‌ی استعلام مشخصات هویتی 2
     *
     * @param nationalCode کد ملی
     * @param firstName    نام
     * @param lastName     نام خانوادگی
     * @param fatherName   نام پدر
     * @param gender       جنسیت آقا=1 خانم=2
     * @param alive        زنده بودن
     * @param imageBase64  تصویر به فرمت base64 در صورت وجود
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
     * استعلام مشخصات هویتی و زنده بودن به‌همراه عکس کارت ملی
     *
     * @param nationalCode   کد ملی
     * @param birthDate      تاریخ تولد شمسی با قالب 1370/1/1
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return نتیجه در data()، مثل data().firstName()
     */
    public static ApiResult<PersonDataData> post(String nationalCode, String birthDate, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("nationalCode", nationalCode);
        body.put("birthDate", birthDate);

        return ApiIrClient.send(URL, body, PersonDataData.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @param nationalCode کد ملی
     * @param birthDate    تاریخ تولد شمسی با قالب 1370/1/1
     * @return نتیجه در data()، مثل data().firstName()
     */
    public static ApiResult<PersonDataData> post(String nationalCode, String birthDate) {
        return post(nationalCode, birthDate, ApiIrConfig.timeoutSeconds);
    }
}

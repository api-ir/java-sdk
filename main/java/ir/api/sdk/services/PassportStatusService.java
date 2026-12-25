/*
 * API.IR Java SDK
 * استعلام وضعیت پاسپورت
 *
 * https://api.ir
 */
package ir.api.sdk.services;

import ir.api.sdk.ApiIrClient;
import ir.api.sdk.ApiIrConfig;
import ir.api.sdk.ApiResult;

import java.util.LinkedHashMap;
import java.util.Map;

/** استعلام اعتبار و وضعیت گذرنامه‌ی فرد */
public final class PassportStatusService {

    private static final String URL = "https://s.api.ir/api/sw1/PassportStatus";

    private PassportStatusService() {
    }

    /**
     * نتیجه‌ی استعلام وضعیت پاسپورت
     *
     * @param hasRequest         آیا درخواست گذرنامه ثبت شده است؟
     * @param requestStatus      وضعیت درخواست گذرنامه
     * @param requestDate        تاریخ ثبت درخواست
     * @param postalTrackingCode کد رهگیری پستی
     * @param hasPassport        آیا گذرنامه صادر شده است؟
     * @param passportNumber     شماره گذرنامه
     * @param issueDate          تاریخ صدور گذرنامه
     * @param expirationDate     تاریخ انقضای گذرنامه
     * @param passportStatus     وضعیت فعلی گذرنامه
     * @param personFound        آیا فرد در سیستم یافت شد؟
     */
    public record PassportStatusData(
            boolean hasRequest,
            String requestStatus,
            String requestDate,
            String postalTrackingCode,
            boolean hasPassport,
            String passportNumber,
            String issueDate,
            String expirationDate,
            String passportStatus,
            boolean personFound) {
    }

    /**
     * استعلام اعتبار و وضعیت گذرنامه‌ی فرد
     *
     * @param nationalCode   کد ملی
     * @param mobile         شماره موبایل با قالب 09120001111
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return نتیجه در data()، مثل data().passportStatus()
     */
    public static ApiResult<PassportStatusData> post(String nationalCode, String mobile, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("nationalCode", nationalCode);
        body.put("mobile", mobile);

        return ApiIrClient.send(URL, body, PassportStatusData.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @param nationalCode کد ملی
     * @param mobile       شماره موبایل با قالب 09120001111
     * @return نتیجه در data()، مثل data().passportStatus()
     */
    public static ApiResult<PassportStatusData> post(String nationalCode, String mobile) {
        return post(nationalCode, mobile, ApiIrConfig.timeoutSeconds);
    }
}

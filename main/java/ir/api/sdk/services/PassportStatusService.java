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

/** استعلام اعتبار و وضعیت گذرنامه‌ی یک فرد؛ مناسب فعالان حوزه‌ی گردشگری. */
public final class PassportStatusService {

    private static final String URL = "https://s.api.ir/api/sw1/PassportStatus";

    private PassportStatusService() {
    }

    /** مهلت پیش‌فرض این سرویس به ثانیه — استعلام سبک، از تنظیم سراسری */
    private static int defaultTimeout() {
        return ApiIrConfig.timeoutSeconds;
    }

    /**
     * ساختار data در پاسخ استعلام وضعیت پاسپورت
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
     * @param nationalCode   کد ملی
     * @param mobile         موبایل با فرمت 09120001111
     * @param timeoutSeconds مهلت پاسخ به ثانیه؛ پیش‌فرض این سرویس ۳۰ ثانیه
     * @return مقدار data از نوع {@link PassportStatusData} است
     */
    public static ApiResult<PassportStatusData> post(String nationalCode, String mobile, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("nationalCode", nationalCode);
        body.put("mobile", mobile);

        return ApiIrClient.send(URL, body, PassportStatusData.class, timeoutSeconds);
    }

    /** نسخه‌ی کوتاه با مهلت پیش‌فرض این سرویس */
    public static ApiResult<PassportStatusData> post(String nationalCode, String mobile) {
        return post(nationalCode, mobile, defaultTimeout());
    }
}

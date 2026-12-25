/*
 * API.IR Java SDK
 * استعلام معافیت تحصیلی
 *
 * https://api.ir
 */
package ir.api.sdk.services;

import ir.api.sdk.ApiIrClient;
import ir.api.sdk.ApiIrConfig;
import ir.api.sdk.ApiResult;

import java.util.LinkedHashMap;
import java.util.Map;

/** استعلام وضعیت معافیت تحصیلی و تاریخ شروع و پایان آن */
public final class EducationalExemptionService {

    private static final String URL = "https://s.api.ir/api/sw1/EducationalExemption";

    private EducationalExemptionService() {
    }

    /**
     * نتیجه‌ی استعلام معافیت تحصیلی
     *
     * @param requestStatusCode        شناسه وضعیت درخواست
     * @param requestStatusDescription شرح وضعیت درخواست
     * @param educationStartDate       تاریخ شروع تحصیل
     * @param exemptionEndDate         تاریخ پایان معافیت
     * @param graduationEndDate        تاریخ فارغ‌التحصیلی
     */
    public record EducationalExemptionData(
            String requestStatusCode,
            String requestStatusDescription,
            String educationStartDate,
            String exemptionEndDate,
            String graduationEndDate) {
    }

    /**
     * استعلام وضعیت معافیت تحصیلی و تاریخ شروع و پایان آن
     *
     * @param nationalCode   کد ملی
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return نتیجه در data()، مثل data().requestStatusDescription()
     */
    public static ApiResult<EducationalExemptionData> post(String nationalCode, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("nationalCode", nationalCode);

        return ApiIrClient.send(URL, body, EducationalExemptionData.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @param nationalCode کد ملی
     * @return نتیجه در data()، مثل data().requestStatusDescription()
     */
    public static ApiResult<EducationalExemptionData> post(String nationalCode) {
        return post(nationalCode, ApiIrConfig.timeoutSeconds);
    }
}

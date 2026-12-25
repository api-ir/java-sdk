/*
 * API.IR Java SDK
 * استعلام پلاک های فعال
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

/** فهرست پلاک‌های فعال فرد با وضعیت فک و تاریخ */
public final class ActivePlatesService {

    private static final String URL = "https://s.api.ir/api/sw1/ActivePlates";

    private ActivePlatesService() {
    }

    /**
     * نتیجه‌ی استعلام پلاک های فعال
     *
     * @param nationalCode       کد ملی دارنده پلاک
     * @param plateNumber        شماره پلاک خودرو
     * @param revoked            وضعیت فک پلاک
     * @param revokedDate        تاریخ و زمان فک پلاک
     * @param revokedDescription توضیحات فک پلاک
     * @param serialNumber       شماره سریال پلاک
     */
    public record ActivePlate(
            String nationalCode,
            String plateNumber,
            Boolean revoked,
            String revokedDate,
            String revokedDescription,
            String serialNumber) {
    }

    /**
     * فهرست پلاک‌های فعال فرد با وضعیت فک و تاریخ
     *
     * @param nationalCode   کد ملی
     * @param mobile         شماره موبایل با قالب 09120001111
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return فهرست نتیجه در data()
     */
    public static ApiResult<List<ActivePlate>> post(String nationalCode, String mobile, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("nationalCode", nationalCode);
        body.put("mobile", mobile);

        return ApiIrClient.send(URL, body, new TypeReference<List<ActivePlate>>() { }, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @param nationalCode کد ملی
     * @param mobile       شماره موبایل با قالب 09120001111
     * @return فهرست نتیجه در data()
     */
    public static ApiResult<List<ActivePlate>> post(String nationalCode, String mobile) {
        return post(nationalCode, mobile, ApiIrConfig.timeoutSeconds);
    }
}

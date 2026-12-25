/*
 * API.IR Java SDK
 * استعلام پلاک های فعال پرو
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

/** فهرست پلاک‌های فعال فرد فقط با کد ملی، همراه با محل شماره‌گذاری */
public final class ActivePlatesProService {

    private static final String URL = "https://s.api.ir/api/sw1/ActivePlatesPro";

    private ActivePlatesProService() {
    }

    /**
     * نتیجه‌ی استعلام پلاک های فعال پرو
     *
     * @param plateID                   شناسه پلاک
     * @param plateStatus               plateStatus
     * @param detachDate                تاریخ فک پلاک
     * @param plateCode                 کد عددی شماره پلاک
     * @param plateNumber               شماره پلاک با فرمت نصب‌شده روی خودرو
     * @param numberingPlaceCode        کد محل شماره‌گذاری
     * @param numberingPlaceDescription شرح محل شماره‌گذاری
     */
    public record ActivePlatePro(
            String plateID,
            ActivePlatesPlateStatus plateStatus,
            String detachDate,
            String plateCode,
            String plateNumber,
            String numberingPlaceCode,
            String numberingPlaceDescription) {
    }

    /**
     * بخشی از نتیجه: ActivePlatesPlateStatus
     *
     * @param id          شناسه وضعیت پلاک
     * @param description شرح وضعیت پلاک
     */
    public record ActivePlatesPlateStatus(Long id, String description) {
    }

    /**
     * فهرست پلاک‌های فعال فرد فقط با کد ملی، همراه با محل شماره‌گذاری
     *
     * @param nationalCode   کد ملی
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return فهرست نتیجه در data()
     */
    public static ApiResult<List<ActivePlatePro>> post(String nationalCode, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("nationalCode", nationalCode);

        return ApiIrClient.send(URL, body, new TypeReference<List<ActivePlatePro>>() { }, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @param nationalCode کد ملی
     * @return فهرست نتیجه در data()
     */
    public static ApiResult<List<ActivePlatePro>> post(String nationalCode) {
        return post(nationalCode, ApiIrConfig.timeoutSeconds);
    }
}

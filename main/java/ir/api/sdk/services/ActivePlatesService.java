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

/**
 * فهرست کامل پلاک‌های فعال متعلق به یک فرد همراه با وضعیت فعال یا فک‌شده بودن،
 * تاریخ فک و توضیحات هر پلاک؛ برای مدیریت خودروها و بررسی سوابق مالکیت.
 */
public final class ActivePlatesService {

    private static final String URL = "https://s.api.ir/api/sw1/ActivePlates";

    private ActivePlatesService() {
    }

    /** مهلت پیش‌فرض این سرویس به ثانیه — استعلام سبک، از تنظیم سراسری */
    private static int defaultTimeout() {
        return ApiIrConfig.timeoutSeconds;
    }

    /**
     * یک پلاک (هر عضو لیست data)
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
     * @param nationalCode   کد ملی صاحب خودرو
     * @param mobile         شماره موبایل صاحب خودرو
     * @param timeoutSeconds مهلت پاسخ به ثانیه؛ پیش‌فرض این سرویس ۳۰ ثانیه
     * @return مقدار data لیستی از {@link ActivePlate} است
     */
    public static ApiResult<List<ActivePlate>> post(String nationalCode, String mobile, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("nationalCode", nationalCode);
        body.put("mobile", mobile);

        return ApiIrClient.send(URL, body, new TypeReference<List<ActivePlate>>() { }, timeoutSeconds);
    }

    /** نسخه‌ی کوتاه با مهلت پیش‌فرض این سرویس */
    public static ApiResult<List<ActivePlate>> post(String nationalCode, String mobile) {
        return post(nationalCode, mobile, defaultTimeout());
    }
}

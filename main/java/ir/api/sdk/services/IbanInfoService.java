/*
 * API.IR Java SDK
 * استعلام نام دارنده شبا
 *
 * https://api.ir
 */

package ir.api.sdk.services;

import ir.api.sdk.ApiIrClient;
import ir.api.sdk.ApiIrConfig;
import ir.api.sdk.ApiResult;

import java.util.LinkedHashMap;
import java.util.Map;

/** استعلام نام شخص، نام بانک و وضعیت فعال بودن شبای بانکی. */
public final class IbanInfoService {

    private static final String URL = "https://s.api.ir/api/sw1/IbanInfo";

    private IbanInfoService() {
    }

    /** مهلت پیش‌فرض این سرویس به ثانیه — استعلام سبک، از تنظیم سراسری */
    private static int defaultTimeout() {
        return ApiIrConfig.timeoutSeconds;
    }

    /**
     * ساختار data در پاسخ استعلام نام دارنده شبا
     *
     * @param name     نام
     * @param bankName نام بانک
     * @param active   فعال است؟
     */
    public record IbanInfoData(
            String name,
            String bankName,
            boolean active) {
    }

    /**
     * @param iban           شماره شبا ۲۶ رقمی به فرمت IR000000000000000000000000
     * @param timeoutSeconds مهلت پاسخ به ثانیه؛ پیش‌فرض این سرویس ۳۰ ثانیه
     * @return مقدار data از نوع {@link IbanInfoData} است
     */
    public static ApiResult<IbanInfoData> post(String iban, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("iban", iban);

        return ApiIrClient.send(URL, body, IbanInfoData.class, timeoutSeconds);
    }

    /** نسخه‌ی کوتاه با مهلت پیش‌فرض این سرویس */
    public static ApiResult<IbanInfoData> post(String iban) {
        return post(iban, defaultTimeout());
    }
}

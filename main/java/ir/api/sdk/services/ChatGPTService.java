/*
 * API.IR Java SDK
 * وب سرویس Chat GPT
 *
 * https://api.ir
 */

package ir.api.sdk.services;

import ir.api.sdk.ApiIrClient;
import ir.api.sdk.ApiResult;

import java.util.LinkedHashMap;
import java.util.Map;

/** دسترسی به GPT نسخه ۴ که برای کاربران ایرانی با محدودیت روبه‌رو است. */
public final class ChatGPTService {

    private static final String URL = "https://s.api.ir/api/sw1/ChatGPT";

    /** پیش‌فرض OpenAPI برای temperature */
    private static final double DEFAULT_TEMPERATURE = 1;

    private ChatGPTService() {
    }

    /** مهلت پیش‌فرض این سرویس به ثانیه — تولید متن با هوش مصنوعی، پردازش زمان‌بر */
    private static int defaultTimeout() {
        return 120;
    }

    /**
     * @param command        دستور (مثلاً GenerateSummary)
     * @param data           متن ورودی برای پردازش
     * @param temperature    میزان خلاقیت پاسخ
     * @param timeoutSeconds مهلت پاسخ به ثانیه؛ پیش‌فرض این سرویس ۱۲۰ ثانیه
     * @return مقدار data از نوع String است (پاسخ مدل)
     */
    public static ApiResult<String> post(String command, String data, double temperature, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("command", command);
        body.put("data", data);
        body.put("temperature", temperature);

        return ApiIrClient.send(URL, body, String.class, timeoutSeconds);
    }

    /** نسخه‌ی کوتاه با مهلت پیش‌فرض این سرویس */
    public static ApiResult<String> post(String command, String data, double temperature) {
        return post(command, data, temperature, defaultTimeout());
    }

    /** نسخه‌ی کوتاه با temperature پیش‌فرض (۱) */
    public static ApiResult<String> post(String command, String data) {
        return post(command, data, DEFAULT_TEMPERATURE);
    }
}

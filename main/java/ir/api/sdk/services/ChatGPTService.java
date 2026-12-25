/*
 * API.IR Java SDK
 * وب سرویس Chat GPT
 *
 * https://api.ir
 */
package ir.api.sdk.services;

import ir.api.sdk.ApiIrClient;
import ir.api.sdk.ApiIrConfig;
import ir.api.sdk.ApiResult;

import java.util.LinkedHashMap;
import java.util.Map;

/** دسترسی به GPT نسخه ۴ برای پردازش متن */
public final class ChatGPTService {

    private static final String URL = "https://s.api.ir/api/sw1/ChatGPT";

    private ChatGPTService() {
    }

    /**
     * دسترسی به GPT نسخه ۴ برای پردازش متن
     *
     * @param command        نام دستور
     * @param data           متن ورودی
     * @param temperature    مقدار temperature مدل، عدد اعشاری
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return نتیجه در data()
     */
    public static ApiResult<String> post(String command, String data, Double temperature, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("command", command);
        body.put("data", data);
        body.put("temperature", temperature);

        return ApiIrClient.send(URL, body, String.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @param command     نام دستور
     * @param data        متن ورودی
     * @param temperature مقدار temperature مدل، عدد اعشاری
     * @return نتیجه در data()
     */
    public static ApiResult<String> post(String command, String data, Double temperature) {
        return post(command, data, temperature, ApiIrConfig.timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه بدون ورودی‌های اختیاری
     *
     * @param command نام دستور
     * @param data    متن ورودی
     * @return نتیجه در data()
     */
    public static ApiResult<String> post(String command, String data) {
        return post(command, data, null);
    }
}

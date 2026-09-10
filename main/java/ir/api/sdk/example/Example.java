/*
 * API.IR Java SDK — نمونه استفاده
 *
 * https://api.ir
 */

package ir.api.sdk.example;

import ir.api.sdk.ApiResult;
import ir.api.sdk.services.ShahkarService;

public class Example {

    public static void main(String[] args) {
        ApiResult<Boolean> result = ShahkarService.post("0010007700", "09121001000");

        if (!result.success()) {
            System.out.println("❌ " + result.message() + " (code: " + result.code() + ")");
            return;
        }

        System.out.println(Boolean.TRUE.equals(result.data())
                ? "✅ تطابق شماره موبایل با کد ملی تایید شد."
                : "❌ شماره موبایل با کد ملی تطابق ندارد.");
    }
}

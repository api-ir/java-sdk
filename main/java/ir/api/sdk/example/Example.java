/*
 * API.IR Java SDK
 * نمونه‌ی استفاده — تست اتصال و کلید با سرویس رایگان Echo
 *
 * https://api.ir
 */

package ir.api.sdk.example;

import ir.api.sdk.ApiResult;
import ir.api.sdk.services.EchoService;
import ir.api.sdk.services.EchoService.EchoData;

/** نمونه‌ی تست اتصال و درستی کلید؛ این سرویس هزینه ندارد */
public class Example {

    public static void main(String[] args) {
        ApiResult<EchoData> result = EchoService.post("علی");

        if (!result.success()) {
            System.out.println("اتصال برقرار نشد: " + result.message() + " (code: " + result.code() + ")");
            return;
        }

        // سرویس Echo با کلید نامعتبر هم موفق است؛ درستی کلید در tokenStatus می‌آید
        if (!result.data().tokenStatus()) {
            System.out.println("اتصال برقرار است؛ کلید خود را در ApiIrConfig یا APIIR_TOKEN تنظیم کنید.");
            return;
        }

        System.out.println("اتصال و کلید درست است: " + result.data().greeting());
    }
}

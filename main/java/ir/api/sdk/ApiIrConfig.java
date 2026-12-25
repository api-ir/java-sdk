/*
 * API.IR Java SDK
 * تنظیمات — تنها فایلی که برای شروع کار باید ویرایش کنید
 *
 * https://api.ir
 */

package ir.api.sdk;

/**
 * تنظیمات سراسری SDK: کلید، مقدار Timeout و اعتبارسنجی SSL
 *
 * <p>این SDK فقط سمت سرور اجرا می‌شود. کلید را در برنامه‌ای که به دست کاربر نهایی می‌رسد
 * (اپ Android، برنامه‌ی JavaFX یا Swing، یا هر JAR توزیع‌شده) قرار ندهید؛
 * کلید از فایل JAR یا APK قابل استخراج است.
 */
public final class ApiIrConfig {

    private ApiIrConfig() {
    }

    /** کلید خود را از پنل کاربری https://p.api.ir بسازید */
    public static String token = System.getenv().getOrDefault("APIIR_TOKEN", "YOUR_API_TOKEN");

    /**
     * مقدار Timeout همه‌ی سرویس‌ها به ثانیه؛
     * در هر فراخوانی با آرگومان timeoutSeconds قابل تغییر است.
     */
    public static int timeoutSeconds = 90;

    /**
     * اعتبارسنجی SSL — فقط اگر سرور شما خطای گواهی می‌دهد این را false کنید.
     * غیرفعال کردن آن امنیت ارتباط را از بین می‌برد.
     * این تنظیم سراسری است و برای همه‌ی سرویس‌ها به‌صورت یکسان اعمال می‌شود.
     */
    public static boolean sslVerify = true;

    // آدرس سرویس ثابت است و در فایل‌های پوشه services تعریف شده است
}

# API.IR Java SDK

SDK رسمی جاوا برای وب‌سرویس‌های **api.ir** — جاوا ۱۷+، `java.net.http.HttpClient` بومی، متدهای `static`، بدون فریمورک و با تنها یک وابستگی (Jackson).

---

## ۱. معرفی api.ir

**api.ir** یک **پلتفرم جامع ارائه وب‌سرویس** است که وب سرویس های متعددی با **استاندارد واحد** و **پایداری بالا** از طریق **یک کلید یکپارچه** در اختیار شما می‌گذارد.

### ویژگی‌های کلیدی

- **پرداخت به‌ازای مصرف (PayAsYouGo)** که به‌ازای هر فراخوانی کسر می‌شود، و **نداشتن هزینه‌ی اولیه**
- **فعال‌سازی آنی و لحظه‌ای** پس از ساخت کلید در `https://p.api.ir`
- **سرویس‌های مدیریت‌شده با مدیریت لاگ** همه‌ی فراخوانی‌ها در پنل کاربری
- سرویس **Sandbox Echo** روی `https://s.api.ir/api/sandbox/echo` برای تست و پیاده‌سازی آسان
- **نمونه‌کدهای آماده برای تمامی زبان‌های برنامه‌نویسی و اکثر کتابخانه‌ها** از طریق `https://s.api.ir/code`
- ارائه‌ی **پروتکل OpenAPI به‌روز** به آدرس `https://s.api.ir/json` (همان ورودی ساخت این SDK)
- **مستندات تخصصی و حرفه‌ای** و **مستندات Postman** به آدرس `https://documenter.getpostman.com/view/40733477/2sAYJ7gJsi`
- ساخت **۵ کلید برای هر حساب کاربری به‌صورت رایگان** و اتصال **۵ نرم‌افزار یا پلتفرم**
- امکان **مدیریت IP و محدودیت برای هر کلید**
- استاندارد **Bearer Token** و ویژگی‌های بسیار دیگر که پیاده‌سازی و توسعه‌ی برنامه‌هایتان را جلو می‌اندازد
- **استاندارد پایداری بالای ۹۹.۹٪** با شفافیت — اطمینان از استفاده از یک **پلتفرم رده‌اول ایران**؛ در هر لحظه می‌توانید اپتایم سرویس‌ها را در `https://status.api.ir/status/api-ir` مشاهده نمایید

---

## ۲. ثبت‌نام و دریافت کلید

1. **ثبت‌نام**: ساخت حساب کاربری در `https://p.api.ir` — رایگان و **بدون هزینه‌ی اولیه**.
2. **ساخت کلید**: ورود به پنل `https://p.api.ir` و ساخت کلید API؛ هر حساب **۵ کلید رایگان** و اتصال **۵ نرم‌افزار یا پلتفرم** دارد؛ کلید **آنی و لحظه‌ای** فعال می‌شود؛ **مدیریت IP و محدودیت برای هر کلید** از همان پنل انجام می‌شود.
3. **قرار دادن کلید در SDK**: کپی کلید و قرار دادن آن در متغیر محیطی `APIIR_TOKEN` (یا `ApiIrConfig.token`)، سپس رفتن به بخش ۳ «شروع سریع». اعتبار حساب و **لاگ همه‌ی فراخوانی‌ها** نیز در همان پنل دیده می‌شود (**پرداخت به‌ازای مصرف**).

> نکته: برای هر نرم‌افزار یک کلید مجزا بسازید و پس از تحویل پروژه کلید را حذف کنید.

---

## ۳. شروع سریع

پیش‌نیاز: **JDK 17+**.

1. ثبت‌نام و ساخت کلید در `https://p.api.ir` (بخش ۲).
2. افزودن وابستگی Jackson به پروژه‌ی خود، یا کپی همین پروژه (`pom.xml` آماده است):

```xml
<dependency>
    <groupId>com.fasterxml.jackson.core</groupId>
    <artifactId>jackson-databind</artifactId>
    <version>2.17.2</version>
</dependency>
```

3. تنظیم توکن به‌صورت متغیر محیطی `APIIR_TOKEN` یا در کد: `ApiIrConfig.token = "...";`
4. اجرای نمونه کد زیر.

سه تنظیم `token`، `timeoutSeconds` و `sslVerify` کنار هم در [ApiIrConfig.java](src/main/java/ir/api/sdk/ApiIrConfig.java) قرار دارند؛ `timeout` علاوه بر آن در هر فراخوانی قابل تغییر است.

### نمونه کد شروع سریع

```java
import ir.api.sdk.ApiResult;
import ir.api.sdk.services.ShahkarService;

public class Main {
    public static void main(String[] args) {
        ApiResult<Boolean> result = ShahkarService.post("0010007700", "09120000000");
        if (!result.success()) {
            System.out.println("خطا: " + result.message() + " (code: " + result.code() + ")");
            return;
        }
        System.out.println(Boolean.TRUE.equals(result.data()) ? "تطابق دارد" : "تطابق ندارد");
    }
}
```

### احراز هویت

احراز هویت با استاندارد **Bearer Token** انجام می‌شود. کلید از پنل کاربری `https://p.api.ir` ساخته می‌شود (۵ کلید رایگان برای هر حساب). شما فقط `ApiIrConfig.token` را (یا متغیر محیطی `APIIR_TOKEN`) تنظیم می‌کنید و SDK آن را به‌صورت خودکار در هدر `Authorization: Bearer {token}` همه‌ی درخواست‌ها قرار می‌دهد؛ هیچ متد سرویسی پارامتر توکن ندارد.

```java
ApiIrConfig.token = System.getenv("APIIR_TOKEN"); // یا مقدار مستقیم — فقط سمت سرور
```

کلید نامعتبر یا تنظیم‌نشده با `success() == false` و `code() == 401` برمی‌گردد (بخش ۹). محدودیت IP برای هر کلید از همان پنل قابل تنظیم است و توکن فقط سمت سرور نگه‌داری می‌شود.

### مهلت پاسخ (timeout)

`ApiIrConfig.timeoutSeconds` (به ثانیه، پیش‌فرض ۳۰) مهلت سراسری سرویس‌های سبک است. هر سرویس متد `defaultTimeout()` مخصوص خودش را دارد (سرویس‌های حجیم مثل احراز ویدئویی یا ارسال گروهی مقدار بزرگ‌تری دارند)، overload کوتاه از آن استفاده می‌کند و متد کامل با آرگومان آخر `timeoutSeconds` مهلت را در همان فراخوانی تغییر می‌دهد:

```java
ApiResult<Boolean> r = ShahkarService.post("0010007700", "09120000000", false, 10); // ۱۰ ثانیه فقط برای این فراخوانی
```

وقتی مهلت تمام شود، خروجی همان `ApiResult<T>` با `success() == false` و متن خطا در `message()` است و هیچ استثنایی پرتاب نمی‌شود.

### اعتبارسنجی SSL

`ApiIrConfig.sslVerify` پیش‌فرض `true` است و گواهی سرور `s.api.ir` را بررسی می‌کند. این تنظیم سراسری است، برای همه‌ی متدها یکسان اعمال می‌شود و به‌ازای هر فراخوانی قابل تغییر نیست. فقط اگر محیط داخلی شما خطای گواهی می‌دهد و **فقط به‌صورت موقت** آن را `false` کنید؛ راه‌حل درست به‌روزرسانی JDK یا افزودن گواهی به `cacerts` است.

> **هشدار:** خاموش کردن `sslVerify` امنیت ارتباط را از بین می‌برد.

---

## ۴. قرارداد خروجی

همه‌ی سرویس‌ها یک `ApiResult<T>` ([ApiResult.java](src/main/java/ir/api/sdk/ApiResult.java)) با چهار عضو برمی‌گردانند:

| عضو | نوع | معنا |
|---|---|---|
| `success()` | `boolean` | فقط وقتی `true` است که سرویس هم `true` برگردانده باشد |
| `code()` | `int` | فیلد `code` سرویس |
| `message()` | `String` | پیام قابل نمایش؛ در حالت خطا هرگز `null` نیست |
| `data()` | `T` | فیلد `data` سرویس؛ نوع آن در هر سرویس مشخص است |

> همیشه اول `success()` را بررسی کنید، سپس در صورت `null` نبودن `data()`، مقدار آن را بخوانید.

الگوی استاندارد مدیریت خطا:

```java
ApiResult<IbanInfoService.IbanInfoData> result = IbanInfoService.post("IR820540102680020817909002");

if (!result.success()) {
    // نمایش پیام و توقف — هیچ تلاش مجدد خودکاری انجام ندهید
    System.out.println(result.message() + " (code: " + result.code() + ")");
    return;
}

if (result.data() != null) {
    System.out.println(result.data().name() + " - " + result.data().bankName());
}
```

هیچ متدی استثنا پرتاب نمی‌کند، پس `try/catch` لازم نیست. در هر شرایطی (خطای شبکه، پاسخ غیر ۲۰۰، پاسخ غیرقابل تبدیل) همین شیء برمی‌گردد؛ اگر استثنایی رخ داده باشد، متن آن در `message()` است.

---

## ۵. فهرست کامل وب‌سرویس‌ها

| سرویس | نام فارسی | شرح مختصر | پیاده‌سازی |
|---|---|---|---|
| `Echo` | Echo | تست، دیباگ و پیاده‌سازی رایگان با ساختار یکسان با سایر سرویس‌ها | [EchoService.java](src/main/java/ir/api/sdk/services/EchoService.java) |
| `Shahkar` | احراز هویت شاهکار | تطبیق کد ملی با شماره موبایل به‌صورت رمزشده، با پشتیبانی اشخاص حقوقی | [ShahkarService.java](src/main/java/ir/api/sdk/services/ShahkarService.java) |
| `ShahkarLite` | احراز هویت شاهکار Lite | نسخه‌ی سبک شاهکار برای کسب‌وکارهای کوچک | [ShahkarLiteService.java](src/main/java/ir/api/sdk/services/ShahkarLiteService.java) |
| `ShahkarPro` | احراز هویت شاهکار Pro | شاهکار با پایداری بالاتر، مناسب سازمان‌ها و کسب‌وکارهای بزرگ | [ShahkarProService.java](src/main/java/ir/api/sdk/services/ShahkarProService.java) |
| `PersonInfo` | استعلام مشخصات هویتی | مشخصات هویتی و زنده بودن فرد از ثبت احوال | [PersonInfoService.java](src/main/java/ir/api/sdk/services/PersonInfoService.java) |
| `PersonData` | استعلام مشخصات هویتی 2 | مشخصات هویتی و زنده بودن فرد همراه با عکس کارت ملی | [PersonDataService.java](src/main/java/ir/api/sdk/services/PersonDataService.java) |
| `CardMatch` | تطبیق کد ملی با کارت بانکی | اطمینان از تعلق کارت بانکی به کد ملی مشتری | [CardMatchService.java](src/main/java/ir/api/sdk/services/CardMatchService.java) |
| `CardMobileMatch` | تطبیق کارت بانکی با موبایل | اطمینان از تعلق کارت بانکی به شماره موبایل مشتری | [CardMobileMatchService.java](src/main/java/ir/api/sdk/services/CardMobileMatchService.java) |
| `IbanMatch` | تطبیق کد ملی با شبا | اطمینان از تعلق شبا به کد ملی مشتری | [IbanMatchService.java](src/main/java/ir/api/sdk/services/IbanMatchService.java) |
| `IbanMatchPro` | تطبیق کد ملی با شبا پرو (سیاح) | تطبیق شبا و کد ملی بدون تاریخ تولد | [IbanMatchProService.java](src/main/java/ir/api/sdk/services/IbanMatchProService.java) |
| `Call` | وب سرویس تماس تلفنی | اعلام پیام‌های طولانی از طریق تماس تلفنی بدون بلک‌لیست | [CallService.java](src/main/java/ir/api/sdk/services/CallService.java) |
| `CallOTP` | وب سرویس OTP تلفنی | اعلام کد یک‌بارمصرف با تماس، پشتیبان پیامک | [CallOTPService.java](src/main/java/ir/api/sdk/services/CallOTPService.java) |
| `CallOTPalt` | وب سرویس OTP تلفنی alt | OTP تلفنی با شبکه‌ی مجزا، پشتیبان CallOTP | [CallOTPaltService.java](src/main/java/ir/api/sdk/services/CallOTPaltService.java) |
| `SmsOTP` | وب سرویس OTP پیامکی | ارسال کد یا رمز پیامکی با خط ۸ رقمی رند | [SmsOTPService.java](src/main/java/ir/api/sdk/services/SmsOTPService.java) |
| `SendSms` | ارسال پیامک خدماتی | ارسال انواع پیامک با خط اختصاصی و خدماتی | [SendSmsService.java](src/main/java/ir/api/sdk/services/SendSmsService.java) |
| `VideoVerifySpeechText` | دریافت متن تصادفی ورودی احراز ویدئویی | تولید متن تصادفی برای خواندن در احراز ویدئویی | [VideoVerifySpeechTextService.java](src/main/java/ir/api/sdk/services/VideoVerifySpeechTextService.java) |
| `VideoVerify` | احراز ویدئویی بایومتریک | تطبیق چهره، زنده‌سنجی و تطبیق گفتار از ویدئوی سلفی | [VideoVerifyService.java](src/main/java/ir/api/sdk/services/VideoVerifyService.java) |
| `Enamad` | استعلام دارنده اینماد | استعلام وضعیت نماد اعتماد یک وب‌سایت | [EnamadService.java](src/main/java/ir/api/sdk/services/EnamadService.java) |
| `IsHoliday` | استعلام تعطیلی امروز | تعیین تعطیل بودن امروز | [IsHolidayService.java](src/main/java/ir/api/sdk/services/IsHolidayService.java) |
| `Wallpaper` | وب سرویس بگراند پویا برنامه | تصاویر پس‌زمینه‌ی روزانه از سراسر جهان | [WallpaperService.java](src/main/java/ir/api/sdk/services/WallpaperService.java) |
| `IPLocation` | وب سرویس تشخیص موقعیت IP | لوکیشن یک IP | [IPLocationService.java](src/main/java/ir/api/sdk/services/IPLocationService.java) |
| `CheckEmail` | اعتبار سنجی ایمیل | صحت آدرس و فعال بودن ایمیل | [CheckEmailService.java](src/main/java/ir/api/sdk/services/CheckEmailService.java) |
| `IPIsIran` | وب سرویس تشخیص IP ایرانی | ایرانی بودن IP کاربر | [IPIsIranService.java](src/main/java/ir/api/sdk/services/IPIsIranService.java) |
| `MyIP` | وب سرویس دریافت IP برنامه (کلاینت) | دریافت IP برنامه برای بررسی اتصال و محدودیت IP | [MyIPService.java](src/main/java/ir/api/sdk/services/MyIPService.java) |
| `BankAccountInfo` | استعلام شبا با شماره حساب | دریافت شبای متعلق به یک شماره حساب | [BankAccountInfoService.java](src/main/java/ir/api/sdk/services/BankAccountInfoService.java) |
| `BankCardInfo` | استعلام مشخصات کارت بانکی | نام دارنده، شبا و شماره حساب از شماره کارت | [BankCardInfoService.java](src/main/java/ir/api/sdk/services/BankCardInfoService.java) |
| `CardInfo` | استعلام نام مالک کارت بانکی | نام صاحب کارت بانکی | [CardInfoService.java](src/main/java/ir/api/sdk/services/CardInfoService.java) |
| `CardToIban` | سرویس تبدیل کارت به شبا | مشخصات شبای یک کارت بانکی | [CardToIbanService.java](src/main/java/ir/api/sdk/services/CardToIbanService.java) |
| `IbanInfo` | استعلام نام دارنده شبا | نام شخص، نام بانک و فعال بودن شبا | [IbanInfoService.java](src/main/java/ir/api/sdk/services/IbanInfoService.java) |
| `CompanyInfo` | استعلام شخص حقوقی | اطلاعات ثبتی شخص حقوقی با شناسه ملی | [CompanyInfoService.java](src/main/java/ir/api/sdk/services/CompanyInfoService.java) |
| `CompanyMembers` | استعلام اعضای هیئت مدیره | اعضای هیئت مدیره و سهامداران شرکت | [CompanyMembersService.java](src/main/java/ir/api/sdk/services/CompanyMembersService.java) |
| `CompanyNewspapers` | استعلام اگهی های روزنامه رسمی | آگهی‌های روزنامه‌ی رسمی و محلی شرکت‌ها | [CompanyNewspapersService.java](src/main/java/ir/api/sdk/services/CompanyNewspapersService.java) |
| `CompanySignatories` | استعلام صاحبین حق امضا شرکت‌ها | فهرست دارندگان حق امضا طبق روزنامه‌ی رسمی | [CompanySignatoriesService.java](src/main/java/ir/api/sdk/services/CompanySignatoriesService.java) |
| `TaxRecords` | استعلام پرونده ها مالیاتی | پرونده‌های مالیاتی و وضعیت ثبت‌نام اشخاص | [TaxRecordsService.java](src/main/java/ir/api/sdk/services/TaxRecordsService.java) |
| `GeoToAddress` | تبدیل لوکیشن به آدرس | استان، شهر و آدرس از مختصات جغرافیایی | [GeoToAddressService.java](src/main/java/ir/api/sdk/services/GeoToAddressService.java) |
| `PostalCodeInfo` | سرویس استعلام کدپستی | آدرس دقیق یک کد پستی از پست | [PostalCodeInfoService.java](src/main/java/ir/api/sdk/services/PostalCodeInfoService.java) |
| `PostalCodePro` | سرویس استعلام کدپستی نسخه Pro | آدرس دقیق کد پستی به‌همراه لوکیشن | [PostalCodeProService.java](src/main/java/ir/api/sdk/services/PostalCodeProService.java) |
| `PostalTracking` | سرویس رهیگیری بسته پستی | وضعیت و رویدادهای مرسوله با کد رهگیری | [PostalTrackingService.java](src/main/java/ir/api/sdk/services/PostalTrackingService.java) |
| `PostalCodeLocation` | سرویس دریافت لوکیشن با کدپستی | لوکیشن یک کد پستی | [PostalCodeLocationService.java](src/main/java/ir/api/sdk/services/PostalCodeLocationService.java) |
| `ChatGPT` | وب سرویس Chat GPT | دسترسی به GPT نسخه ۴ | [ChatGPTService.java](src/main/java/ir/api/sdk/services/ChatGPTService.java) |
| `TextToSpeech` | تبدیل متن به صوت با هوش مصنوعی بومی | تبدیل متن کوتاه به صوت، سازگار با اینترنت ملی | [TextToSpeechService.java](src/main/java/ir/api/sdk/services/TextToSpeechService.java) |
| `Sana` | استعلام سامانه ثنا | داشتن یا نداشتن شماره ثنا | [SanaService.java](src/main/java/ir/api/sdk/services/SanaService.java) |
| `UnpaidCheque` | استعلام تعداد چک برگشتی | تعداد و مبلغ چک‌های برگشتی | [UnpaidChequeService.java](src/main/java/ir/api/sdk/services/UnpaidChequeService.java) |
| `UnpaidChequeLite` | استعلام تعداد چک برگشتی Lite | فقط تعداد چک‌های برگشتی | [UnpaidChequeLiteService.java](src/main/java/ir/api/sdk/services/UnpaidChequeLiteService.java) |
| `UnpaidChequePro` | استعلام تعداد چک برگشتی پرو | تعداد، مبلغ و لیست چک‌های برگشتی با شعبه | [UnpaidChequeProService.java](src/main/java/ir/api/sdk/services/UnpaidChequeProService.java) |
| `ChequeColor` | استعلام رنگ چک صیادی | وضعیت رنگی اعتبار صادرکننده‌ی چک | [ChequeColorService.java](src/main/java/ir/api/sdk/services/ChequeColorService.java) |
| `ChequeInfo` | استعلام مشخصات چک صیادی | جزئیات چک صیادی با شناسه‌ی چک | [ChequeInfoService.java](src/main/java/ir/api/sdk/services/ChequeInfoService.java) |
| `License` | استعلام اعتبار مجوز شغلی | اعتبار پروانه کسب شخصی یا شرکتی | [LicenseService.java](src/main/java/ir/api/sdk/services/LicenseService.java) |
| `MedicalLicense` | استعلام اعتبار پروانه پزشکی | اعتبار پروانه‌ی پزشکی | [MedicalLicenseService.java](src/main/java/ir/api/sdk/services/MedicalLicenseService.java) |
| `ActiveLoans` | استعلام تسهیلات فعال بانکی | تسهیلات فعال، مانده‌ی بدهی و معوقات | [ActiveLoansService.java](src/main/java/ir/api/sdk/services/ActiveLoansService.java) |
| `PassportStatus` | استعلام وضعیت پاسپورت | اعتبار و وضعیت گذرنامه | [PassportStatusService.java](src/main/java/ir/api/sdk/services/PassportStatusService.java) |
| `DrivingScore` | استعلام نمره منفی گواهینامه | نمرات منفی و تعداد خلافی گواهینامه | [DrivingScoreService.java](src/main/java/ir/api/sdk/services/DrivingScoreService.java) |
| `DrivingLisense` | استعلام گواهینامه رانندگی قدیم | اعتبار گواهینامه‌ی رانندگی (نسخه‌ی قدیم) | [DrivingLisenseService.java](src/main/java/ir/api/sdk/services/DrivingLisenseService.java) |
| `DrivingLicense` | استعلام گواهینامه رانندگی جدید | اعتبار گواهینامه‌ی رانندگی (نسخه‌ی جدید) | [DrivingLicenseService.java](src/main/java/ir/api/sdk/services/DrivingLicenseService.java) |
| `MilitaryStatus` | استعلام خدمت سربازی | وضعیت نظام وظیفه با کد ملی و تاریخ تولد | [MilitaryStatusService.java](src/main/java/ir/api/sdk/services/MilitaryStatusService.java) |
| `ActivePlates` | استعلام پلاک های فعال | فهرست پلاک‌های فعال یک فرد | [ActivePlatesService.java](src/main/java/ir/api/sdk/services/ActivePlatesService.java) |
| `PlateHistory` | استعلام تاریخچه پلاک | تاریخچه‌ی پلاک، مدل خودرو و تاریخ نصب و فک | [PlateHistoryService.java](src/main/java/ir/api/sdk/services/PlateHistoryService.java) |
| `VehicleCard` | استعلام کارت و سند خودرو | اعتبار کارت خودرو و سند مالکیت | [VehicleCardService.java](src/main/java/ir/api/sdk/services/VehicleCardService.java) |
| `VehicleInfo` | استعلام مشخصات و مدل خودرو | شماره موتور، شاسی، VIN و مدل خودرو | [VehicleInfoService.java](src/main/java/ir/api/sdk/services/VehicleInfoService.java) |
| `VehicleViolation` | وب سرویس استعلام خلافی خودرو | میزان خلافی‌های خودرو | [VehicleViolationService.java](src/main/java/ir/api/sdk/services/VehicleViolationService.java) |
| `NationalityStatus` | استعلام وضعیت اتباع | اطلاعات و اعتبار کارت اتباع | [NationalityStatusService.java](src/main/java/ir/api/sdk/services/NationalityStatusService.java) |
| `WatterBill` | وب سرویس قبض آب | وضعیت پرداخت و بدهی قبض آب | [WatterBillService.java](src/main/java/ir/api/sdk/services/WatterBillService.java) |
| `WatterBillInfo` | وب سرویس قبض آب با جزئیات | قبض آب به‌همراه مشخصات اشتراک | [WatterBillInfoService.java](src/main/java/ir/api/sdk/services/WatterBillInfoService.java) |
| `GasBill` | وب سرویس قبض گاز | وضعیت پرداخت و بدهی قبض گاز | [GasBillService.java](src/main/java/ir/api/sdk/services/GasBillService.java) |
| `GasBillInfo` | وب سرویس قبض گاز با جزئیات | قبض گاز به‌همراه مشخصات اشتراک | [GasBillInfoService.java](src/main/java/ir/api/sdk/services/GasBillInfoService.java) |
| `PowerBill` | وب سرویس قبض برق | وضعیت پرداخت و بدهی قبض برق | [PowerBillService.java](src/main/java/ir/api/sdk/services/PowerBillService.java) |
| `PowerBillInfo` | وب سرویس قبض برق با جزئیات | قبض برق به‌همراه مشخصات مشترک | [PowerBillInfoService.java](src/main/java/ir/api/sdk/services/PowerBillInfoService.java) |

---

## ۶. راهنمای هر سرویس

در همه‌ی سرویس‌ها، متد کامل `post(..., int timeoutSeconds)` و overload کوتاه بدون `timeoutSeconds` وجود دارد (بخش ۳، «مهلت پاسخ»). رکوردهای `data` داخل همان کلاس سرویس تعریف شده‌اند (مثلاً `PersonInfoService.PersonInfoData`).

### Echo

تست و پیاده‌سازی رایگان با ساختار یکسان با سایر سرویس‌ها.

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `name` | `String` | بله | نام شما؟ | `علی` |

```java
ApiResult<EchoService.EchoData> r = EchoService.post("علی");
if (r.success() && r.data() != null) {
    System.out.println(r.data().greeting() + " / توکن معتبر: " + r.data().tokenStatus());
}
```

نمونه‌ی `data`: `{ "greeting": "سلام علی", "job": "Developer", "quirks": ["..."], "tokenStatus": true }`

### Shahkar

تطبیق کد ملی با شماره موبایل به‌صورت رمزشده، با پشتیبانی اشخاص حقوقی.

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `nationalCode` | `String` | بله | کد ملی یا شناسه ملی | `0010007700` |
| `mobile` | `String` | بله | موبایل با فرمت 09120001111 | `09120000000` |
| `isCompany` | `boolean` | بله | حقوقی یا حقیقی (پیش‌فرض `false`) | `false` |

```java
ApiResult<Boolean> r = ShahkarService.post("0010007700", "09120000000");
if (r.success()) {
    System.out.println(Boolean.TRUE.equals(r.data()) ? "تطابق دارد" : "تطابق ندارد");
}
```

نمونه‌ی `data`: `true`

نکته: برای شخص حقوقی، overload سه‌پارامتری را با `isCompany = true` صدا بزنید.

### ShahkarLite

نسخه‌ی سبک شاهکار برای کسب‌وکارهای کوچک.

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `nationalCode` | `String` | بله | کد ملی | `0010007700` |
| `mobile` | `String` | بله | موبایل با فرمت 09120001111 | `09120000000` |

```java
ApiResult<Boolean> r = ShahkarLiteService.post("0010007700", "09120000000");
if (r.success()) {
    System.out.println(Boolean.TRUE.equals(r.data()) ? "تطابق دارد" : "تطابق ندارد");
}
```

نمونه‌ی `data`: `true`

### ShahkarPro

شاهکار با پایداری بالاتر، مناسب سازمان‌ها و کسب‌وکارهای بزرگ.

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `nationalCode` | `String` | بله | کد ملی یا شناسه ملی | `0010007700` |
| `mobile` | `String` | بله | موبایل با فرمت 09120001111 | `09120000000` |
| `isCompany` | `boolean` | بله | حقوقی یا حقیقی (پیش‌فرض `false`) | `false` |

```java
ApiResult<Boolean> r = ShahkarProService.post("0010007700", "09120000000", false);
if (r.success()) {
    System.out.println(Boolean.TRUE.equals(r.data()) ? "تطابق دارد" : "تطابق ندارد");
}
```

نمونه‌ی `data`: `true`

### PersonInfo

مشخصات هویتی و زنده بودن فرد از ثبت احوال (نیاز به سطح مجوز trust level).

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `nationalCode` | `String` | بله | کد ملی | `0010007700` |
| `birthDate` | `String` | بله | تاریخ تولد به فرمت 1370/1/1 | `1371/1/1` |

```java
ApiResult<PersonInfoService.PersonInfoData> r = PersonInfoService.post("0010007700", "1371/1/1");
if (r.success() && r.data() != null) {
    System.out.println(r.data().firstName() + " " + r.data().lastName() + " - زنده: " + r.data().alive());
}
```

نمونه‌ی `data`: `{ "nationalCode": "0010007700", "firstName": "محسن", "lastName": "اکبری", "fatherName": "علی", "gender": 1, "alive": true }`

### PersonData

مشخصات هویتی و زنده بودن فرد همراه با عکس کارت ملی (ارائه به سازمان‌ها و شرکت‌ها با مجوزهای لازم).

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `nationalCode` | `String` | بله | کد ملی | `0010007700` |
| `birthDate` | `String` | بله | تاریخ تولد به فرمت 1370/1/1 | `1371/1/1` |

مهلت پیش‌فرض: **۶۰ ثانیه** — پاسخ حاوی تصویر Base64 است و حجم بیشتری دارد.

```java
ApiResult<PersonDataService.PersonDataData> r = PersonDataService.post("0010007700", "1371/1/1");
if (r.success() && r.data() != null) {
    byte[] image = Base64.getDecoder().decode(r.data().imageBase64());
}
```

نمونه‌ی `data`: `{ "nationalCode": "0010007700", "firstName": "علی", "lastName": "رضایی", "fatherName": "محمد", "gender": 1, "alive": true, "imageBase64": "iVBORw0..." }`

نکته: `imageBase64` ممکن است `null` باشد؛ پیش از رمزگشایی بررسی کنید.

### CardMatch

اطمینان از تعلق کارت بانکی به کد ملی مشتری.

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `nationalCode` | `String` | بله | کد ملی | `0010007700` |
| `birthDate` | `String` | بله | تاریخ تولد به فرمت 1370/1/1 | `1371/1/1` |
| `cardNumber` | `String` | بله | شماره کارت بانکی | `6037990000000000` |

```java
ApiResult<Boolean> r = CardMatchService.post("0010007700", "1371/1/1", "6037990000000000");
if (r.success()) {
    System.out.println(Boolean.TRUE.equals(r.data()) ? "تطابق دارد" : "تطابق ندارد");
}
```

نمونه‌ی `data`: `true`

### CardMobileMatch

اطمینان از تعلق کارت بانکی به شماره موبایل مشتری.

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `mobile` | `String` | بله | موبایل با فرمت 09120001111 | `09120000000` |
| `cardNumber` | `String` | بله | شماره کارت بانکی | `6037990000000000` |

```java
ApiResult<Boolean> r = CardMobileMatchService.post("09120000000", "6037990000000000");
if (r.success()) {
    System.out.println(Boolean.TRUE.equals(r.data()) ? "تطابق دارد" : "تطابق ندارد");
}
```

نمونه‌ی `data`: `true`

### IbanMatch

اطمینان از تعلق شبا به کد ملی مشتری.

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `nationalCode` | `String` | بله | کد ملی | `0010007700` |
| `birthDate` | `String` | بله | تاریخ تولد به فرمت 1370/1/1 | `1371/1/1` |
| `iban` | `String` | بله | شماره شبا ۲۶ رقمی به فرمت IR000000000000000000000000 | `IR820540102680020817909002` |

```java
ApiResult<Boolean> r = IbanMatchService.post("0010007700", "1371/1/1", "IR820540102680020817909002");
if (r.success()) {
    System.out.println(Boolean.TRUE.equals(r.data()) ? "تطابق دارد" : "تطابق ندارد");
}
```

نمونه‌ی `data`: `true`

### IbanMatchPro

تطبیق شبا و کد ملی بدون تاریخ تولد؛ مناسب KYC، پرداخت و تسویه‌حساب.

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `nationalCode` | `String` | بله | کد ملی | `0010007700` |
| `iban` | `String` | بله | شماره شبا ۲۶ رقمی به فرمت IR000000000000000000000000 | `IR820540102680020817909002` |

مهلت پیش‌فرض: **۳۰ ثانیه** (سراسری) — استعلام سبک.

```java
ApiResult<Boolean> r = IbanMatchProService.post("0010007700", "IR820540102680020817909002");
if (r.success()) {
    System.out.println(Boolean.TRUE.equals(r.data()) ? "تطابق دارد" : "تطابق ندارد");
}
```

نمونه‌ی `data`: `true`

### Call

اعلام پیام‌های طولانی از طریق تماس تلفنی؛ بدون بلک‌لیست، به شماره‌های ثابت و همراه.

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `voiceID` | `String` | بله | شناسه فایل صوتی | `397FB7F7-38A5-4748-A72B-352FF36B0D71` |
| `numbers` | `List<String>` | بله | لیستی از شماره موبایل‌ها یا تلفن‌های ثابت | `["09120000000", "02112345678"]` |

مهلت پیش‌فرض: **۱۲۰ ثانیه** — ارسال گروهی به فهرستی از شماره‌ها، پردازش زمان‌بر.

```java
ApiResult<Boolean> r = CallService.post("397FB7F7-38A5-4748-A72B-352FF36B0D71", List.of("09120000000"));
if (!r.success()) {
    System.out.println(r.message());
}
```

نمونه‌ی `data`: `true`

### CallOTP

اعلام کد یک‌بارمصرف با تماس تلفنی؛ پشتیبان ارسال پیامکی.

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `code` | `String` | بله | کد یک‌بارمصرف یا OTP | `12345` |
| `number` | `String` | بله | شماره موبایل 09121112222 یا تلفن ثابت به فرمت 02122228888 | `09121112222` |

```java
ApiResult<Boolean> r = CallOTPService.post("12345", "09121112222");
if (!r.success()) {
    System.out.println(r.message());
}
```

نمونه‌ی `data`: `true`

نکته: کد را سمت برنامه با `SecureRandom` تولید کنید و هرگز در پاسخ HTTP یا لاگ برنگردانید (بخش ۷).

### CallOTPalt

OTP تلفنی با شبکه‌ی مجزا؛ گزینه‌ی پشتیبان CallOTP.

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `code` | `String` | بله | کد یک‌بارمصرف یا OTP | `1234` |
| `number` | `String` | بله | شماره موبایل 09121112222 یا تلفن ثابت به فرمت 02122228888 | `09121112222` |

```java
ApiResult<Boolean> r = CallOTPaltService.post("1234", "09121112222");
if (!r.success()) {
    System.out.println(r.message());
}
```

نمونه‌ی `data`: `true`

### SmsOTP

ارسال کد یا رمز پیامکی به تمامی شماره‌ها با خط ۸ رقمی رند.

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `code` | `String` | بله | کد یا OTP | `123456` |
| `mobile` | `String` | بله | موبایل به فرمت 09121112222 | `09120000000` |
| `template` | `int` | خیر | کد=0 کد ورود=1 کد تایید=2 رمز=3 رمز ورود=4 (پیش‌فرض `1`) | `1` |

```java
ApiResult<Boolean> r = SmsOTPService.post("123456", "09120000000");          // قالب پیش‌فرض ۱
ApiResult<Boolean> r2 = SmsOTPService.post("123456", "09120000000", 2);      // قالب «کد تایید»
if (!r.success()) {
    System.out.println(r.message());
}
```

نمونه‌ی `data`: `true`

نکته: برای افزودن نام به انتهای پیامک به پشتیبانی پیام دهید.

### SendSms

ارسال انواع پیامک با خط اختصاصی و خدماتی.

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `message` | `String` | بله | متن پیامک | `کاربر گرامی بسته شما با شماره 1828772 به پست ارسال شد` |
| `mobiles` | `List<String>` | بله | موبایل‌ها به‌صورت لیست | `["09120001111", "09120002222"]` |

مهلت پیش‌فرض: **۱۲۰ ثانیه** — ارسال گروهی به فهرستی از شماره‌ها.

```java
ApiResult<Integer> r = SendSmsService.post("متن پیامک", List.of("09120001111", "09120002222"));
if (r.success() && r.data() != null) {
    System.out.println("نتیجه‌ی ارسال: " + r.data());
}
```

نمونه‌ی `data`: `2` (مقدار عددی)

### VideoVerifySpeechText

تولید متن تصادفی برای خواندن در احراز ویدئویی. بدون ورودی.

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| — | — | — | این سرویس ورودی ندارد | — |

مهلت پیش‌فرض: **۳۰ ثانیه** (سراسری) — تولید یک متن کوتاه.

```java
ApiResult<String> r = VideoVerifySpeechTextService.post();
if (r.success() && r.data() != null) {
    String speechText = r.data(); // این متن را به کاربر نشان دهید تا هنگام ضبط بخواند
}
```

نمونه‌ی `data`: `"بهار فصل شگوفه هاست"`

### VideoVerify

تطبیق چهره، زنده‌سنجی و تطبیق گفتار از ویدئوی سلفی با اطلاعات هویتی و تصویر کارت ملی.

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `nationalCode` | `String` | بله | کد ملی | `0010007700` |
| `birthDate` | `String` | بله | تاریخ تولد به فرمت 1370/1/1 | `1371/1/1` |
| `serialNumber` | `String` | بله | سریال پشت کارت ملی یا رهگیری رسید کارت ملی | `i1R8389398` |
| `videoBase64` | `String` | بله | ویدئوی سلفی کاربر به‌صورت Base64 و حداکثر ۵ مگابایت | `iVBORw0...` |
| `speechText` | `String` | بله | متن تصادفی که فرد هنگام ضبط می‌خواند (از VideoVerifySpeechText) | `بهار فصل شگوفه هاست` |
| `matchingThreshold` | `Integer` | خیر | حد آستانه‌ی تطبیق چهره (پیش‌فرض `80`) | `80` |
| `livenessThreshold` | `Integer` | خیر | حد آستانه‌ی زنده‌سنجی (پیش‌فرض `80`) | `80` |
| `speechThreshold` | `Integer` | خیر | حد آستانه‌ی تطبیق گفتار (پیش‌فرض `50`) | `50` |

مهلت پیش‌فرض: **۱۸۰ ثانیه** — ارسال ویدئوی Base64 تا ۵ مگابایت و پردازش بایومتریک زمان‌بر.

```java
String video = Base64.getEncoder().encodeToString(Files.readAllBytes(Path.of("selfie.mp4")));
var request = VideoVerifyService.VideoVerifyRequest.of(
        "0010007700", "1371/1/1", "i1R8389398", video, "بهار فصل شگوفه هاست");
ApiResult<VideoVerifyService.VideoVerifyData> r = VideoVerifyService.post(request);
if (r.success() && r.data() != null) {
    System.out.println(r.data().isPassed() ? "احراز شد" : "احراز نشد");
}
```

نمونه‌ی `data`: `{ "matchingScore": 95, "isMatch": true, "livenessScore": 85, "isLiveness": true, "speechScore": 55, "isSpeechMatched": true, "isPassed": true }`

نکته: چون بیش از پنج پارامتر دارد، ورودی یک `record` است؛ برای حد آستانه‌های سفارشی، سازنده‌ی کامل `new VideoVerifyRequest(...)` را صدا بزنید. خواندن فایل ویدئو در کد شما انجام می‌شود، نه در SDK.

### Enamad

استعلام وضعیت نماد اعتماد الکترونیکی یک وب‌سایت.

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `domain` | `String` | بله | نام دامنه | `mci.ir` |

```java
ApiResult<EnamadService.EnamadData> r = EnamadService.post("mci.ir");
if (r.success() && r.data() != null) {
    System.out.println(r.data().title() + " - ستاره: " + r.data().star());
}
```

نمونه‌ی `data`: `{ "domain": "mci.ir", "title": "...", "province": "...", "city": "...", "star": 2, "addDate": "...", "expDate": "..." }`

### IsHoliday

تعیین تعطیل بودن امروز؛ برای اجرا یا توقف سرویس‌ها در روزهای تعطیل.

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `weekend` | `boolean` | خیر | تعطیلات آخر هفته هم لحاظ شود؟ (پیش‌فرض `true`) | `true` |

```java
ApiResult<Boolean> r = IsHolidayService.post();        // weekend = true
ApiResult<Boolean> r2 = IsHolidayService.post(false);  // فقط تعطیلات رسمی
if (r.success()) {
    System.out.println(Boolean.TRUE.equals(r.data()) ? "امروز تعطیل است" : "امروز کاری است");
}
```

نمونه‌ی `data`: `false`

### Wallpaper

تصاویر پس‌زمینه‌ی روزانه از سراسر جهان. بدون ورودی.

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| — | — | — | این سرویس ورودی ندارد | — |

```java
ApiResult<String> r = WallpaperService.post();
if (r.success() && r.data() != null) {
    System.out.println(r.data());
}
```

نمونه‌ی `data`: رشته (مطابق OpenAPI از نوع `string`)

### IPLocation

لوکیشن یک IP.

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `ip` | `String` | بله | آی‌پی ورژن ۴ | `5.212.154.19` |

```java
ApiResult<IPLocationService.IPLocationData> r = IPLocationService.post("5.212.154.19");
if (r.success() && r.data() != null) {
    System.out.println(r.data().country() + " / " + r.data().city() + " / " + r.data().isp());
}
```

نمونه‌ی `data`: `{ "query": "5.212.154.19", "status": "success", "country": "Iran", "countryCode": "IR", "region": "30", "regionName": "Tehran Province", "city": "Tehran", "zip": "...", "lat": 35.1327, "lon": 50.2916, "timezone": "Asia/Tehran", "isp": "...", "org": "...", "as": "..." }`

### CheckEmail

صحت آدرس و فعال بودن ایمیل.

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `email` | `String` | بله | ایمیل | `info@api.ir` |

```java
ApiResult<Boolean> r = CheckEmailService.post("info@api.ir");
if (r.success()) {
    System.out.println(Boolean.TRUE.equals(r.data()) ? "ایمیل معتبر است" : "ایمیل نامعتبر است");
}
```

نمونه‌ی `data`: `true`

### IPIsIran

ایرانی بودن IP کاربر.

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `ip` | `String` | بله | آی‌پی ورژن ۴ | `192.168.1.1` |

```java
ApiResult<Boolean> r = IPIsIranService.post("5.212.154.19");
if (r.success()) {
    System.out.println(Boolean.TRUE.equals(r.data()) ? "IP ایرانی است" : "IP ایرانی نیست");
}
```

نمونه‌ی `data`: `true`

### MyIP

دریافت IP برنامه برای بررسی اتصال و تنظیم محدودیت IP روی کلیدها. بدون ورودی.

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| — | — | — | این سرویس ورودی ندارد | — |

```java
ApiResult<String> r = MyIPService.post();
if (r.success() && r.data() != null) {
    System.out.println("IP سرور شما: " + r.data());
}
```

نمونه‌ی `data`: `"5.212.154.19"`

نکته: مقدار برگشتی را برای تنظیم محدودیت IP کلید در پنل `https://p.api.ir` استفاده کنید.

### BankAccountInfo

دریافت شبای متعلق به یک شماره حساب.

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `accountNumber` | `String` | بله | شماره حساب بانکی | `3022.100.18878774.1` |
| `bankCode` | `String` | خیر | کد بانک (مرکزی=010 ملت=012 ملی=017 تجارت=018 … فهرست کامل در Javadoc) | `012` |

```java
ApiResult<BankAccountInfoService.BankAccountInfoData> r = BankAccountInfoService.post("3022.100.18878774.1", "012");
if (r.success() && r.data() != null) {
    System.out.println(r.data().iban() + " - فعال: " + r.data().active());
}
```

نمونه‌ی `data`: `{ "iban": "IR820540102680020817909002", "active": true, "owners": ["مالک ۱", "مالک ۲"] }`

نکته: اگر `bankCode` را ندهید (overload تک‌پارامتری)، این کلید اصلاً در بدنه ارسال نمی‌شود.

### BankCardInfo

نام دارنده، شبا و شماره حساب از شماره کارت.

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `cardNumber` | `String` | بله | شماره کارت | `6037990000000000` |

```java
ApiResult<BankCardInfoService.BankCardInfoData> r = BankCardInfoService.post("6037990000000000");
if (r.success() && r.data() != null) {
    System.out.println(r.data().name() + " / " + r.data().iban() + " / " + r.data().accountNumber());
}
```

نمونه‌ی `data`: `{ "name": "امیر تبریزی", "iban": "IR820540102680020817909002", "accountNumber": "122.344.1234567890.1" }`

### CardInfo

نام صاحب کارت بانکی.

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `cardNumber` | `String` | بله | شماره کارت بانکی | `6037990000000000` |

```java
ApiResult<CardInfoService.CardInfoData> r = CardInfoService.post("6037990000000000");
if (r.success() && r.data() != null) {
    System.out.println(r.data().name());
}
```

نمونه‌ی `data`: `{ "name": "بانک ملت" }`

### CardToIban

مشخصات شبای یک کارت بانکی.

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `cardNumber` | `String` | بله | شماره کارت بانکی | `6037990000000000` |

```java
ApiResult<CardToIbanService.CardToIbanData> r = CardToIbanService.post("6037990000000000");
if (r.success() && r.data() != null) {
    System.out.println(r.data().name() + " / " + r.data().iban() + " / " + r.data().bankName());
}
```

نمونه‌ی `data`: `{ "name": "علی رضایی", "iban": "IR820540102680020817909002", "bankName": "بانک ملت" }`

### IbanInfo

نام شخص، نام بانک و فعال بودن شبا.

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `iban` | `String` | بله | شماره شبا ۲۶ رقمی به فرمت IR000000000000000000000000 | `IR820540102680020817909002` |

```java
ApiResult<IbanInfoService.IbanInfoData> r = IbanInfoService.post("IR820540102680020817909002");
if (r.success() && r.data() != null) {
    System.out.println(r.data().name() + " / " + r.data().bankName() + " / فعال: " + r.data().active());
}
```

نمونه‌ی `data`: `{ "name": "علی رضایی", "bankName": "بانک ملت", "active": true }`

### CompanyInfo

اطلاعات ثبتی شخص حقوقی با شناسه ملی.

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `nationalID` | `String` | بله | شناسه ملی شرکت | `14007650912` |

```java
ApiResult<CompanyInfoService.CompanyInfoData> r = CompanyInfoService.post("14007650912");
if (r.success() && r.data() != null) {
    System.out.println(r.data().name() + " (" + r.data().companyType() + ") - فعال: " + r.data().active());
}
```

نمونه‌ی `data`: `{ "companyType": "شركت سهامي خاص", "name": "شرکت نمونه", "nationalID": 14000567890, "registerNumber": 12345, "registerDate": "1400/01/01", "active": true, "address": "...", "postalCode": "1234567890", "province": "تهران", "city": "تهران", "endDate": null }`

### CompanyMembers

اعضای هیئت مدیره و سهامداران شرکت.

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `nationalID` | `String` | بله | شناسه ملی شرکت | `14007650912` |

```java
ApiResult<CompanyMembersService.CompanyMembersData> r = CompanyMembersService.post("14007650912");
if (r.success() && r.data() != null && r.data().boardMembers() != null) {
    for (var m : r.data().boardMembers()) {
        System.out.println(m.firstName() + " " + m.lastName() + " - " + m.roleName());
    }
}
```

نمونه‌ی `data`: `{ "boardMembers": [{ "nationalID": "0010007700", "firstName": "علی", "lastName": "رضایی", "roleCode": 1, "roleName": "مدیرعامل" }], "shareHolders": [{ "nationalID": "0010007700", "firstName": "علی", "lastName": "رضایی", "percentage": 0.1 }] }`

### CompanyNewspapers

آگهی‌های روزنامه‌ی رسمی و محلی شرکت‌ها. `data` یک **لیست** است.

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `nationalID` | `String` | بله | شناسه ملی شرکت | `14007650912` |

```java
ApiResult<List<CompanyNewspapersService.CompanyNewspaper>> r = CompanyNewspapersService.post("14007650912");
if (r.success() && r.data() != null) {
    for (var n : r.data()) {
        System.out.println(n.publicationDate() + " - " + n.title());
    }
}
```

نمونه‌ی `data`: `[{ "newsID": 127530479, "title": "...", "nationalID": "14007650912", "description": "...", "capital": 500000000, "publicationDate": "1404/01/01", "number": "12345", "city": "تهران", "page": 24, "letterDate": "1404/01/02", "letterNumber": "..." }]`

### CompanySignatories

فهرست دارندگان حق امضا طبق روزنامه‌ی رسمی.

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `nationalID` | `String` | بله | شناسه ملی شرکت | `14000567890` |

```java
ApiResult<CompanySignatoriesService.CompanySignatoriesData> r = CompanySignatoriesService.post("14000567890");
if (r.success() && r.data() != null && r.data().signholders() != null) {
    for (var s : r.data().signholders().obligatorySignature()) {
        System.out.println(s.name() + " - " + s.title());
    }
}
```

نمونه‌ی `data`: `{ "allowedTopics": "...", "signholders": { "obligatorySignature": [...], "normalSignature": [...], "obligatoryAndNormalSignature": [...] }, "signatureFullText": "...", "newspaperDate": "...", "newsletterDate": "...", "title": "...", "boardMembers": [{ "startDate": "...", "endDate": "...", "byNewsID": 3001, "person": { "title": "علی رضایی", "nationalCode": "0055454333" }, "position": { "title": "...", "firstRole": "...", "secondRole": "..." } }] }`

### TaxRecords

پرونده‌های مالیاتی و وضعیت ثبت‌نام اشخاص حقیقی یا حقوقی.

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `inquiryCode` | `String` | بله | شماره ملی حقیقی / شناسه ملی حقوقی / شماره فراگیر / شماره رهگیری / شماره اقتصادی | `14007650912` |

```java
ApiResult<TaxRecordsService.TaxRecordsData> r = TaxRecordsService.post("14007650912");
if (r.success() && r.data() != null && r.data().records() != null) {
    for (var rec : r.data().records()) {
        System.out.println(rec.name() + " - " + rec.registrationStatus());
    }
}
```

نمونه‌ی `data`: `{ "records": [{ "name": "شرکت سهامی پتروپارس", "economicCode": "14000567890", "registrationStatus": "فعال", "registrationStep": "گام 4" }] }`

### GeoToAddress

استان، شهر و آدرس از مختصات جغرافیایی.

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `latitude` | `double` | بله | Latitude | `35.6892` |
| `longitude` | `double` | بله | Longitude | `51.389` |

```java
ApiResult<GeoToAddressService.GeoToAddressData> r = GeoToAddressService.post(35.6892, 51.389);
if (r.success() && r.data() != null) {
    System.out.println(r.data().province() + " / " + r.data().city() + " / " + r.data().address());
}
```

نمونه‌ی `data`: `{ "province": "تهران", "city": "تهران", "address": "تهران، خیابان انقلاب، پلاک 12" }`

### PostalCodeInfo

آدرس دقیق یک کد پستی از پست.

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `postalCode` | `String` | بله | کد پستی | `1234567890` |

```java
ApiResult<PostalCodeInfoService.PostalCodeInfoData> r = PostalCodeInfoService.post("1234567890");
if (r.success() && r.data() != null) {
    System.out.println(r.data().address());
}
```

نمونه‌ی `data`: `{ "province": "تهران", "city": "تهران", "town": "مرکز", "district": "1", "street": "انقلاب", "street2": "12", "number": "10", "floor": "1", "sideFloor": "شرقی", "buildingName": "...", "description": "...", "address": "..." }`

### PostalCodePro

آدرس دقیق کد پستی به‌همراه لوکیشن.

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `postalCode` | `String` | بله | کد پستی | `1234567890` |

```java
ApiResult<PostalCodeProService.PostalCodeProData> r = PostalCodeProService.post("1234567890");
if (r.success() && r.data() != null) {
    System.out.println(r.data().address() + " (" + r.data().lat() + ", " + r.data().longitude() + ")");
}
```

نمونه‌ی `data`: `{ ...فیلدهای PostalCodeInfo..., "mapUrl": "https://maps.google.com/?q=...", "lat": 35.6892, "long": 51.389 }`

نکته: کلید JSON `long` در جاوا کلمه‌ی رزروشده است؛ در رکورد با نام `longitude()` خوانده می‌شود.

### PostalTracking

وضعیت و رویدادهای مرسوله با کد رهگیری.

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `trackingCode` | `String` | بله | کد رهگیری مرسوله | `1234567890` |

```java
ApiResult<PostalTrackingService.PostalTrackingData> r = PostalTrackingService.post("1234567890");
if (r.success() && r.data() != null && r.data().details() != null) {
    for (var d : r.data().details()) {
        System.out.println(d.date() + " " + d.time() + " - " + d.event());
    }
}
```

نمونه‌ی `data`: `{ "postType": "سفارشی", "sourcePostOffice": "...", "source": "تهران", "destination": "مشهد", "senderName": "...", "receiverName": "...", "sourcePostalCode": "...", "destinationPostalCode": "...", "weight": "500 گرم", "totalAmount": "150000 ریال", "details": [{ "date": "1403/01/15", "event": "...", "id": "123456", "postalNode": "...", "time": "14:30" }] }`

### PostalCodeLocation

لوکیشن یک کد پستی.

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `postalCode` | `String` | بله | کد پستی | `1234567890` |

```java
ApiResult<PostalCodeLocationService.PostalCodeLocationData> r = PostalCodeLocationService.post("1234567890");
if (r.success() && r.data() != null) {
    System.out.println(r.data().lat() + ", " + r.data().longitude() + " - " + r.data().mapUrl());
}
```

نمونه‌ی `data`: `{ "mapUrl": "https://maps.google.com/?q=34.6892,55.3890", "lat": 35.6892, "long": 51.389 }`

### ChatGPT

دسترسی به GPT نسخه ۴.

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `command` | `String` | بله | دستور | `GenerateSummary` |
| `data` | `String` | بله | متن ورودی برای پردازش | `متن نمونه برای پردازش` |
| `temperature` | `double` | خیر | میزان خلاقیت پاسخ (پیش‌فرض `1`) | `1` |

مهلت پیش‌فرض: **۱۲۰ ثانیه** — تولید متن با هوش مصنوعی، پردازش زمان‌بر.

```java
ApiResult<String> r = ChatGPTService.post("GenerateSummary", "متن نمونه برای پردازش");
if (r.success() && r.data() != null) {
    System.out.println(r.data());
}
```

نمونه‌ی `data`: رشته‌ی پاسخ مدل

### TextToSpeech

تبدیل متن کوتاه به صوت با هوش مصنوعی بومی؛ سازگار با اینترنت ملی.

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `text` | `String` | بله | متن پیام | `برای حضور در هر باشگاه ...` |
| `male` | `boolean` | بله | صدای گوینده آقا باشد یا خیر؟ | `true` |
| `ttsEngine` | `int` | بله | موتور هوشمند=1 موتور با هوش مصنوعی بومی=2 هوش مصنوعی خارجی=3 | `1` |

مهلت پیش‌فرض: **۱۲۰ ثانیه** — تولید صوت با هوش مصنوعی، پردازش زمان‌بر.

```java
ApiResult<String> r = TextToSpeechService.post("سلام، خوش آمدید", true, 1);
if (r.success() && r.data() != null) {
    String audio = r.data();
}
```

نمونه‌ی `data`: رشته (مطابق OpenAPI از نوع `string`)

### Sana

داشتن یا نداشتن شماره ثنا.

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `nationalCode` | `String` | بله | کد ملی یا شناسه ملی | `0010007700` |
| `isCompany` | `boolean` | بله | حقوقی یا حقیقی (پیش‌فرض `false`) | `false` |

```java
ApiResult<Boolean> r = SanaService.post("0010007700");
if (r.success()) {
    System.out.println(Boolean.TRUE.equals(r.data()) ? "ثنا دارد" : "ثنا ندارد");
}
```

نمونه‌ی `data`: `true`

### UnpaidCheque

تعداد و مبلغ چک‌های برگشتی (سطح ۲).

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `nationalCode` | `String` | بله | کد ملی | `0010007700` |

```java
ApiResult<UnpaidChequeService.UnpaidChequeData> r = UnpaidChequeService.post("0010007700");
if (r.success() && r.data() != null) {
    System.out.println("تعداد: " + r.data().count() + " - جمع مبلغ: " + r.data().sumAmount());
}
```

نمونه‌ی `data`: `{ "count": 0, "sumAmount": 250000000, "sumBouncedAmount": 250000000 }`

### UnpaidChequeLite

فقط تعداد چک‌های برگشتی.

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `nationalCode` | `String` | بله | کد ملی | `0010007700` |

```java
ApiResult<UnpaidChequeLiteService.UnpaidChequeLiteData> r = UnpaidChequeLiteService.post("0010007700");
if (r.success() && r.data() != null) {
    System.out.println("تعداد چک برگشتی: " + r.data().count());
}
```

نمونه‌ی `data`: `{ "count": 0 }`

### UnpaidChequePro

تعداد، مبلغ و لیست چک‌های برگشتی با اطلاعات شعبه (فقط شرکت‌ها و سازمان‌ها).

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `nationalCode` | `String` | بله | کد ملی | `0010007700` |

```java
ApiResult<UnpaidChequeProService.UnpaidChequeProData> r = UnpaidChequeProService.post("0010007700");
if (r.success() && r.data() != null && r.data().chequeList() != null) {
    for (var c : r.data().chequeList()) {
        System.out.println(c.chequeNumber() + " - " + c.amount() + " - " + c.dishonorReason());
    }
}
```

نمونه‌ی `data`: `{ "nationalCode": "0012345678", "legalId": "10101234567", "name": "رضا محمدی", "count": 0, "chequeList": [{ "accountNumber": "...", "amount": "250000000", "bouncedAmount": "250000000", "bankCode": "18", "branchCode": "00125", "branchDescription": "...", "dishonoringBranchName": "...", "dishonorReason": "...", "branchCodeBounced": "00151", "chequeDate": "14030120", "backDate": "14030122", "chequeID": "...", "chequeNumber": "0001234567" }] }`

### ChequeColor

وضعیت رنگی اعتبار صادرکننده‌ی چک.

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `nationalCode` | `String` | بله | کد ملی یا شناسه ملی | `0010007700` |
| `isCompany` | `boolean` | بله | حقوقی یا حقیقی (پیش‌فرض `false`) | `false` |

```java
ApiResult<ChequeColorService.ChequeColorData> r = ChequeColorService.post("0010007700");
if (r.success() && r.data() != null) {
    System.out.println(r.data().chequeColor() + " (" + r.data().chequeColorCode() + ")");
}
```

نمونه‌ی `data`: `{ "chequeColor": "سفید", "chequeColorCode": 1 }` — سفید=1 زرد=2 نارنجی=3 قهوه‌ای=4 قرمز=5

### ChequeInfo

جزئیات چک صیادی با شناسه‌ی چک.

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `chequeID` | `String` | بله | شناسه چک صیاد | `111110010007700` |

```java
ApiResult<ChequeInfoService.ChequeInfoData> r = ChequeInfoService.post("111110010007700");
if (r.success() && r.data() != null) {
    System.out.println(r.data().name() + " / " + r.data().iban() + " / " + r.data().chequeType());
}
```

نمونه‌ی `data`: `{ "iban": "IR820540102680020817909002", "issuedDate": "1403/01/15", "expirationDate": "1406/01/15", "serialNumber": "12345678", "seriesNumber": "987654", "chequeType": "BANS", "branchCode": "1026", "name": "علی محمدی" }`

### License

اعتبار مجوز شغلی (پروانه کسب) شخصی یا شرکتی.

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `trackingCode` | `String` | بله | کد پیگیری مجوز | `BL123456` |

```java
ApiResult<LicenseService.LicenseData> r = LicenseService.post("BL123456");
if (r.success() && r.data() != null) {
    System.out.println(r.data().title() + " - " + r.data().fullName() + " - انقضا: " + r.data().expireDate());
}
```

نمونه‌ی `data`: `{ "title": "خدمات نرم افزاری", "trackingCode": "BL123456", "isuuer": "اتاق اصناف", "fullName": "علی رضایی", "fatherName": "محمد", "nationalCode": "0010007700", "phone": "09120000000", "issueDate": "1402/01/01", "expireDate": "1402/01/01", "province": "تهران", "city": "تهران", "address": "", "postalCode": "" }`

### MedicalLicense

اعتبار پروانه‌ی پزشکی.

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `medicalCode` | `String` | بله | کد نظام پزشکی | `BL123456` |

مهلت پیش‌فرض: **۶۰ ثانیه** — پاسخ حاوی تصویر QR به‌صورت Base64 است و حجم بیشتری دارد.

```java
ApiResult<MedicalLicenseService.MedicalLicenseData> r = MedicalLicenseService.post("123456");
if (r.success() && r.data() != null && r.data().licenses() != null) {
    for (var l : r.data().licenses()) {
        System.out.println(l.licenseType() + " - فعال: " + l.isActive());
    }
}
```

نمونه‌ی `data`: `{ "firstName": "علی", "lastName": "محمدی", "medicalCode": "123456", "degree": "پزشک عمومی", "city": "تهران", "membershipType": "عضو اصلی", "licenses": [{ "licenseType": "مجوز فعالیت", "licenseCity": "تهران", "relatedDegree": "پزشک عمومی", "expireDate": "1404/12/29", "qrCodeBase64": "iVBORw0...", "isActive": false }] }`

### ActiveLoans

تسهیلات فعال، مانده‌ی بدهی و معوقات.

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `nationalCode` | `String` | بله | کد ملی یا شناسه ملی | `0010007700` |

```java
ApiResult<ActiveLoansService.ActiveLoansData> r = ActiveLoansService.post("0010007700");
if (r.success() && r.data() != null) {
    System.out.println("تعداد: " + r.data().count());
    if (r.data().info() != null) {
        System.out.println("مانده‌ی بدهی: " + r.data().info().debtTotalAmount());
    }
}
```

نمونه‌ی `data`: `{ "count": 3, "info": { "nationalCode": "0012345678", "name": "علی طهرانی", "totalAmount": 2500000000, "debtTotalAmount": 1450000000, "pastExpiredTotalAmount": 320000000, "deferredTotalAmount": 180000000, "suspiciousTotalAmount": 95000000, "dishonored": 120000000 } }`

### PassportStatus

اعتبار و وضعیت گذرنامه.

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `nationalCode` | `String` | بله | کد ملی | `0010007700` |
| `mobile` | `String` | بله | موبایل با فرمت 09120001111 | `09120000000` |

```java
ApiResult<PassportStatusService.PassportStatusData> r = PassportStatusService.post("0010007700", "09120000000");
if (r.success() && r.data() != null) {
    System.out.println("گذرنامه دارد: " + r.data().hasPassport() + " - وضعیت: " + r.data().passportStatus());
}
```

نمونه‌ی `data`: `{ "hasRequest": false, "requestStatus": "ثبت نشده", "requestDate": "1404/01/01", "postalTrackingCode": "PT123456789", "hasPassport": false, "passportNumber": "A12345678", "issueDate": "1404/01/15", "expirationDate": "1414/01/15", "passportStatus": "فعال", "personFound": true }`

### DrivingScore

نمرات منفی و تعداد خلافی گواهینامه.

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `nationalCode` | `String` | بله | کد ملی | `0010007700` |
| `mobile` | `String` | بله | شماره موبایل | `09120000000` |
| `licenseNumber` | `String` | بله | شماره گواهینامه | `20983905093` |

```java
ApiResult<DrivingScoreService.DrivingScoreData> r = DrivingScoreService.post("0010007700", "09120000000", "20983905093");
if (r.success() && r.data() != null) {
    System.out.println("نمره‌ی منفی: " + r.data().negativeScore() + " - تعداد خلافی: " + r.data().offenseCount());
}
```

نمونه‌ی `data`: `{ "licenseNumber": "9380904743", "negativeScore": 2, "offenseCount": 5, "rule": "-" }`

### DrivingLisense

اعتبار گواهینامه‌ی رانندگی (نسخه‌ی قدیم). نام سرویس و فیلدها دقیقاً با املای OpenAPI.

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `nationalCode` | `String` | بله | کد ملی یا شناسه ملی | `0010007700` |
| `mobile` | `String` | بله | موبایل با فرمت 09120001111 | `09120000000` |

```java
ApiResult<DrivingLisenseService.DrivingLisenseData> r = DrivingLisenseService.post("0010007700", "09120000000");
if (r.success() && r.data() != null && r.data().lisenses() != null) {
    for (var l : r.data().lisenses()) {
        System.out.println(l.title() + " - " + l.lisenseNumber() + " - " + l.rahvarStatus());
    }
}
```

نمونه‌ی `data`: `{ "lisenses": [{ "nationalCode": "0010007700", "firstName": "علی", "lastName": "رضایی", "title": "پايه سوم", "requestDate": "1404/01/01", "confirmDate": "1404/01/02", "printDate": "1404/01/03", "postalBarcode": "...", "rahvarStatus": "تحويل به پست", "lisenseNumber": "17687675", "validYears": "10" }] }`

### DrivingLicense

اعتبار گواهینامه‌ی رانندگی (نسخه‌ی جدید).

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `nationalCode` | `String` | بله | کد ملی یا شناسه ملی | `0010007700` |
| `mobile` | `String` | بله | موبایل با فرمت 09120001111 | `09120000000` |

```java
ApiResult<DrivingLicenseService.DrivingLicenseData> r = DrivingLicenseService.post("0010007700", "09120000000");
if (r.success() && r.data() != null && r.data().licenses() != null) {
    for (var l : r.data().licenses()) {
        System.out.println(l.licenseType() + " - " + l.licenseNumber() + " - " + l.licenseStatus());
    }
}
```

نمونه‌ی `data`: `{ "licenses": [{ "nationalCode": "0012345678", "firstName": "علی", "lastName": "رضایی", "licenseNumber": "9901234567", "licenseStatus": "تحويل به پست", "licenseType": "پایه سوم", "requestDate": "1404/01/01", "confirmDate": "1404/01/02", "issueDate": "1404/01/03", "printDate": "1404/01/03", "validityYears": "10", "postalBarcode": "..." }] }`

### MilitaryStatus

وضعیت نظام وظیفه با کد ملی و تاریخ تولد.

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `nationalCode` | `String` | بله | کد ملی شخص | `0012345678` |
| `birthDate` | `String` | بله | تاریخ تولد به فرمت yyyy/mm/dd | `1370/05/20` |

```java
ApiResult<MilitaryStatusService.MilitaryStatusData> r = MilitaryStatusService.post("0012345678", "1370/05/20");
if (r.success() && r.data() != null) {
    System.out.println(r.data().isAllowed() ? "مجاز" : "غیرمجاز");
}
```

نمونه‌ی `data`: `{ "isAllowed": false }`

### ActivePlates

فهرست پلاک‌های فعال یک فرد. `data` یک **لیست** است.

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `nationalCode` | `String` | بله | کد ملی صاحب خودرو | `0057684356` |
| `mobile` | `String` | بله | شماره موبایل صاحب خودرو | `09123456789` |

```java
ApiResult<List<ActivePlatesService.ActivePlate>> r = ActivePlatesService.post("0057684356", "09123456789");
if (r.success() && r.data() != null) {
    for (var p : r.data()) {
        System.out.println(p.plateNumber() + " - فک شده: " + p.revoked());
    }
}
```

نمونه‌ی `data`: `[{ "nationalCode": "0057684356", "plateNumber": "ایران 68 - 245 ج 12", "revoked": false, "revokedDate": "1401/1/1 13:23:40", "revokedDescription": "...", "serialNumber": "10100448779921" }]`

### PlateHistory

تاریخچه‌ی پلاک، مدل خودرو و تاریخ نصب و فک.

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `nationalCode` | `String` | بله | کد ملی | `0010007700` |
| `plateNumber` | `String` | بله | پلاک به فرمت «ایران 11 – 1111 ب 11» | `ایران 11 – 1111 ب 11` |

```java
ApiResult<PlateHistoryService.PlateHistoryData> r = PlateHistoryService.post("0010007700", "ایران 11 – 1111 ب 11");
if (r.success() && r.data() != null && r.data().plateHistory() != null) {
    for (var h : r.data().plateHistory()) {
        System.out.println(h.vehicleSystem() + " " + h.vehicleType() + " - نصب: " + h.installDate());
    }
}
```

نمونه‌ی `data`: `{ "plateHistory": [{ "vehicleSystem": "پژو", "vehicleType": "206 تیپ 5", "installDate": "1402/01/01", "detachDate": "1403/01/01", "vehicleModel": "1400" }], "description": "...", "serialNumber": "123456789" }`

### VehicleCard

اعتبار کارت خودرو و سند مالکیت. فرمت صحیح پلاک: `635ب11ایران20`

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `nationalCode` | `String` | بله | کد ملی | `0010007700` |
| `plateNumber` | `String` | بله | پلاک به فرمت «ایران 11 – 1111 ب 11» | `ایران 11 – 1111 ب 11` |

```java
ApiResult<VehicleCardService.VehicleCardData> r = VehicleCardService.post("0010007700", "ایران 11 – 1111 ب 11");
if (r.success() && r.data() != null && r.data().cardStatus() != null) {
    System.out.println("وضعیت کارت: " + r.data().cardStatus().description() + " - هوشمند: " + r.data().isSmart());
}
```

نمونه‌ی `data`: `{ "cardPostalBarcode": "1234567890", "cardStatus": { "id": 1, "description": "فعال" }, "cardIssuanceDate": "...", "cardPrintDate": "...", "isSmart": true, "cardType": { "id": 1, "description": "نوع A" }, "documentStatus": 1, "documentIssuanceDate": "...", "documentPrintDate": "...", "documentType": { "id": 1, "description": "نوع سند A" } }`

### VehicleInfo

شماره موتور، شاسی، VIN و مدل خودرو. پلاک را از چپ به راست وارد کنید (نمونه: `11188ب12`).

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `nationalCode` | `String` | بله | کد ملی | `0010007700` |
| `plateNumber` | `String` | بله | پلاک به فرمت «ایران 11 – 1111 ب 11» | `ایران 11 – 1111 ب 11` |

```java
ApiResult<VehicleInfoService.VehicleInfoData> r = VehicleInfoService.post("0010007700", "ایران 11 – 1111 ب 11");
if (r.success() && r.data() != null) {
    System.out.println(r.data().name() + " - مدل " + r.data().model() + " - VIN: " + r.data().vin());
}
```

نمونه‌ی `data`: `{ "name": "پژو 206", "engineNumber": "MHA882UJJAJOAQ", "chassisNumber": "N9JINJWJ2NXVAI31", "vin": "UK3939028JMJ3P202", "model": 1403 }`

### VehicleViolation

میزان خلافی‌های خودرو.

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `nationalCode` | `String` | بله | کد ملی | `0010007700` |
| `mobile` | `String` | بله | شماره موبایل | `09120001111` |
| `plateNumber` | `String` | بله | پلاک به فرمت «ایران 11 – 1111 ب 11» | `ایران 11 – 1111 ب 11` |

```java
ApiResult<VehicleViolationService.VehicleViolationData> r =
        VehicleViolationService.post("0010007700", "09120001111", "ایران 11 – 1111 ب 11");
if (r.success() && r.data() != null) {
    System.out.println("تعداد: " + r.data().count() + " - مبلغ کل: " + r.data().totalAmount());
}
```

نمونه‌ی `data`: `{ "violations": [{ "id": "A9F3C21B", "type": "توقف دوبله در معابر", "description": "الصاقی", "code": "2085", "price": 600000, "city": "تهران", "location": "...", "serial": "...", "dataValue": "", "barcode": "BC-784512369", "license": "552411188", "billId": "12345678", "paymentId": "987654321", "date": "1402/07/15 - 11:30", "dateEn": "...", "isPayable": true, "policemanCode": "POL-2215", "hasImage": false }], "totalAmount": 600000, "count": 1 }`

### NationalityStatus

اطلاعات و اعتبار کارت اتباع.

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `code` | `String` | بله | کد | `121302310622` |
| `codeType` | `int` | بله | کد شناسایی تبعه=1 فیدا=2 شناسه فراگیر ناجا=3 کد یکتا=4 | `2` |

```java
ApiResult<NationalityStatusService.NationalityStatusData> r = NationalityStatusService.post("121302310622", 2);
if (r.success() && r.data() != null) {
    System.out.println(r.data().firstName() + " " + r.data().lastName() + " - " + r.data().nationalityName());
}
```

نمونه‌ی `data`: `{ "id": 1, "uniqeCode": 12345678901234, "fidaCode": 987654321, "birthDate": "...", "birthDatePersian": "1370/01/01", "firstName": "علی", "lastName": "رضایی", "fatherName": "محمد", "grandFatherName": "حسین", "gender": 1, "provinceID": 10, "province": "تهران", "nationalityID": 1, "nationalityName": "افغانستان", "status": 1, "familyID": 1234567890, "exit": true, "identityCode": 1234567890, "relative": 0, "education": 0, "isActive": true, "deleteAt": "" }`

### WatterBill

وضعیت پرداخت و بدهی قبض آب. نام سرویس دقیقاً با املای OpenAPI.

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `billID` | `String` | بله | شناسه قبض | `1100151403410` |

```java
ApiResult<WatterBillService.WatterBillData> r = WatterBillService.post("1100151403410");
if (r.success() && r.data() != null) {
    System.out.println("مبلغ: " + r.data().amount() + " - شناسه پرداخت: " + r.data().payID());
}
```

نمونه‌ی `data`: `{ "amount": 150000, "billID": "1100151403410", "payID": "987654321", "date": "1404/01/01" }`

### WatterBillInfo

قبض آب به‌همراه مشخصات اشتراک.

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `billID` | `String` | بله | شناسه قبض | `1100151403410` |

```java
ApiResult<WatterBillInfoService.WatterBillInfoData> r = WatterBillInfoService.post("1100151403410");
if (r.success() && r.data() != null) {
    System.out.println("مبلغ: " + r.data().amount());
    if (r.data().info() != null) {
        System.out.println(r.data().info().ownerName() + " - " + r.data().info().address());
    }
}
```

نمونه‌ی `data`: `{ "info": { "ownerName": "...", "address": "...", "postalCode": "...", "usageType": "خانگی", "meterNumber": "987654", "fileNumber": "101", "city": "تهران", "capacity": 25, "previousReadDate": "1402/1/1", "currentReadDate": "1402/1/1", "currentConsumption": 150, "previousNumber": 1050, "currentNumber": 1150 }, "print": "...", "amount": 150000, "billID": "1100151403410", "payID": "987654321", "date": "1404/01/01" }`

### GasBill

وضعیت پرداخت و بدهی قبض گاز.

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `billID` | `String` | بله | شناسه قبض | `1100151403410` |

```java
ApiResult<GasBillService.GasBillData> r = GasBillService.post("1100151403410");
if (r.success() && r.data() != null) {
    System.out.println("مبلغ: " + r.data().amount() + " - شناسه پرداخت: " + r.data().payID());
}
```

نمونه‌ی `data`: `{ "amount": 150000, "billID": "1100151403410", "payID": "987654321", "date": "1404/01/01" }`

### GasBillInfo

قبض گاز به‌همراه مشخصات اشتراک.

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `billID` | `String` | بله | شناسه اشتراک | `1100151403410` |

```java
ApiResult<GasBillInfoService.GasBillInfoData> r = GasBillInfoService.post("1100151403410");
if (r.success() && r.data() != null && r.data().info() != null) {
    System.out.println(r.data().info().ownerName() + " - مصرف دوره: " + r.data().info().currentConsumption());
}
```

نمونه‌ی `data`: مانند `WatterBillInfo`

### PowerBill

وضعیت پرداخت و بدهی قبض برق.

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `billID` | `String` | بله | شناسه قبض | `1100151403410` |

```java
ApiResult<PowerBillService.PowerBillData> r = PowerBillService.post("1100151403410");
if (r.success() && r.data() != null) {
    System.out.println("مبلغ: " + r.data().amount() + " - شناسه پرداخت: " + r.data().payID());
}
```

نمونه‌ی `data`: `{ "amount": 150000, "billID": "1100151403410", "payID": "987654321", "date": "1404/01/01" }`

### PowerBillInfo

قبض برق به‌همراه مشخصات مشترک.

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `billID` | `String` | بله | شناسه قبض | `1100151403410` |

```java
ApiResult<PowerBillInfoService.PowerBillInfoData> r = PowerBillInfoService.post("1100151403410");
if (r.success() && r.data() != null && r.data().info() != null) {
    System.out.println(r.data().info().ownerName() + " - ظرفیت: " + r.data().info().capacity());
}
```

نمونه‌ی `data`: مانند `WatterBillInfo`

---

## ۷. سناریوهای پرکاربرد

الگوی ثابت همه‌ی سناریوها: **اعتبارسنجی ورودی → یک فراخوانی → بررسی `success()` → تفسیر `data()` → پیام مناسب**. پس از `success() == false` برنامه پیام را نمایش می‌دهد و **متوقف می‌شود**؛ هیچ فراخوانی خودکار دوم، هیچ fallback خودکار و هیچ تلاش مجدد.

### سناریوی ۱ — `data` از نوع Boolean: تطبیق موبایل و کد ملی (Shahkar)

```java
public static String verifyOwner(String nationalCode, String mobile) {
    // ۱) اعتبارسنجی ورودی؛ درخواست نامعتبر اعتبار حساب را مصرف می‌کند
    if (nationalCode == null || !nationalCode.matches("\\d{10}")) {
        return "کد ملی باید ۱۰ رقم باشد.";
    }
    if (mobile == null || !mobile.matches("09\\d{9}")) {
        return "شماره موبایل باید با 09 شروع شود و ۱۱ رقم باشد.";
    }

    // ۲) یک فراخوانی
    ApiResult<Boolean> result = ShahkarService.post(nationalCode, mobile);

    // ۳) شکست یعنی توقف
    if (!result.success()) {
        return "استعلام انجام نشد: " + result.message();
    }

    // ۴) تفسیر data مطابق OpenAPI (boolean)
    return Boolean.TRUE.equals(result.data())
            ? "شماره موبایل متعلق به این کد ملی است."
            : "شماره موبایل با کد ملی تطابق ندارد.";
}
```

### سناریوی ۲ — `data` عددی + مقدار با انقضا: ارسال کد یک‌بارمصرف پیامکی (SmsOTP) و اعلام گروهی (SendSms)

```java
private static final SecureRandom RANDOM = new SecureRandom();
// برای تست؛ در production از Redis یا Spring Cache با TTL استفاده کنید
private static final Map<String, long[]> OTP_STORE = new ConcurrentHashMap<>(); // mobile -> {code, expiresAtMillis}

public static String sendOtp(String mobile) {
    if (mobile == null || !mobile.matches("09\\d{9}")) {
        return "شماره موبایل نامعتبر است.";
    }
    long[] previous = OTP_STORE.get(mobile);
    if (previous != null && previous[1] - 90_000 > System.currentTimeMillis()) {
        return "کد قبلی هنوز معتبر است؛ کمی بعد دوباره تلاش کنید."; // محدودیت ارسال مجدد
    }
    int code = 100_000 + RANDOM.nextInt(900_000);                       // تولید سمت برنامه
    ApiResult<Boolean> result = SmsOTPService.post(String.valueOf(code), mobile);
    if (!result.success()) {
        return "ارسال کد انجام نشد: " + result.message();              // توقف، بدون تلاش مجدد
    }
    OTP_STORE.put(mobile, new long[] {code, System.currentTimeMillis() + 120_000}); // انقضا ۲ دقیقه
    return "کد ارسال شد.";                                             // هرگز خود کد را برنگردانید
}

public static boolean verifyOtp(String mobile, String userInput) {
    long[] saved = OTP_STORE.get(mobile);
    if (saved == null || System.currentTimeMillis() > saved[1]) {
        return false;                                                   // وجود ندارد یا منقضی شده
    }
    boolean ok = String.valueOf(saved[0]).equals(userInput);
    if (ok) {
        OTP_STORE.remove(mobile);                                       // حذف پس از مصرف
    }
    return ok;
}
```

نمونه‌ی `data` عددی در همین دسته: `SendSms` مقدار `Integer` برمی‌گرداند:

```java
ApiResult<Integer> sms = SendSmsService.post("سفارش شما ثبت شد.", List.of("09120001111"));
if (!sms.success()) {
    System.out.println("ارسال انجام نشد: " + sms.message());
    return;
}
System.out.println("نتیجه‌ی ارسال: " + sms.data());
```

هشدار: مقدار OTP را در پاسخ HTTP یا لاگ برنگردانید.

### سناریوی ۳ — `data` آبجکت: استعلام دارنده‌ی شبا پیش از تسویه (IbanInfo)

```java
public static String checkIbanBeforePayout(String iban) {
    // ۱) اعتبارسنجی ورودی
    if (iban == null || !iban.matches("IR\\d{24}")) {
        return "شبا باید با IR شروع شود و ۲۶ نویسه باشد.";
    }

    // ۲) یک فراخوانی
    ApiResult<IbanInfoService.IbanInfoData> result = IbanInfoService.post(iban);

    // ۳) شکست یعنی توقف
    if (!result.success()) {
        return "استعلام انجام نشد: " + result.message();
    }

    // ۴) تفسیر data آبجکت — بررسی null قبل از خواندن فیلدها
    IbanInfoService.IbanInfoData info = result.data();
    if (info == null) {
        return "اطلاعاتی برای این شبا برنگشت.";
    }
    if (!info.active()) {
        return "این شبا فعال نیست.";
    }
    return "دارنده: " + info.name() + " — بانک: " + info.bankName();
}
```

---

## ۸. تست بدون هزینه

سرویس `Echo` روی `https://s.api.ir/api/sandbox/echo` — بدون هزینه و بدون نیاز به اعتبار. برای بررسی صحت کلید و باز بودن مسیر شبکه. این مسیر در OpenAPI وجود دارد، بنابراین از کلاس تولیدشده‌ی [EchoService.java](src/main/java/ir/api/sdk/services/EchoService.java) استفاده می‌شود.

نمونه‌ی تست اتصال، مناسب health check در Spring Boot:

```java
import ir.api.sdk.ApiResult;
import ir.api.sdk.services.EchoService;
import org.springframework.boot.actuate.health.Health;
import org.springframework.boot.actuate.health.HealthIndicator;
import org.springframework.stereotype.Component;

@Component
public class ApiIrHealthIndicator implements HealthIndicator {

    @Override
    public Health health() {
        ApiResult<EchoService.EchoData> result = EchoService.post("health", 5);
        if (!result.success()) {
            return Health.down().withDetail("message", result.message()).withDetail("code", result.code()).build();
        }
        boolean tokenOk = result.data() != null && result.data().tokenStatus();
        return tokenOk ? Health.up().build() : Health.down().withDetail("message", "توکن نامعتبر است").build();
    }
}
```

بدون Spring هم همین فراخوانی کافی است:

```java
ApiResult<EchoService.EchoData> r = EchoService.post("سلام");
System.out.println(r.success() ? "اتصال و کلید درست است" : "مشکل: " + r.message() + " (code: " + r.code() + ")");
```

---

## ۹. مدیریت خطا

**قاعده‌ی تفسیر خروجی:** فقط `success()` را بررسی کنید. `success() == true` یعنی پاسخ پردازش شده و قابل استفاده است و `data()` نتیجه‌ی موردنظر را دارد. هر چیزی غیر از آن یعنی ناموفق؛ دلیل در `message()` و معادل عددی همان دلیل در `code()` است. مقدار `code()` (از جمله `0`) رسیدن یا نرسیدن درخواست به سرور را تعیین نمی‌کند.

- در OpenAPI جدول کدهای خطا تعریف نشده است؛ تنها قالب عمومی `success / code / message / data` وجود دارد.
- `code() == 401` یعنی مشکل کلید (تنظیم‌نشده، نامعتبر یا خارج از محدودیت IP).
- کد HTTP در این SDK وجود ندارد؛ همه‌ی پاسخ‌ها، حتی ۴۰۱، با همان قالب `ApiResult<T>` برمی‌گردند.

خطاهای رایج:

| نشانه | علت محتمل | راه‌حل |
|---|---|---|
| `code() == 401` | توکن تنظیم‌نشده یا نامعتبر | `APIIR_TOKEN` یا `ApiIrConfig.token` را بررسی کنید؛ کلید و محدودیت IP در `https://p.api.ir` |
| `message()` حاوی `ConnectException` یا `UnresolvedAddressException` | بسته بودن مسیر خروجی سرور به `s.api.ir` | فایروال / پراکسی خروجی سرور را باز کنید |
| `message()` حاوی `HttpTimeoutException` | مهلت پاسخ تمام شده | `timeoutSeconds` را در همان فراخوانی بیشتر کنید (بخش ۳) |
| `message()` حاوی `SSLHandshakeException` | JDK قدیمی یا گواهی ناشناخته | به‌روزرسانی JDK یا افزودن گواهی به `cacerts`؛ **نه** خاموش کردن `sslVerify` |
| `message()` برابر «درخواست ناموفق بود.» | سرویس ناموفق بوده و پیامی نداده | مقادیر ورودی و اعتبار حساب را در پنل بررسی کنید |

> **از حلقه‌ی بی‌نهایت بپرهیزید.** retry خودکار توصیه نمی‌شود، چون هر فراخوانی هزینه دارد. پس از خطا پیام را نمایش دهید و متوقف شوید؛ تلاش مجدد را به تصمیم کاربر یا یک فرآیند کنترل‌شده بسپارید.

---

## ۱۰. نکات امنیتی و عملیاتی

- **فقط سمت سرور**: SDK را در Spring Boot، Jakarta EE یا سرویس پس‌زمینه اجرا کنید و هرگز در برنامه‌ی توزیع‌شده به کاربر نهایی (Android، JavaFX/Swing) قرار ندهید؛ توکن از JAR یا APK قابل استخراج است.
- **توکن را در گیت یا `application.properties` عمومی نگذارید**؛ از متغیر محیطی `APIIR_TOKEN` یا Vault استفاده کنید.
- **پس از تحویل پروژه کلید را حذف کنید** و مالک پروژه کلید خودش را در `https://p.api.ir` بسازد.
- **قفل ضد ارسال دوباره روی فرم‌ها**: هر کلیک، یک فراخوانی و یک هزینه است.
- **ورودی کاربر را قبل از ارسال اعتبارسنجی کنید** (طول کد ملی، فرمت موبایل، فرمت شبا) تا اعتبار حساب بابت درخواست نامعتبر مصرف نشود.
- **متدها blocking هستند**: در محیط reactive (WebFlux) یا داخل event loop، آن‌ها را روی `Schedulers.boundedElastic()` یا یک `Executor` جدا اجرا کنید.
- **محدودیت IP** را برای هر کلید در پنل فعال کنید؛ IP سرور را با `MyIPService` به دست آورید.

---

## ۱۱. پشتیبانی و منابع

- پنل کاربری: `https://p.api.ir`
- نمونه‌کد سایر زبان‌ها: `https://s.api.ir/code`
- OpenAPI به‌روز: `https://s.api.ir/json`
- مستندات Postman: `https://documenter.getpostman.com/view/40733477/2sAYJ7gJsi`
- وضعیت و اپتایم سرویس‌ها: `https://status.api.ir/status/api-ir`
- ایمیل: `info@api.ir`
- تلفن: `90002244`
- وب‌سایت: `https://api.ir`

# Avengers Study Widget (Android Studio project)

این پروژه یک ویجت واقعی صفحه اصلی اندروید است؛ سه ردیف درس قابل تیک‌زدن دارد، بین ۹ روز جابه‌جا می‌شود و پیشرفت را در SharedPreferences نگه می‌دارد.

## ساخت و نصب
1. فایل ZIP را استخراج کنید.
2. پوشه `AvengersStudyWidget` را در Android Studio باز کنید.
3. اجازه دهید Gradle Sync انجام شود.
4. گوشی را با USB debugging وصل کنید و Run را بزنید، یا از Build > Build APK(s) خروجی بگیرید.
5. روی صفحه اصلی گوشی لمس طولانی کنید > Widgets > Avengers Study Widget و آن را اضافه کنید.

## نکته
- سورس پروژه است، نه APK آماده؛ این محیط ابزار Android SDK/Gradle برای ساخت و امضای APK ندارد.
- تاریخ‌ها بر اساس برنامه‌ای هستند که در گفتگو تعیین شد: ۲۹ آذر تا ۷ دی ۱۴۰۵.
- برای تغییر ظاهر یا برنامه، فایل Kotlin و XML قابل ویرایش‌اند.

## ساخت APK بدون نصب Android Studio (GitHub Actions)
1. وارد github.com شوید و یک حساب بسازید/وارد شوید.
2. یک مخزن جدید (New repository) بسازید؛ نام دلخواه، ترجیحاً Public.
3. فایل ZIP پروژه را روی گوشی استخراج کنید و محتویات پوشه `AvengersStudyWidget` را در مخزن بارگذاری کنید. پوشه `.github` هم باید بارگذاری شود.
4. در مخزن، زبانه Actions را باز کنید و گردش‌کار `Build Android Widget APK` را انتخاب کنید؛ روی Run workflow بزنید.
5. پس از پایان موفق، پایین صفحه اجرای workflow بخش Artifacts فایل `AvengersStudyWidget-debug` را دانلود کنید.
6. فایل APK داخل ZIP را روی گوشی استخراج و نصب کنید. سپس صفحه اصلی را لمس طولانی کنید > Widgets > Avengers Study Widget.

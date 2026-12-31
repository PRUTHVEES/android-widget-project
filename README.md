# Mumbai New Year 2027 Clock & Countdown — Android Widget

A native Android home-screen widget project designed for Vivo Android phones. It shows a Mumbai (Asia/Kolkata) live clock, local date, days remaining, and a seconds-ticking countdown to **1 January 2027 at 00:00:00 IST**.

## Build the APK

1. Install **Android Studio** on a Windows, macOS, or Linux computer.
2. Open this folder (`MumbaiNewYearWidget`) in Android Studio.
3. Allow Gradle sync and install the Android SDK Platform 35 if prompted.
4. Choose **Build → Build Bundle(s) / APK(s) → Build APK(s)**.
5. Android Studio creates the APK under `app/build/outputs/apk/debug/app-debug.apk`.
6. Transfer the APK to your Vivo phone, allow installation from that source if Android asks, and install it.

## Add the widget on Vivo

1. Long-press an empty area on the home screen.
2. Open **Widgets** (on some Funtouch OS versions: swipe up / tap Widgets).
3. Find **Mumbai New Year Clock & Countdown**.
4. Drag the widget onto the home screen and resize if desired.

## Notes

- Time is taken from the phone's system clock and displayed in the `Asia/Kolkata` time zone.
- Android's Chronometer updates the countdown seconds locally; a battery-friendly inexact alarm refreshes the day/hour remainder approximately once per minute.
- The widget is a home-screen widget, not a lock-screen widget. Exact menu wording varies by Vivo/Funtouch OS version.
- If the widget pauses after aggressive battery management, allow background activity for the app in Vivo battery settings.
- Project uses Android Gradle Plugin 8.7.3, Kotlin 2.0.21, compile SDK 35, and minimum Android 7.0 (API 24).
"# android-widget-project" 
# android-widget-project
"# android-widget-project" 

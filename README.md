# LexiGate

An offline Android vocabulary gate based on Lesson 1 of *504 Absolutely Essential Words*.
The app requests no internet permission.

## Build

- GitHub: push to `main` or run **Build APK** from the Actions tab, then download `lexigate-apk`.
- Local: install JDK 17, the Android SDK (API 34) and Gradle 8.9, then run
  `gradle wrapper --gradle-version 8.9` once and `./gradlew assembleDebug`.
  The first build needs internet to download build tools.

## Enable the gate

1. Install the APK and open LexiGate.
2. Tap the accessibility settings button and enable LexiGate.
3. On Android 13+, if the switch is blocked, open the app info page,
   use the menu to allow restricted settings, then try again.

The quiz appears when you switch to an app, at most once every 5 minutes.
It can always be closed. Settings, the default dialer and common clock apps are skipped.

## Add words

Add entries to `WordRepository.kt`.

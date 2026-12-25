# Dynamic Deep Linking for Android

A Kotlin Android sample exploring generated deep-link configuration through Gradle. The app module defines `preLaunch` and `postLaunch` product flavors and builds manifest placeholders from URL, locale, and link configuration values.

## Tech stack

- Kotlin
- Android Gradle Plugin
- Jetpack Compose and Material 3
- Gradle-based deep-link configuration

## Run locally

1. Install Android Studio, an Android SDK, and JDK 17.
2. Clone the repository:
   ```bash
   git clone https://github.com/nrjaby/DynamicDeepLinking.git
   ```
3. Open the project in Android Studio and sync Gradle.
4. Select the desired `preLaunch` or `postLaunch` build variant in the Build Variants panel.
5. Run the app on an emulator or Android device (API 26+).

Build all variants from the command line with:

```bash
./gradlew assemble
```

## Configuration

The app module uses minimum SDK 26, compile/target SDK 35, and Java/Kotlin JVM target 17. Deep-link data is assembled by `app/deeplink_config.gradle` and `app/urls.gradle`; review those files before changing URL or locale inputs.

## Project status

This repository is a focused implementation sample. Verify the configured URL set and test each generated variant on-device before using the configuration in another application.

## License

No repository license is currently declared. Contact the repository owner before redistributing this project.

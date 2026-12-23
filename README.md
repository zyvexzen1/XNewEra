# X NEW ERA

**Android Gaming & Device Toolkit by ZYVEX**

## Included in the current build

- Dark dashboard with tool categories for gaming, media, overlay, display, network, system, and modules.
- Device status page reads Android version/build, model, battery percentage, RAM, and internal storage using Android APIs.
- Reseller APK page shares/copies the official GitHub Actions distribution page.
- Game and module catalog with explicit capability notes.

## Important limitations

The reseller page currently distributes the official download link only. It does not provide reseller accounts, referral tracking, commissions, payments, or download analytics; those require a secure backend and database.

Many catalog items remain planned or require additional implementation and permissions: local music playback, Dynamic Island/notification listener, floating overlays, cross-app FPS, crosshair, live ping/jitter, touch testing, gyroscope readings, resolution/DPI changes, module installation, Shizuku/ADB, and Focus/DND. The app must report unavailable functionality honestly rather than simulate success.

Android restricts system operations. FPS readings, overlays, resolution changes, bypass charging, protected Android/data access, and module installation depend on Android version, OEM implementation, permissions, Shizuku/ADB, or root. The app cannot promise higher FPS, lower ping, or lower device temperature. ZIP modules must not automatically execute arbitrary scripts.

## Tech stack

- Kotlin
- Jetpack Compose / Material 3
- Android Gradle Plugin 8.7.3
- Kotlin 2.0.21
- JDK 17

## Build

GitHub Actions builds a debug APK on pushes to main and manual workflow dispatch. Debug builds are for testing and are not Play Store releases.

## Target device

OPPO A5x CPH2725 is one intended test device. Other Android devices require compatibility testing.

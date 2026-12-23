# X NEW ERA

**Android Gaming & Device Toolkit by ZYVEX**

X New Era is an Android project for gaming utilities, device monitoring, media playback, display tools, floating controls, and ZIP module management.

## Main modules

- X Music Player — local audio playback and media controls (implementation in progress).
- Dynamic Island-style media and notification panel.
- Floating Windows and quick-access panel.
- Gaming — game profiles, FPS monitor, visual crosshair, and booster profiles.
- Display — resolution/DPI workflow, multitouch test, and gyroscope tools.
- System — battery, device information, temperature, network, and Focus Mode.
- X Module Store — ZIP module catalog and manager (compatibility and safety checks required).
- Shizuku / ADB integration (permission and device support required).
- FREE and XVIP tiers are planned; secure licensing and payment backend are not implemented.

**X AI Assistant is intentionally excluded. No AI API key is required.**

## Platform limits

Android restricts some system operations. FPS readings, overlays, resolution changes, bypass charging, background playback, protected Android/data access, and module installation depend on Android version, OEM implementation, permissions, Shizuku/ADB, or root. The app cannot promise higher FPS, lower ping, or lower device temperature. Unsupported functions must report unavailable instead of displaying fake success.

ZIP modules must be inspected and compatibility-checked. Importing a ZIP must not automatically execute arbitrary scripts.

## Tech stack

- Kotlin
- Jetpack Compose / Material 3
- Android Gradle Plugin 8.7.3
- Kotlin 2.0.21
- JDK 17

## Build

Open in Android Studio, install Android SDK Platform 35, sync Gradle, then run the `app` configuration. GitHub Actions is configured to build a debug APK on pushes and manual runs.

## Development status

**Early development.** The current source includes a navigable dashboard and feature catalog. Most device-level tools are UI foundations and are not yet fully implemented or device-tested. A successful build is not the same as every listed feature being functional.

## Target device

OPPO A5x CPH2725 is one intended test device. Other Android devices require compatibility testing.

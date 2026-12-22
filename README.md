# X NEW ERA

**Android Game Booster & Device Optimization Toolkit**

X NEW ERA is an Android app project focused on gaming tools, device monitoring, system-control integrations, and a dedicated ZIP module manager.

## Feature roadmap

### Recently requested features
1. **Floating Crosshair** — customizable on-screen reticle overlay for supported games and apps; permission-based and intended as a visual accessibility/customization tool.
2. **ROG Gaming Dashboard** — an XNE gaming control panel with game profiles, performance information, shortcuts, and device monitoring. It is not ASUS ROG software.
3. **Dynamic Island-style Bar** — a configurable notification/status capsule for supported live activities and media information.
4. **Floating Apps / Mini Windows** — launch supported tools in movable overlay windows, subject to Android overlay and background restrictions.
5. **Link File Downloader** — accept a direct download URL (including supported MediaFire links), show file name/type/size when available, download with progress, and let the user choose a destination using Android's system file picker. Android may restrict direct writes to protected app folders such as `/storage/emulated/0/Android/data/com.dts.freefiremax/`; no bypass or game-data modification is promised.

### Diagnostic and utility features
1. **Diagnostic Center** — device checks, issue summaries, and troubleshooting guidance.
2. **FPS Counter Overlay** — optional in-game FPS display, subject to Android compatibility and overlay permissions.
3. **App Manager** — inspect installed apps and app information; actions depend on Android permissions.
4. **Storage Analyzer** — show storage usage and help identify large files/categories.
5. **Game Profile Manager** — per-game settings profiles and launch shortcuts.
6. **Battery Monitor** — battery level, temperature, charging state, and available usage information.
7. **Update Center** — check app and module versions and show release notes.
8. **Module Store** — browse, inspect, and install compatible XNE ZIP modules.

### Existing roadmap
- Game Launcher and One-Tap Boost dashboard
- Auto Game Mode and gyroscope monitor
- RAM, temperature, and network monitoring
- Resolution and DPI controls with reset/restore workflow
- Touch tools, multitouch information, pointer and crosshair overlays
- Command console with command history and safe-mode explanations
- Shizuku API and ADB integration
- X NEW ERA Module Engine for ZIP modules
- X NEW ERA Intelligence for feature explanations and troubleshooting
- Free and Premium tiers (requires a secure licensing service)

## Module package layout

```text
XNE-MODULE.zip
├── module.json
├── icon.png
├── README.md
├── scripts/
├── configs/
└── assets/
```

Imported modules must be inspected before installation. Importing a ZIP must not automatically execute its scripts. Module Store entries should be verified and compatibility-checked before installation.

## Tech stack

- Kotlin
- Jetpack Compose
- Android Gradle Plugin
- Android SDK

## Build

1. Open this repository in Android Studio.
2. Use JDK 17.
3. Install Android SDK Platform 35.
4. Sync Gradle and run the `app` configuration.

## Development status

**Early development — UI foundation / feature roadmap.**

The current app source contains a starter dashboard and feature cards. These features are roadmap items, not fully working tools yet. Overlays, floating windows, notification integrations, download handling, system file access, Shizuku/ADB, real-time FPS sampling, app-management actions, detailed storage scanning, live game profiles, battery history, update delivery, module catalog/backend, system setting changes, module installation, licensing, and AI backend need implementation and device testing. Android permission and platform restrictions apply. Protected directories such as Android/data may not be writable through ordinary file access. The app does not grant root access, bypass Android restrictions, modify game data, or guarantee higher FPS.

## Target device

OPPO A5x CPH2725 is one intended test device. Compatibility with Android 17 and other devices still needs testing.

## License

No open-source license has been selected yet.

# X NEW ERA

**Android Game Booster & Device Optimization Toolkit**

X NEW ERA is an Android app project focused on gaming tools, device monitoring, system-control integrations, and a dedicated ZIP module manager.

## Planned features

- Game Launcher and One-Tap Boost dashboard
- RAM, battery, temperature, network, and FPS monitoring
- Auto Game Mode and gyroscope monitor
- Resolution and DPI controls with reset/restore workflow
- Touch tools, multitouch information, pointer and crosshair overlays
- Command console with command history and safe-mode explanations
- Shizuku API and ADB integration
- X NEW ERA Module Engine for ZIP modules
- X NEW ERA Intelligence for feature explanations and troubleshooting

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

Imported modules must be inspected before installation. Importing a ZIP must not automatically execute its scripts.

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

**Early development — starter UI only.**

The current source is a UI foundation. Shizuku/ADB connections, real-time FPS sampling, system setting changes, overlays, module installation, license services, and AI backend are not implemented yet. These require separate development, device testing, and appropriate permissions. The app does not grant root access.

## Target device

OPPO A5x CPH2725 is one intended test device. Compatibility with Android 17 and other devices still needs testing.

## License

No open-source license has been selected yet.

# X NEW ERA

**Android gaming & device toolkit by ZYVEX**

X New Era combines device information, local media tools, game-profile preferences, permission shortcuts, and Shizuku-based read-only diagnostics.

## Current Android app

- Device summary: Android version, model, RAM, battery percentage, and internal storage.
- Permission center: overlay permission, notification-listener permission, and Do Not Disturb access.
- Shizuku status and permission request, with a limited set of read-only diagnostic commands.
- Local audio picker and in-app playback.
- TCP connection-time check to Cloudflare (not an in-game ICMP ping).
- Basic touch test and live gyroscope readings when the sensor exists.
- X Module Manager: imports ZIP packages containing a `module.json` manifest, lists/enables/disables/removes installed packages, and applies a strict allowlist of animation settings through Shizuku without reboot. It does not execute scripts or modify system partitions.
- Game preference profiles are currently saved only in the current screen session.

## Honest feature status

The app does not claim to boost FPS, reduce ping, cool the phone, or change game graphics automatically. Android/OEM restrictions determine which system operations are available.

The following are not yet implemented as complete features: a persistent floating-window/Dynamic Island overlay, background media notification controls, cross-app FPS readings, automatic game profile application, arbitrary Magisk-compatible module installation, and a reseller account/payment system. Permission access alone does not implement those features.

Shizuku diagnostics are intentionally restricted to read-only device information. The app is not root and does not bypass Android security restrictions.

## Admin panel

The admin panel is in `admin/index.html`. It supports PIN login, activation-code generation, Premium-code generation, code listing, status filtering, search, CSV export, and code revocation. Code values are shown once at creation; the database stores their hashes.

The Edge Function is `xne-admin` in the linked Supabase project. It uses server-side PIN hash verification and a per-IP lockout after repeated failed attempts.

## Publish the admin website

1. Open **Settings → Pages** in the GitHub repository.
2. Under **Build and deployment**, choose **Deploy from a branch**.
3. Select branch **gh-pages** and folder **/(root)**, then save.
4. The GitHub Actions workflow publishes the `admin/` directory to `gh-pages` whenever the admin files change.

The admin URL is `https://zyvexzen1.github.io/XNewEra/` after GitHub Pages is enabled and the first deployment succeeds.

## Build Android APK

GitHub Actions builds a debug APK from `main`. Open the **Build X New Era APK** workflow, select a successful run, and download the `X-New-Era-debug` artifact. Debug APKs are for testing, not Play Store releases.

## Tech stack

- Kotlin, Jetpack Compose, Material 3
- Android Gradle Plugin 8.7.3
- Kotlin 2.0.21
- JDK 17
- Supabase Edge Functions and PostgreSQL for admin code management

## Target device

OPPO A5x CPH2725 is one intended test device. Other Android devices require compatibility testing.


## XNE module package format

A supported ZIP contains a `module.json` file at its root. Example:

```json
{
  "id": "example.animations",
  "name": "Example Animations",
  "version": "1.0",
  "description": "Animation scale preset",
  "actions": [
    {
      "type": "setting",
      "namespace": "system",
      "key": "window_animation_scale",
      "value": "0.5"
    }
  ]
}
```

The current installer accepts only the three Android animation-scale keys (`window_animation_scale`, `transition_animation_scale`, `animator_duration_scale`) and values `0`, `0.5`, `1`, or `1.0`. It stores the manifest in app-private storage and never executes ZIP contents. Applying a module requires Shizuku to be running and X New Era to have permission. This is a limited no-reboot settings module system, not a root or Magisk replacement.

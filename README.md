# QR Code App

A native Android app for scanning QR codes and supported barcodes, keeping a local scan history, and creating shareable QR codes.

## Features

- Scan codes with the camera or select an image from your device.
- Scan multiple codes in batch mode.
- Review saved scans in the on-device history.
- Create QR codes for text, links, contacts, email, SMS, and Wi-Fi details.
- Customize QR foreground and background colors.
- Save generated QR images or share them with another app.
- Use the app in light or dark mode.

The current interface is English-only. Android may use the system default for formatting dates and other platform content.

## Screenshots

| Scan | History (no saved scans yet) | Create |
| --- | --- | --- |
| ![Scan screen](images/scan%20page.png) | ![History screen with no saved scans](images/history%20page.png) | ![Create screen](images/create%20page.png) |

| QR color picker | Preferences |
| --- | --- |
| ![QR color picker](images/qr%20colour%20page.png) | ![Preferences](images/settings%20page.png) |

## Build and run

1. Open the project in Android Studio.
2. Use JDK 17 for Gradle and install Android SDK Platform 35 if prompted.
3. Sync Gradle, select a build variant, and run it on a device or emulator running Android 6.0 (API 23) or newer.

Build the General debug version from a terminal:

```sh
./gradlew assembleGeneralDebug
```

Other available product flavors are `play` and `foss`. APKs are written under `app/build/outputs/apk/<flavor>/debug/`.

## Project details

- Language: Java
- Architecture: MVVM with presentation, domain, and data packages
- Minimum Android version: Android 6.0 (API 23)
- Compile SDK: 35
- Target SDK: 33
- Application ID: `com.sunilvshetty.qrcodeapp`
- Android Gradle Plugin: 8.6.1
- Gradle: 8.7

## Privacy

Camera frames and selected images are used to scan codes. Scan history is stored on the device. Sharing a code or using an action from scan results hands the selected content to the Android app you choose.


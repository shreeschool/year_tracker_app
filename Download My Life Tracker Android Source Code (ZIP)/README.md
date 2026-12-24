# My Life Tracker | Android

An Android WebView wrapper for the offline tracker. It supports reusable **Social and Personal** category check-ins with dated descriptions, **Quarterly Projects** with notes and progress, an interactive calendar and graphical **weekly/monthly/quarterly** summaries.

## Make an APK with GitHub
1. Create a blank GitHub repository, e.g. `my-life-tracker`.
2. Extract this ZIP, then upload **its contents** (including the hidden `.github` folder) to the repository's `main` branch.
3. Open `Actions` > `Build Android APK` and open the workflow run. You can also select **Run workflow**.
4. If the build succeeds, download the `my-life-tracker-debug-apk` artifact. Unzip it to find `app-debug.apk`.
5. Install that APK on your Android phone. This is a debug APK, not a Play Store release.

## How to edit and version
- `app/src/main/assets/index.html`: tracker UI and JavaScript behavior.
- `app/src/main/java/com/example/lifetracker/MainActivity.java`: the Android shell, WebView and Android backup picker.
- `app/build.gradle`: increment `versionCode` and update `versionName` for each release.
- `.github/workflows/build-apk.yml`: builds a debug APK after each push to `main`.

You can also open the project in Android Studio to build or debug it. The code has not been compiled or exercised on a device in this execution environment.

## Important about data
- Data is stored **locally in the Android app's WebView**, not in GitHub and not in cloud storage.
- Your previous downloaded HTML version has separate storage. Export a JSON backup from V3/V4, then use **Restore** in this app.
- Debug builds from GitHub may have **different debug signing certificates**, preventing in-place updates. Back up before reinstalling. For reliable updates, sign release APKs with one stable private key and never commit that key to GitHub.
- **Do not commit private journal entries or backup JSON files to a public repository.**

## Not included
Login, account sync, monetary metrics, notifications, Play Store signing.

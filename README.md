# My Life Tracker | Android

An Android WebView wrapper for the offline tracker. It supports reusable **Social and Personal** category check-ins with a separate description for each activity and photo, audio, or video attachments, **Quarterly Projects** with notes and progress, an interactive calendar and graphical **weekly/monthly/quarterly** summaries. JSON backups include activity media.

## Use on the web or your phone
1. In GitHub, open `Settings` > `Pages` and select **GitHub Actions** as the build and deployment source.
2. Push to `main`, or run **Actions** > **Deploy GitHub Pages**. Open the published URL shown by the successful workflow.
3. On Android Chrome, open the published site and use the browser menu > **Install app** or **Add to Home screen**. On iPhone, open it in Safari, tap **Share**, then **Add to Home Screen**.

The website is designed to reflow on small screens and keeps a cached copy for offline launches after the first visit. Your tracker data stays in that browser's local storage, with media files stored in IndexedDB, and does not sync to the Android app or other devices. Back up your data before clearing browser storage.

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

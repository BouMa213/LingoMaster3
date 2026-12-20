# Lingo Master 3 — Android starter + cloud APK build

This project contains the first MVP of Lingo Master 3 and a GitHub Actions workflow that builds a debug APK in the cloud.

## Build the APK without a computer (using your Android phone)

1. Download and extract this ZIP on your phone.
2. Open https://github.com in Chrome and sign in or create a free account.
3. Create a new repository named `LingoMaster3`. Set it to **Public** (or Private if you prefer; Actions minutes/availability depend on your account).
4. In the repository, choose **Add file → Upload files**.
5. Upload the *contents* of the extracted `LingoMaster3` folder, including the hidden `.github` folder. If the phone file picker hides `.github`, use GitHub's web upload from a browser with desktop-site mode, or upload the folder using the GitHub mobile app/browser.
6. Commit the files to the `main` branch.
7. Open the repository's **Actions** tab. Select **Build Lingo Master 3 APK**, then **Run workflow** if it has not started automatically.
8. Wait for the workflow to finish successfully. Open that run, scroll to **Artifacts**, and download `LingoMaster3-debug-apk`.
9. Extract the downloaded artifact ZIP. It contains `app-debug.apk`. Tap it to install. Android may ask you to allow Chrome or Files to install unknown apps; only allow this for the app you intentionally downloaded.

## What's in this MVP

- Arabic, French and English learning tracks.
- UI language switcher (Arabic/French/English).
- Starter grammar lessons, mini quiz, mini dictionary and progress counter.
- Basic lessons are bundled locally and can be viewed offline.

## Limitations

This is an early MVP, not a complete language course. Online lesson delivery, audio pronunciation, speech recognition, full dictionary, account sync, persistent progress and downloadable lesson packs are not implemented yet. The quiz is a starter sample. The app is free and contains no ads in this source version.

The generated APK is a **debug APK**, suitable for testing. A Play Store release needs a signed release build and additional testing.

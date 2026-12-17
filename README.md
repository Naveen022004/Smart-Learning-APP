# Smart Learning Android App

A starter Android learning application built with **Java, XML layouts, AndroidX and Material Components**. It includes a local demo sign-in, searchable sample course catalogue, saved courses and locally persisted course-completion progress.

> **Project status:** This is an actively developed starter app. The sign-in is a local demonstration only (not secure server authentication). Course content is sample content; there is no remote course backend, video hosting, cloud sync or AI assistant integration yet.

## Features currently implemented

- Splash routing based on a locally stored demo session.
- Demo sign-in with name and email validation.
- Search courses by title or category.
- Open a course information dialog.
- Save and unsave courses using local preferences.
- Mark a course complete and persist progress locally.
- Sign out and return to the sign-in screen.

## Technology

- Java 17
- Android XML Views
- Android Gradle Plugin 8.7.3
- Gradle 8.9
- compileSdk 35 / targetSdk 35 / minSdk 23
- AndroidX AppCompat, RecyclerView and Material Components
- SharedPreferences for lightweight local demo state
- JUnit 4 for unit tests
- GitHub Actions for build, test and lint automation

## Project structure

```text
Smart-Learning-APP/
├── .github/workflows/android-ci.yml
├── app/
│   ├── build.gradle
│   ├── proguard-rules.pro
│   └── src/
│       ├── main/
│       │   ├── AndroidManifest.xml
│       │   ├── java/com/example/smartlearning/
│       │   └── res/
│       │       ├── layout/
│       │       └── values/
│       └── test/java/com/example/smartlearning/
├── build.gradle
├── gradle.properties
└── settings.gradle
```

## Open in Android Studio

1. Clone this repository.
2. Open the repository root (the folder containing `settings.gradle`) in Android Studio.
3. Use JDK 17 when prompted.
4. Allow Gradle to sync and install Android SDK Platform 35 if Android Studio requests it.
5. Select an API 23+ emulator or connected Android device.
6. Run the `app` configuration.

The repository uses the Gradle distribution configured in GitHub Actions. If Android Studio asks to generate or configure a Gradle wrapper, use Gradle 8.9.

## Build from a terminal

With Gradle 8.9 installed and Android SDK configured:

```bash
gradle assembleDebug
gradle testDebugUnitTest
gradle lintDebug
gradle bundleRelease
```

The debug APK is generated under `app/build/outputs/apk/debug/`. The release AAB is generated under `app/build/outputs/bundle/release/`. A release signing configuration is not included; configure signing securely before publishing to Google Play.

## CI

GitHub Actions runs on pushes to the rebuild branch and pull requests to `main`. It builds the debug APK, runs unit tests and lint, builds the release bundle, and uploads generated APK/AAB artifacts when successful.

## Important limitations and next steps

- Replace demo sign-in with Firebase Authentication or a secure backend before handling real accounts.
- Move course catalogue and lesson content into a repository/data layer backed by Room and/or an API.
- Add actual lesson screens, video playback, quizzes and assessment history.
- Add robust UI/instrumentation tests and verify behavior on multiple screen sizes.
- Add an AI assistant only after choosing a provider and storing API credentials securely on a backend. Never commit API keys.
- Add real screenshots and a demo video after testing on a device.

## License

No license has been selected yet. Add a license file before accepting external contributions.

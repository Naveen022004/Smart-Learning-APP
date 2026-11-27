# Smart Learning — Android Learning Dashboard

Smart Learning is an Android application concept built with Java and native XML layouts. The project presents a learning dashboard with course categories, featured learning content, and a splash-to-home navigation flow.

## Features

- Splash screen with a timed transition to the main activity.
- Learning dashboard for browsing course categories.
- Example categories include Programming, AI/ML, and UI/UX.
- Dashboard UI elements for featured content and learning progress.

> Progress indicators and course content should be understood as interface features unless connected to a real course or progress backend.

## Screenshots

Add genuine emulator screenshots under `docs/screenshots/` when available. Suggested captures:

- Splash screen
- Main learning dashboard
- Course category or featured course view

## Technology

- Java
- Android XML Views
- AppCompat and ConstraintLayout
- Material Design Components
- Minimum SDK 24
- Compile / Target SDK 33
- Java 8 compatibility
- Gradle 7.4.2 (as documented in the project configuration)

## Project Structure

```text
app/src/main/
├── AndroidManifest.xml
├── java/com/example/smartlearning/
│   ├── SplashActivity.java
│   └── MainActivity.java
└── res/
    ├── layout/
    │   ├── activity_splash.xml
    │   └── activity_main.xml
    └── values/
        ├── colors.xml
        ├── strings.xml
        └── themes.xml
```

## Requirements

- Android Studio (a recent version is recommended).
- A compatible JDK configured in Android Studio.
- Android SDK Platform 33 or a compatible installed SDK.
- Android emulator or physical device running API 24 or later.

## Run Locally

1. Clone this repository:

   ```bash
   git clone https://github.com/Naveen022004/Smart-Learning-APP.git
   cd Smart-Learning-APP
   ```

2. Open the project folder in Android Studio.
3. Wait for Gradle sync and resolve any SDK prompts.
4. Select the app configuration and run it on an emulator or connected Android device.

## Demo

- **Source code:** [Smart-Learning-APP on GitHub](https://github.com/Naveen022004/Smart-Learning-APP)
- **Interactive demo:** Run the app in Android Studio on an emulator or Android device.
- **Play Store / hosted demo:** No public listing is currently documented.

## Possible Enhancements

- Connect course cards to real course detail screens.
- Persist learner progress.
- Add search, filtering, and bookmarks.
- Improve accessibility and add UI tests.

## Author

**Naveen Sindhu** · [GitHub](https://github.com/Naveen022004)

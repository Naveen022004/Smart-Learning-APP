# Smart Learning Android App

A small Android learning-dashboard project built with **Java** and **XML-based Android Views**. The committed source snapshot contains a splash activity, a main activity, an Android manifest, basic theme/color/string resources, and Gradle configuration snippets.

> **Repository status:** this repository currently contains only a partial Android project. The layout XML files referenced by the activities, the standard Gradle project files, and the usual `app/src/main/` directory structure are not present in the committed tree. As a result, the repository is useful as a source-code snapshot, but it is **not currently a complete, directly buildable Android Studio project**.

## What is included

- **Splash screen activity:** `SplashActivity` displays `activity_splash`, waits three seconds, then opens `MainActivity`.
- **Main activity:** `MainActivity` loads the dashboard layout resource `activity_main`.
- **Learning dashboard labels:** string resources define course categories and sample labels such as Programming, AI / ML, Design, Android Development, Machine Learning, Java, Python, and UI/UX.
- **Theme resources:** an AppCompat light theme with a blue primary color and supporting palette.

The repository does not currently include course data, a backend, user accounts, progress persistence, or working course-navigation logic. Text such as “75% Completed” is a sample UI string, not evidence of tracked learner progress.

## Technology stack

| Component | Version / detail in committed configuration |
|---|---|
| Language | Java |
| UI | Android XML Views |
| Android Gradle Plugin | 7.4.2 |
| Compile SDK | 33 |
| Target SDK | 33 |
| Minimum SDK | 24 |
| Java compatibility | Java 8 |
| AppCompat | 1.6.1 |
| Material Components | 1.9.0 |
| ConstraintLayout | 2.1.4 |
| CardView | 1.0.0 |
| Unit tests | JUnit 4.13.2 (dependency declared) |
| Instrumentation tests | AndroidX Test / Espresso dependencies declared |

## Repository structure

The files are currently stored at the repository root rather than in a standard Android module structure:

```text
Smart-Learning-APP/
├── AndroidManifest.xml
├── MainActivity.java
├── SplashActivity.java
├── Buildgradle(Mobile app)
├── buildgrale(project smart learning app)
├── Colors.xml
├── strings.xml
├── themes.xml
└── README.md
```

The two Gradle snippets are not named as standard Gradle build files. The repository also does not currently contain `settings.gradle`, a Gradle wrapper, a conventional `app/build.gradle`, or the referenced `res/layout/activity_main.xml` and `res/layout/activity_splash.xml` files.

## Running the project

### Current limitation

A direct **Clone → Open → Run** workflow is not available from the committed files as they stand. In particular:

1. Create or restore a standard Android Studio project/module structure.
2. Move the manifest, Java classes, and resource XML files into the appropriate `app/src/main/` locations.
3. Add the missing `activity_main.xml` and `activity_splash.xml` layouts (or update the activities to use layouts that exist).
4. Rename and adapt the Gradle snippets to standard project/module Gradle files, and add the required `settings.gradle` and Gradle wrapper.
5. Sync Gradle, install the configured Android SDK, and run on an API 24+ emulator or device.

### Source checkout

```bash
git clone https://github.com/Naveen022004/Smart-Learning-APP.git
cd Smart-Learning-APP
```

After restoring the missing Android project files described above, open the project in Android Studio and run the app configuration.

## Screenshots and demo

- **Source code:** [GitHub repository](https://github.com/Naveen022004/Smart-Learning-APP)
- **Screenshots:** No screenshot files are currently committed in this repository.
- **Live / Play Store demo:** No public demo or Play Store listing is documented.

## Potential next improvements

- Commit the complete Android Studio project structure and Gradle wrapper.
- Add the missing splash and dashboard layout XML files.
- Implement functional course selection, course detail screens, and search.
- Replace sample progress text with learner progress backed by stored data.
- Add accessibility descriptions, UI tests, and genuine emulator screenshots.

## Author

**Naveen Sindhu** · [GitHub profile](https://github.com/Naveen022004)

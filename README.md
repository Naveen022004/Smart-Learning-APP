---

# Smart Learning 🎓

**Smart Learning** is an Android application designed as an interactive learning platform. Built using Java and XML-based Android Views, the app features a splash screen introduction, course category browsing, featured recommendations, and user progress tracking.

---

## 🚀 Features

* **Splash Screen Launch**: Built-in 3-second animated transition delay before launching into the primary application interface.


* **Interactive Dashboard**: Designed to present course categories, popular tracks, and featured learning materials.


* **Course Categories**: Support for topics such as Programming, AI/ML, and UI/UX Design.


* **Progress Tracking**: UI support for displaying student completion metrics (e.g., progress status).



---

## 🛠️ Project Configuration & Tech Stack

* **Language**: Java


* **UI Framework**: Native Android XML Views with `AppCompat` & `ConstraintLayout`

* **Minimum SDK**: 24 (Android 7.0)


* **Target SDK**: 33 (Android 13)


* **Compile SDK**: 33


* **Java Version Compatibility**: Java 8 (`VERSION_1_8`)


* **Build System**: Gradle 7.4.2


* **Design System**: Material Design Components



---

## 📂 Key File Architecture

```text
app/src/main/
├── AndroidManifest.xml                  # Manifest defining activities and launcher setup[cite: 8]
├── java/com/example/smartlearning/
│   ├── SplashActivity.java               # Launcher activity handling splash delay logic[cite: 8, 13]
│   └── MainActivity.java                 # Dashboard activity host[cite: 8, 12]
└── res/
    ├── values/
    │   ├── colors.xml                   # Application color scheme definitions[cite: 11]
    │   ├── strings.xml                  # App text strings, course titles, & topics[cite: 14]
    │   └── themes.xml                   # Theme styling (NoActionBar Base Light Theme)[cite: 15]
    └── layout/
        ├── activity_splash.xml          # Layout for splash screen
        └── activity_main.xml            # Dashboard interface layout

```

---

## 📋 Prerequisites

* **Android Studio**: Android Studio Flamingo (or higher) recommended.
* **JDK**: JDK 8 or JDK 11 environment.
* **Android SDK**: SDK Platform 33 installed.



---

## 🔧 Getting Started

### 1. Clone the Repository

```bash
git clone https://github.com/your-username/Smart-Learning.git
cd Smart-Learning

```

### 2. Open in Android Studio

1. Launch Android Studio.
2. Select **Open** and navigate to the project directory.
3. Allow Gradle to finish syncing project dependencies.



### 3. Build & Run

* Connect an Android device or launch an emulator with API level 24 or higher.


* Press **Run** (`Shift + F10`) to launch the app. The app will launch `SplashActivity` first and automatically redirect to `MainActivity` after 3 seconds.



---

## 🧪 Testing

The project includes pre-configured testing setups:

* **Unit Tests**: JUnit 4 (`4.13.2`)


* **Instrumentation Tests**: AndroidX JUnit Test Runner & Espresso Core (`3.5.1`)



To execute unit tests from the terminal:

```bash
./gradlew test

```

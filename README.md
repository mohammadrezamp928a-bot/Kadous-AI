# Kadous AI – Android starter project

This is the first Android app shell for Kadous AI (version 0.1.0).
It includes a Persian, white-and-blue home screen, prompt field, image picker,
quick-tool tiles, and bottom navigation placeholders.

Important: image generation/editing is NOT connected yet. The app currently
demonstrates the interface and lets the user choose a local image. To enable
real AI generation, connect a permitted image-generation/editing API through
a secure backend. Do not put secret API keys inside the Android app.

## Build an APK
Open this folder in Android Studio on a computer, allow Gradle sync, then choose:
Build > Build Bundle(s) / APK(s) > Build APK(s).

The APK will usually be at:
app/build/outputs/apk/debug/app-debug.apk

Requirements: Android Studio with JDK 17 and Android SDK platform 35.

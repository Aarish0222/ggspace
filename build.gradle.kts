buildscript {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
        // JetBrains redirector to help Kotlin/JetBrains artifacts
        maven { url = uri("https://cache-redirector.jetbrains.com/maven.pkg.jetbrains.space/kotlin/p/kotlin/kotlin-dependencies") }
    }

    dependencies {
        // Android Gradle plugin version that pairs with Gradle 8.x; keep consistent with your environment
        classpath("com.android.tools.build:gradle:8.5.2")
        // Kotlin plugin used by AGP/subprojects
        classpath("org.jetbrains.kotlin:kotlin-gradle-plugin:1.9.22")
        // If using firebase/google services
        classpath("com.google.gms:google-services:4.4.2")
    }
}

plugins {
    id("dev.flutter.flutter-plugin-loader") version "1.0.0"
    // do not apply Android/Kotlin here at root (they're applied in module)
}

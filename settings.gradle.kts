pluginManagement {
    // try gradlePluginPortal first (plugins), then other repos
    repositories {
        gradlePluginPortal()
        google()
        mavenCentral()
        // JetBrains cache redirector helps resolve Kotlin artifacts when direct download fails
        maven { url = uri("https://cache-redirector.jetbrains.com/maven-central") }
        // fallback to JetBrains kotlin repo if necessary
        maven { url = uri("https://cache-redirector.jetbrains.com/maven.pkg.jetbrains.space/kotlin/p/kotlin/kotlin-dependencies") }
    }

    // Keep the Flutter plugin include so plugin loader resolves
    val flutterSdkPath = run {
        val properties = java.util.Properties()
        file("local.properties").inputStream().use { properties.load(it) }
        properties.getProperty("flutter.sdk") ?: throw GradleException("flutter.sdk not set in local.properties")
    }
    includeBuild("$flutterSdkPath/packages/flutter_tools/gradle")
}

rootProject.name = "ggspace_mobile"
include(":app")

plugins {
    // Apply the shared build logic from a convention plugin.
    // The shared code is located in `buildSrc/src/main/kotlin/kotlin-jvm.gradle.kts`.
    id("buildsrc.convention.kotlin-jvm")
//    kotlin("jvm") version "1.9.23"
    // Add this plugin for JSON serialization
    kotlin("plugin.serialization") version "1.9.23"

    // Apply the Application plugin to add support for building an executable JVM application.
    application
}

repositories {
    mavenCentral()
}

dependencies {
    // Project "app" depends on project "utils". (Project paths are separated with ":", so ":utils" refers to the top-level "utils" project.)
    implementation(project(":utils"))
    // Ktor Client Core
    implementation("io.ktor:ktor-client-core:2.3.10")
    // CIO is a simple engine. For Android, you'd use ktor-client-android
    implementation("io.ktor:ktor-client-cio:2.3.10")
    // Ktor Content Negotiation (for JSON)
    implementation("io.ktor:ktor-client-content-negotiation:2.3.10")
    // Kotlinx Serialization JSON
    implementation("io.ktor:ktor-serialization-kotlinx-json:2.3.10")
}

application {
    // Define the Fully Qualified Name for the application main class
    // (Note that Kotlin compiles `App.kt` to a class with FQN `com.example.app.AppKt`.)
    mainClass = "org.example.app"
}

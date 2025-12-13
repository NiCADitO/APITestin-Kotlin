Kotlin Ktor API Test

A minimal example demonstrating how to make HTTP GET requests in Kotlin using Ktor Client, Coroutines, and Serialization. It fetches a random quote from the Kanye Rest API.

## Dependencies

Add these to your build.gradle.kts:
Kotlin
```kotlin
plugins {
    kotlin("jvm") version "1.9.0" // or newer
    kotlin("plugin.serialization") version "1.9.0"
}

dependencies {
    implementation("io.ktor:ktor-client-core:2.3.4")
    implementation("io.ktor:ktor-client-cio:2.3.4")
    implementation("io.ktor:ktor-client-content-negotiation:2.3.4")
    implementation("io.ktor:ktor-serialization-kotlinx-json:2.3.4")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.7.3")
}
```
## Output:

Fetching data from https://api.kanye.rest  
I feel like I'm too busy writing history to read it.

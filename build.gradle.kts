plugins {
    kotlin("jvm") version "2.3.0"
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.10.2") //Dependency for coroutines
    implementation("com.google.code.gson:gson:2.10.1") //For Gson
    implementation ("com.beust:klaxon:5.6") //For Klaxon
}

kotlin {
    jvmToolchain(21)
}

tasks.test {
    useJUnitPlatform()
}
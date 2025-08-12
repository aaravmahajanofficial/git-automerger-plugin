plugins {
    id("io.github.aaravmahajanofficial.jenkins-gradle-convention-plugin") version "0.2.4"
}

allprojects {
    repositories {
        mavenCentral()
        gradlePluginPortal()
        maven { url = uri("https://jitpack.io") }
        maven { url = uri("https://repo.jenkins-ci.org/public/") }
        maven { url = uri("https://repo.jenkins-ci.org/releases/") }
    }
}

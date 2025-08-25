plugins {
    id("io.github.aaravmahajanofficial.jenkins-gradle-convention-plugin") version "0.0.0-SNAPSHOT"
}

allprojects {
    repositories {
        mavenLocal()
        mavenCentral()
        gradlePluginPortal()
        maven { url = uri("https://jitpack.io") }
        maven { url = uri("https://repo.jenkins-ci.org/public/") }
        maven { url = uri("https://repo.jenkins-ci.org/releases/") }
    }
}

jenkinsConvention {
    artifactId = "git-automerger" // (default: projectName.removePrefix("jenkins-").removeSuffix("-plugin"))
    homePage = uri("https://github.com/aaravmahajanofficial/jenkins-gradle-convention-plugin")
    // (default: "https://github.com/jenkinsci/${artifactId.get()}")
}

dependencies {
    testImplementation("org.jenkins-ci.plugins:ant")
    testImplementation("org.jenkins-ci.plugins:mailer")
    testImplementation("org.jenkins-ci.plugins:matrix-project")
}

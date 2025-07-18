import org.jetbrains.kotlin.gradle.internal.KaptGenerateStubsTask
import org.jetbrains.kotlin.gradle.internal.KaptTask
import org.jetbrains.kotlin.gradle.tasks.KotlinCompile

plugins {
    kotlin("jvm")
    kotlin("kapt")
    id("io.github.aaravmahajanofficial.jenkins-gradle-convention-plugin")
}

description =
    "The main purpose of this plugin is to ensure that all newer versions include all the changes from older versions."

jenkinsConvention {
    artifactId = "git-automerger"
    homePage = uri("https://github.com/aaravmahajanofficial/jenkins-gradle-convention-plugin")

    quality {
        jacoco {
            enabled = false
        }
        kover {
            enabled = false
        }
        detekt {
            enabled = false
        }
    }
}

dependencies {
    implementation(project(":lib"))
    implementation("com.vinted:slf4j-streamadapter:1.0.0")
    kapt("net.java.sezpoz:sezpoz:1.13")
}

kapt {
    correctErrorTypes = true
    includeCompileClasspath = false
}

tasks.withType(KaptTask::class.java).all {
    outputs.upToDateWhen { false }
}

tasks.withType(KaptGenerateStubsTask::class.java).all {
    outputs.upToDateWhen { false }
}

tasks.withType<KotlinCompile> {
    compilerOptions {
        allWarningsAsErrors = false
    }
}
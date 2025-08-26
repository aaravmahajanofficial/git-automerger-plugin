import kotlin.jvm.java
import org.jenkinsci.gradle.plugins.jpi.JpiExtension
import org.jenkinsci.gradle.plugins.jpi.JpiLicense
import org.jetbrains.kotlin.gradle.internal.KaptGenerateStubsTask
import org.jetbrains.kotlin.gradle.internal.KaptTask
import org.jetbrains.kotlin.gradle.tasks.KotlinCompile

plugins {
    kotlin("jvm")
    kotlin("kapt")
    id("io.github.aaravmahajanofficial.jenkins-gradle-convention-plugin")
}

description = "The main purpose of this plugin is to ensure that all newer versions include all the changes from older versions."

jenkinsConvention {

    // REF: https://github.com/aaravmahajanofficial/jenkins-gradle-convention-plugin/blob/8e719219967836e55019dac3637f40cd0116ee40/convention-plugin/src/main/kotlin/io/github/aaravmahajanofficial/internal/JpiPluginManager.kt
    // REF: https://github.com/aaravmahajanofficial/jenkins-gradle-convention-plugin/blob/8e719219967836e55019dac3637f40cd0116ee40/convention-plugin/src/main/kotlin/io/github/aaravmahajanofficial/extensions/PluginExtension.kt

    // by default: (id, name, email) would come automatically from (git config settings)
    // REF: https://github.com/aaravmahajanofficial/jenkins-gradle-convention-plugin/blob/8e719219967836e55019dac3637f40cd0116ee40/convention-plugin/src/main/kotlin/io/github/aaravmahajanofficial/extensions/DeveloperExtension.kt
    developers {
        developer {
            id = "neworldlt"
            name = "Andrius Semionovas"
            email = "aneworld@gmail.com"
            homePage = uri("https://github.com/neworld/")
            organization = "Vinted UAB"
            organizationUrl = uri("https://engineering.vinted.com/")
            timezone = "Vilnius GMT+2"
        }
    }
    // by default: license is set to Apache 2.0
}

dependencies {
    implementation(project(":lib"))
    implementation("com.vinted:slf4j-streamadapter:1.0.0")

    kapt("net.java.sezpoz:sezpoz:1.13")

    testImplementation("org.jenkins-ci.plugins:pipeline-utility-steps")
    testImplementation("org.jenkins-ci.plugins.workflow:workflow-job")
    testImplementation("org.jenkins-ci.plugins.workflow:workflow-cps")
    testImplementation("org.jenkins-ci.plugins.workflow:workflow-basic-steps")
    testImplementation("org.eclipse.jgit:org.eclipse.jgit:7.3.0.202506031305-r")
}

// temporary fix for old plugins, not using explicitApi()
kotlin {
    explicitApi = null
}

kapt {
    correctErrorTypes = true
}

tasks.withType(KotlinCompile::class.java).all {
    dependsOn("localizer")
}

tasks.withType(KaptTask::class.java).all {
    outputs.upToDateWhen { false }
}

tasks.withType(KaptGenerateStubsTask::class.java).all {
    outputs.upToDateWhen { false }
}


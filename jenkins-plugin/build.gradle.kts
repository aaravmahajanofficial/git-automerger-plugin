import org.jetbrains.kotlin.gradle.tasks.KotlinCompile

plugins {
    kotlin("jvm")
    id("io.github.aaravmahajanofficial.jenkins-gradle-convention-plugin")
}

description = "The main purpose of this plugin is to ensure that all newer versions include all the changes from older versions."

dependencies {
    implementation(project(":lib"))
    implementation("com.vinted:slf4j-streamadapter:1.0.0")

    implementation("org.jenkins-ci.plugins:ant")
    implementation("org.jenkins-ci.plugins:mailer")
    implementation("org.jenkins-ci.plugins:matrix-project")
}

tasks.withType<KotlinCompile> {
    compilerOptions {
        allWarningsAsErrors = false
    }
}

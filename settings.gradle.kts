rootProject.name = "automerger"

pluginManagement {
    repositories {
        mavenLocal()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)

    repositories {
        mavenCentral()
        maven { url = uri("https://jitpack.io") }
        maven { url = uri("https://repo.jenkins-ci.org/public/") }
    }
    versionCatalogs {
        create("libs") {
            from("io.github.aaravmahajanofficial:version-catalog:0.4.0")
        }
    }
}

include("lib", "jenkins-plugin")

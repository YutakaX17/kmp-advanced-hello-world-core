pluginManagement {
    repositories {
        gradlePluginPortal()
        mavenCentral()
    }
}

dependencyResolutionManagement {
    repositories {
        maven {
            url = uri("../core/build/repo")
        }
        mavenCentral()
    }
}

rootProject.name = "kmp-core-consumer-fixture"

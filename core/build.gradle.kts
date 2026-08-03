plugins {
    alias(libs.plugins.kotlin.multiplatform)
    `maven-publish`
}

group = rootProject.group
version = rootProject.version

kotlin {
    explicitApi()
    jvm()

    sourceSets {
        commonTest.dependencies {
            implementation(kotlin("test"))
        }
    }
}

publishing {
    repositories {
        maven {
            name = "local"
            url = uri(layout.buildDirectory.dir("repo"))
        }
    }
}

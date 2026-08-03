plugins {
    alias(libs.plugins.kotlin.multiplatform)
    alias(libs.plugins.android.kmp.library)
    `maven-publish`
}

group = rootProject.group
version = rootProject.version

kotlin {
    explicitApi()
    jvm()
    android {
        namespace = "io.github.yutakax17.advancedhelloworld.core"
        compileSdk = 37
        minSdk = 24
    }

    sourceSets {
        commonTest.dependencies {
            implementation(kotlin("test"))
        }
    }
}

publishing {
    publications.named<MavenPublication>("kotlinMultiplatform") {
        artifactId = "kmp-advanced-hello-world-core"
    }
    publications.named<MavenPublication>("jvm") {
        artifactId = "kmp-advanced-hello-world-core-jvm"
    }

    repositories {
        maven {
            name = "local"
            url = uri(layout.buildDirectory.dir("repo"))
        }
    }
}

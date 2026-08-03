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

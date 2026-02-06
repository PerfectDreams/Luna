import org.gradle.api.publish.PublishingExtension
import org.jetbrains.kotlin.gradle.dsl.KotlinJvmProjectExtension
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension
import org.jetbrains.kotlin.gradle.tasks.KotlinCompile

plugins {
    java
    kotlin("jvm") version libs.versions.kotlin apply false
    kotlin("plugin.serialization") version libs.versions.kotlin
    id("org.jetbrains.compose") version libs.versions.compose
    id("org.jetbrains.kotlin.plugin.compose") version libs.versions.kotlin apply false
    id("org.jetbrains.kotlin.plugin.js-plain-objects") version libs.versions.kotlin apply false
}

allprojects {
    group = "net.perfectdreams.luna"
    version = "0.0.1"

    repositories {
        mavenCentral()
        mavenLocal()

        maven("https://repo.perfectdreams.net/")
    }
}

subprojects {
    plugins.withId("org.jetbrains.kotlin.multiplatform") {
        extensions.configure<KotlinMultiplatformExtension> {
            jvmToolchain(21)
        }
    }

    plugins.withId("org.jetbrains.kotlin.jvm") {
        extensions.configure<KotlinJvmProjectExtension> {
            jvmToolchain(21)
        }
    }

    tasks.withType<KotlinCompile> {
        compilerOptions {
            this.javaParameters = true
        }
    }

    plugins.withId("maven-publish") {
        extensions.configure<PublishingExtension> {
            repositories {
                maven {
                    name = "PerfectDreams"
                    url = uri("https://repo.perfectdreams.net/")
                    credentials(PasswordCredentials::class)
                }
            }
        }
    }
}

// Gradle Build Scan
// https://stackoverflow.com/a/56634703/7271796
extensions.findByName("buildScan")?.withGroovyBuilder {
    setProperty("termsOfServiceUrl", "https://gradle.com/terms-of-service")
    setProperty("termsOfServiceAgree", "yes")
}
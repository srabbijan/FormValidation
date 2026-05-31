import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidMultiplatformLibrary)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
    id("com.vanniktech.maven.publish") version "0.33.0"
}

kotlin {
    listOf(
        iosArm64(),
        iosSimulatorArm64()
    ).forEach { iosTarget ->
        iosTarget.binaries.framework {
            baseName = "Shared"
            isStatic = true
        }
    }
    
    androidLibrary {
       namespace = "bd.srabbijan.formvalidation.shared"
       compileSdk = libs.versions.android.compileSdk.get().toInt()
       minSdk = libs.versions.android.minSdk.get().toInt()
    
       compilerOptions {
           jvmTarget = JvmTarget.JVM_11
       }
       androidResources {
           enable = true
       }
       withHostTest {
           isIncludeAndroidResources = true
       }
    }
    
    sourceSets {
        androidMain.dependencies {
            implementation(libs.compose.uiToolingPreview)
        }
        commonMain.dependencies {
            implementation(libs.compose.runtime)
            implementation(libs.compose.foundation)
            implementation(libs.compose.material3)
            implementation(libs.compose.ui)
            implementation(libs.compose.components.resources)
            implementation(libs.compose.uiToolingPreview)
            implementation(libs.androidx.lifecycle.viewmodelCompose)
            implementation(libs.androidx.lifecycle.runtimeCompose)
            implementation(libs.kotlinxDatetime)
        }
        commonTest.dependencies {
            implementation(libs.kotlin.test)
        }
    }
    
    mavenPublishing{
        coordinates(
            groupId = "io.github.srabbijan",
            artifactId = "formvalidation",
            version = "1.0.0"
        )
        pom {
            name.set("formvalidation")
            description.set("A simple and customizable Map library for Kotlin Multiplatform (KMP) projects, supporting marker rendering, camera movement, and cross-platform compatibility.")
            inceptionYear.set("2026")
            url.set("https://github.com/srabbijan/formvalidation")

            licenses {
                license {
                    name.set("MIT")
                    url.set("https://opensource.org/licenses/MIT")
                }
            }

            // Specify developers information
            developers {
                developer {
                    id.set("srabbijan")
                    name.set("Md Fazle Rabbi")
                    email.set("srabbijan@gmail.com")
                }
            }

            // Specify SCM information
            scm {
                url.set("https://github.com/srabbijan/formvalidation")
            }
        }

        publishToMavenCentral()

        // Enable GPG signing for all publications
        signAllPublications()
    }
}

dependencies {
    androidRuntimeClasspath(libs.compose.uiTooling)
}
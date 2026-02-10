plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.android.kotlin.multiplatform.library)
    alias(libs.plugins.android.lint)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
    alias(libs.plugins.kotlin.serialization)
}

kotlin {
    androidLibrary {
        namespace = "com.example.ui"
        compileSdk = libs.versions.android.compileSdk.get().toInt()
        minSdk = libs.versions.android.minSdk.get().toInt()

        withDeviceTestBuilder {
            sourceSetTreeName = "test"
        }.configure {
            instrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        }
    }

    val xcfName = "core-uiKit"

    iosX64 { binaries.framework { baseName = xcfName } }
    iosArm64 { binaries.framework { baseName = xcfName } }
    iosSimulatorArm64 { binaries.framework { baseName = xcfName } }

    sourceSets {
        commonMain {
            dependencies {
                implementation(libs.kotlin.stdlib)

                // --- UI & Compose ---
                api(libs.compose.runtime)
                api(libs.compose.foundation)
                api(libs.compose.material3)
                api(libs.compose.ui)
                api(libs.components.resources)

                // --- Compose Multiplatform ---
                api(libs.compose.runtime)
                api(libs.compose.foundation)
                api(libs.compose.material3)
                api(libs.compose.ui)
                api(libs.compose.components.resources)
                api(libs.compose.uiToolingPreview)


                // --- DI & Images ---
                api(libs.koin.core)
                api(libs.koin.compose)
                api(libs.coil.compose)
                api(libs.coil.network.ktor)

                // --- Networking & Serialization (Рішення проблеми) ---
                api(libs.ktor.client.core)
                api(libs.ktor.client.content.negotiation) // Плагін ContentNegotiation
                api(libs.ktor.serialization.kotlinx.json) // Міст між Ktor та Json
                api(libs.kotlinx.serialization.json)     // Сама ліба серіалізації
                api(libs.ktor.client.logging)
                api(libs.ktor.client.auth)
            }
        }

        androidMain {
            dependencies {
                api(libs.androidx.lifecycle.viewmodelCompose)
                api(libs.androidx.lifecycle.runtimeCompose)
            }
        }

        iosMain {
            dependencies {
                api(libs.ktor.client.darwin)
            }
        }

        commonTest {
            dependencies {
                implementation(libs.kotlin.test)
            }
        }
    }
}
import org.jetbrains.compose.desktop.application.dsl.TargetFormat
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidLibrary)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
}

kotlin {
    androidTarget {
        compilerOptions {
            jvmTarget.set(JvmTarget.JVM_11)
        }
    }

    listOf(
        iosArm64(),
        iosSimulatorArm64()
    ).forEach { iosTarget ->
        iosTarget.binaries.framework {
            baseName = "di"
            isStatic = true
        }
    }

    sourceSets {

        commonMain.dependencies {
            implementation(compose.runtime)
            implementation(compose.foundation)
            implementation(compose.material3)
            implementation(compose.ui)
            implementation(compose.components.resources)
            implementation(compose.components.uiToolingPreview)
            implementation(libs.androidx.lifecycle.viewmodelCompose)
            implementation(libs.androidx.lifecycle.runtimeCompose)

            implementation(libs.koin.core)
            implementation(libs.koin.compose)
            implementation(libs.koin.compose.viewmodel)

            implementation(project(path =":feature:auth"))

            implementation(project(path =":feature:details"))

            implementation(project(path =":data"))

            implementation(project(path =":shared"))

            implementation(project(path =":feature:home"))

            implementation(project(path =":feature:home:products_overview"))

            implementation(project(path =":feature:home:cart"))

            implementation(project(path =":feature:home:cart:checkout"))

            implementation(project(path =":feature:profile"))

            implementation(project(path =":feature:payment_completed"))

            implementation(project(path =":feature:home:categories:category_search"))

            implementation(project(path =":feature:admin_panel:manage_product"))

            implementation(project(path =":feature:admin_panel"))
        }
        commonTest.dependencies {
            implementation(libs.kotlin.test)
        }
    }
    repositories {
        google()
        mavenCentral()
    }
}

android {
    namespace = "org.nutrisport.di"
    compileSdk = libs.versions.android.compileSdk.get().toInt()

    defaultConfig {
        minSdk = libs.versions.android.minSdk.get().toInt()
        targetSdk = libs.versions.android.targetSdk.get().toInt()
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}



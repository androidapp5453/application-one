import org.jetbrains.compose.desktop.application.dsl.TargetFormat
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidLibrary)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
    alias(libs.plugins.serialization)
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
            baseName = "navigation"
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

            implementation(libs.kotlinx.serialization)

            implementation(libs.compose.navigation)


            implementation(project(":feature:auth"))

            implementation(project(":feature:home"))

            implementation(project(":feature:home:cart:checkout"))

            implementation(project(":feature:details"))

            implementation(project(":feature:profile"))

            implementation(project(":feature:payment_completed"))

            implementation(project(":feature:admin_panel"))

            implementation(project(":feature:admin_panel:manage_product"))

            implementation(project(":shared"))

            implementation(project(":feature:home:categories:category_search"))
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
    namespace = "org.nutrisport.navigation"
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



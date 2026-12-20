plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "ru.foodmap.app"
    compileSdk = 34

    defaultConfig {
        applicationId = "ru.foodmap.app"
        minSdk = 26
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }

    signingConfigs {
        create("release") {
            val keystoreFile = rootProject.file("keystore/foodmap.jks")
            if (keystoreFile.exists()) {
                storeFile = keystoreFile
                storePassword = System.getenv("FOODMAP_STORE_PASSWORD") ?: "foodmap"
                keyAlias = System.getenv("FOODMAP_KEY_ALIAS") ?: "foodmap"
                keyPassword = System.getenv("FOODMAP_KEY_PASSWORD") ?: "foodmap"
            }
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            // If the private keystore is absent (e.g. a fresh clone), fall back to debug signing
            // so the project still builds. Never publish your release keystore.
            signingConfig = if (rootProject.file("keystore/foodmap.jks").exists()) {
                signingConfigs.getByName("release")
            } else {
                signingConfigs.getByName("debug")
            }
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }
    buildFeatures {
        compose = true
    }
    composeOptions {
        kotlinCompilerExtensionVersion = "1.5.14"
    }
}

dependencies {
    implementation(platform("androidx.compose:compose-bom:2024.06.00"))
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.2")
    implementation("androidx.activity:activity-compose:1.9.0")
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-graphics")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.material:material-icons-core")
    debugImplementation("androidx.compose.ui:ui-tooling")
}

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    id("org.jetbrains.kotlin.plugin.compose") version "2.0.0"
}

android {
    namespace = "com.example.baraclan.courselist"
    compileSdk {
        version = release(36)
    }

    defaultConfig {
        applicationId = "com.example.baraclan.courselist"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildFeatures {
        compose = true // CRUCIAL for Compose features like @Preview
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.androidx.runtime)
    implementation(libs.androidx.compose.foundation.layout)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)

    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.compose.ui.tooling.preview)
    debugImplementation(libs.androidx.compose.ui.tooling)

    // For core AndroidX functionality
    implementation("androidx.core:core-ktx:1.+") // Use latest stable version, e.g., 1.12.0
    implementation("androidx.appcompat:appcompat:1.+") // Use latest stable version, e.g., 1.6.1
    implementation("androidx.activity:activity-ktx:1.+") // For enableEdgeToEdge and other Activity extensions, e.g., 1.8.2

// For Jetpack Compose UI, Foundation, Runtime, Graphics, and Tooling
// Define Compose BOM to manage Compose library versions
    implementation(platform("androidx.compose:compose-bom:2023.08.00")) // Use latest stable version for the BOM

    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-graphics")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation("androidx.compose.foundation:foundation")
    implementation("androidx.compose.material3:material3") // For Material 3 components
    implementation("androidx.compose.runtime:runtime")

// For testing (if needed)
    androidTestImplementation("androidx.compose.ui:ui-test-junit4")
    debugImplementation("androidx.compose.ui:ui-tooling")
    debugImplementation("androidx.compose.ui:ui-test-manifest")

}
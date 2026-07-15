plugins {
    alias(libs.plugins.weatherapp.android.application)
    alias(libs.plugins.weatherapp.hilt)
    alias(libs.plugins.compose.compiler)
    alias(libs.plugins.kotlin.serialization)
}

android {
    namespace = "com.weatherapp.app"

    defaultConfig {
        applicationId = "com.weatherapp.app"
        versionCode = 1
        versionName = "1.0.0"
    }

    buildFeatures {
        compose = true
    }

    buildTypes {
        release {
            isMinifyEnabled = false
        }
    }
}

dependencies {
    // Core
    implementation(project(":core:model"))
    implementation(project(":core:common"))
    implementation(project(":core:designsystem"))
    implementation(project(":core:network"))

    // Feature: currentweather
    implementation(project(":features:currentweather:domain"))
    implementation(project(":features:currentweather:data"))
    implementation(project(":features:currentweather:presentation"))

    // Feature: forecast
    implementation(project(":features:forecast:domain"))
    implementation(project(":features:forecast:data"))
    implementation(project(":features:forecast:presentation"))

    // Feature: citysearch
    implementation(project(":features:citysearch:domain"))
    implementation(project(":features:citysearch:data"))
    implementation(project(":features:citysearch:presentation"))

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.navigation.compose)
    implementation(libs.hilt.navigation.compose)
    implementation(libs.kotlinx.serialization.json)
    debugImplementation(libs.androidx.compose.ui.tooling)

    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.test.ext.junit)
    androidTestImplementation(libs.androidx.espresso.core)
}

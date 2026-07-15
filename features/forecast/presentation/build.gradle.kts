plugins {
    alias(libs.plugins.weatherapp.presentation)
}

android {
    namespace = "com.weatherapp.features.forecast.presentation"
}

dependencies {
    implementation(project(":features:forecast:domain"))
}

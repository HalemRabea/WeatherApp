plugins {
    alias(libs.plugins.weatherapp.presentation)
}

android {
    namespace = "com.weatherapp.features.currentweather.presentation"
}

dependencies {
    implementation(project(":features:currentweather:domain"))
}

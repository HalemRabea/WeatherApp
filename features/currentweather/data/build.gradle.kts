plugins {
    alias(libs.plugins.weatherapp.data)
}

android {
    namespace = "com.weatherapp.features.currentweather.data"
}

dependencies {
    implementation(project(":features:currentweather:domain"))
}

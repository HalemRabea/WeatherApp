plugins {
    alias(libs.plugins.weatherapp.data)
}

android {
    namespace = "com.weatherapp.features.forecast.data"
}

dependencies {
    implementation(project(":features:forecast:domain"))
}

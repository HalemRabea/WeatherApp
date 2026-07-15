plugins {
    alias(libs.plugins.weatherapp.presentation)
}

android {
    namespace = "com.weatherapp.features.citysearch.presentation"
}

dependencies {
    implementation(project(":features:citysearch:domain"))
}

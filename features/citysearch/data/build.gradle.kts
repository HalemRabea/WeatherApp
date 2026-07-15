plugins {
    alias(libs.plugins.weatherapp.data)
}

android {
    namespace = "com.weatherapp.features.citysearch.data"
}

dependencies {
    implementation(project(":features:citysearch:domain"))
}

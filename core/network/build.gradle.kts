plugins {
    alias(libs.plugins.weatherapp.android.library)
    alias(libs.plugins.weatherapp.hilt)
    alias(libs.plugins.kotlin.serialization)
}

android {
    namespace = "com.weatherapp.core.network"
}

dependencies {
    // api, not implementation: Retrofit is part of this module's public surface — NetworkModule
    // exposes @Provides fun ...(): Retrofit, and :app's FeatureXxxModule @Provides methods take
    // a Retrofit parameter directly. If this stays `implementation`, downstream modules can't
    // resolve retrofit2.Retrofit on their own compile/KSP classpath (KSP reports it as
    // error.NonExistentClass rather than a normal unresolved-reference compiler error).
    api(libs.retrofit.core)
    implementation(libs.retrofit.kotlinx.serialization.converter)
    implementation(libs.okhttp.core)
    implementation(libs.okhttp.logging.interceptor)
    implementation(libs.kotlinx.serialization.json)
}

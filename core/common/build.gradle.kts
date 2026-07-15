plugins {
    alias(libs.plugins.weatherapp.android.library)
}

android {
    namespace = "com.weatherapp.core.common"
}

dependencies {
    implementation(project(":core:model"))

    api(libs.androidx.lifecycle.viewmodel.ktx)
    api(libs.kotlinx.coroutines.android)
    implementation(libs.retrofit.core)
}

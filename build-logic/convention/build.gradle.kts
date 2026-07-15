plugins {
    `kotlin-dsl`
}

group = "com.weatherapp.buildlogic"

java {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
}

dependencies {
    compileOnly(libs.android.gradlePlugin)
    compileOnly(libs.kotlin.gradlePlugin)
}

// Every convention plugin is registered here with the id used from module build.gradle.kts
// files via `alias(libs.plugins.weatherapp.xxx)`.
gradlePlugin {
    plugins {
        register("androidApplication") {
            id = "weatherapp.android.application"
            implementationClass = "com.weatherapp.buildlogic.AndroidApplicationConventionPlugin"
        }
        register("androidLibrary") {
            id = "weatherapp.android.library"
            implementationClass = "com.weatherapp.buildlogic.AndroidLibraryConventionPlugin"
        }
        register("jvmLibrary") {
            id = "weatherapp.jvm.library"
            implementationClass = "com.weatherapp.buildlogic.JvmLibraryConventionPlugin"
        }
        register("domain") {
            id = "weatherapp.domain"
            implementationClass = "com.weatherapp.buildlogic.DomainConventionPlugin"
        }
        register("data") {
            id = "weatherapp.data"
            implementationClass = "com.weatherapp.buildlogic.DataConventionPlugin"
        }
        register("presentation") {
            id = "weatherapp.presentation"
            implementationClass = "com.weatherapp.buildlogic.PresentationConventionPlugin"
        }
        register("hilt") {
            id = "weatherapp.hilt"
            implementationClass = "com.weatherapp.buildlogic.HiltConventionPlugin"
        }
    }
}

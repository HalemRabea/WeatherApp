pluginManagement {
    includeBuild("build-logic")
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "WeatherApp"

include(":app")

// Core modules
include(":core:model")
include(":core:common")
include(":core:designsystem")
include(":core:network")

// Feature: currentweather
include(":features:currentweather:domain")
include(":features:currentweather:data")
include(":features:currentweather:presentation")

// Feature: forecast
include(":features:forecast:domain")
include(":features:forecast:data")
include(":features:forecast:presentation")

// Feature: citysearch
include(":features:citysearch:domain")
include(":features:citysearch:data")
include(":features:citysearch:presentation")

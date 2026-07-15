package com.weatherapp.buildlogic

import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.dependencies

/**
 * `domain` layer: pure Kotlin (JVM), no Android/UI deps. Entities, repository interfaces,
 * use cases only. Never depends on `data` or `presentation` — dependency direction is inward.
 */
class DomainConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            pluginManager.apply("weatherapp.jvm.library")
            pluginManager.apply("weatherapp.hilt")

            dependencies {
                add("implementation", project(":core:model"))
                add("implementation", libs.findLibrary("kotlinx-coroutines-core").get())

                add("testImplementation", libs.findLibrary("junit").get())
                add("testImplementation", libs.findLibrary("mockk").get())
                add("testImplementation", libs.findLibrary("kotlinx-coroutines-test").get())
                add("testImplementation", libs.findLibrary("turbine").get())
            }
        }
    }
}

package com.weatherapp.buildlogic

import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.dependencies

/** Centralizes ksp+hilt wiring so both jvm (domain) and android (data/presentation/app) modules can apply it. */
class HiltConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            pluginManager.apply("com.google.devtools.ksp")

            val isAndroidModule = pluginManager.hasPlugin("com.android.application") ||
                pluginManager.hasPlugin("com.android.library")

            if (isAndroidModule) {
                pluginManager.apply("com.google.dagger.hilt.android")
                dependencies {
                    add("implementation", libs.findLibrary("hilt-android").get())
                    add("ksp", libs.findLibrary("hilt-compiler").get())
                }
            } else {
                // Pure JVM domain modules don't need the Hilt/Android runtime — hilt-android is
                // an Android AAR and can't be resolved as a compile-time dependency of a plain
                // org.jetbrains.kotlin.jvm module. They do need:
                //  - javax.inject, for the @Inject constructor annotation used in domain sources
                //  - dagger (plain jar), because the KSP-generated *_Factory.java classes
                //    reference dagger.internal.Factory/DaggerGenerated/etc. and must be able to
                //    compile against that runtime.
                dependencies {
                    add("compileOnly", libs.findLibrary("javax-inject").get())
                    add("implementation", libs.findLibrary("dagger").get())
                    add("ksp", libs.findLibrary("hilt-compiler").get())
                }
            }
        }
    }
}

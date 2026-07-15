package com.weatherapp.app.navigation

import kotlinx.serialization.Serializable

/**
 * Type-safe Navigation Compose routes (Navigation Compose 2.8+ serializable-route pattern) —
 * the Compose equivalent of the reference blueprint's nav graph XML + `XxxFlowNavigator`
 * interface. Only `:app` knows these destinations; feature modules stay navigation-agnostic.
 */
@Serializable
object CitySearchDestination

@Serializable
data class WeatherDetailDestination(
    val cityName: String,
    val country: String?,
    val latitude: Double,
    val longitude: Double,
)

package com.weatherapp.core.model

/** Domain entity — plain Kotlin, shared by every layer/feature that needs "current weather". */
data class CurrentWeather(
    val temperatureC: Double,
    val apparentTemperatureC: Double,
    val humidityPercent: Int,
    val windSpeedKmh: Double,
    val weatherCode: Int,
    val isDay: Boolean,
    val observedAt: String,
)

package com.weatherapp.core.model

/** One day's forecast entry. */
data class DailyForecast(
    val date: String,
    val weatherCode: Int,
    val minTemperatureC: Double,
    val maxTemperatureC: Double,
    val precipitationProbabilityPercent: Int?,
)

/** Full multi-day forecast for a location. */
data class Forecast(
    val locationName: String,
    val days: List<DailyForecast>,
)

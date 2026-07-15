package com.weatherapp.features.forecast.data.mapping

import com.weatherapp.core.model.DailyForecast
import com.weatherapp.core.model.Forecast
import com.weatherapp.features.forecast.data.response.DailyForecastResponse

fun DailyForecastResponse.toEntity(locationName: String): Forecast {
    val days = daily.time.indices.map { i ->
        DailyForecast(
            date = daily.time[i],
            weatherCode = daily.weatherCode[i],
            maxTemperatureC = daily.temperatureMax[i],
            minTemperatureC = daily.temperatureMin[i],
            precipitationProbabilityPercent = daily.precipitationProbabilityMax?.getOrNull(i),
        )
    }
    return Forecast(locationName = locationName, days = days)
}

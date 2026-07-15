package com.weatherapp.features.currentweather.data.mapping

import com.weatherapp.core.model.CurrentWeather
import com.weatherapp.features.currentweather.data.response.CurrentWeatherResponse

fun CurrentWeatherResponse.toEntity(): CurrentWeather = CurrentWeather(
    temperatureC = current.temperature,
    apparentTemperatureC = current.apparentTemperature,
    humidityPercent = current.relativeHumidity,
    windSpeedKmh = current.windSpeed,
    weatherCode = current.weatherCode,
    isDay = current.isDay == 1,
    observedAt = current.time,
)

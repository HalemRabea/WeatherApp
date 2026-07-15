package com.weatherapp.features.currentweather.data.repo

import com.weatherapp.core.model.CurrentWeather
import com.weatherapp.features.currentweather.data.mapping.toEntity
import com.weatherapp.features.currentweather.data.remote.OpenMeteoCurrentWeatherService
import com.weatherapp.features.currentweather.domain.repo.WeatherRepository
import javax.inject.Inject

class WeatherRepositoryImpl @Inject constructor(
    private val service: OpenMeteoCurrentWeatherService,
) : WeatherRepository {
    override suspend fun getCurrentWeather(latitude: Double, longitude: Double): CurrentWeather =
        service.getCurrentWeather(latitude = latitude, longitude = longitude).toEntity()
}

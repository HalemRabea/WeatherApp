package com.weatherapp.features.currentweather.domain.repo

import com.weatherapp.core.model.CurrentWeather

/** Repository interface only — the sibling `data` module provides `WeatherRepositoryImpl`. */
interface WeatherRepository {
    suspend fun getCurrentWeather(latitude: Double, longitude: Double): CurrentWeather
}

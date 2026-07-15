package com.weatherapp.features.forecast.domain.repo

import com.weatherapp.core.model.Forecast

interface ForecastRepository {
    suspend fun getForecast(latitude: Double, longitude: Double, locationName: String): Forecast
}

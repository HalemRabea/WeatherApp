package com.weatherapp.features.forecast.data.repo

import com.weatherapp.core.model.Forecast
import com.weatherapp.features.forecast.data.mapping.toEntity
import com.weatherapp.features.forecast.data.remote.OpenMeteoForecastService
import com.weatherapp.features.forecast.domain.repo.ForecastRepository
import javax.inject.Inject

class ForecastRepositoryImpl @Inject constructor(
    private val service: OpenMeteoForecastService,
) : ForecastRepository {
    override suspend fun getForecast(latitude: Double, longitude: Double, locationName: String): Forecast =
        service.getDailyForecast(latitude = latitude, longitude = longitude).toEntity(locationName)
}

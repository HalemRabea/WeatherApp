package com.weatherapp.features.forecast.domain.usecase

import com.weatherapp.core.model.Forecast
import com.weatherapp.features.forecast.domain.repo.ForecastRepository
import javax.inject.Inject

class GetForecastUseCase @Inject constructor(
    private val repository: ForecastRepository,
) {
    suspend operator fun invoke(latitude: Double, longitude: Double, locationName: String): Forecast =
        repository.getForecast(latitude, longitude, locationName)
}

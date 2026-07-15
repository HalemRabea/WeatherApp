package com.weatherapp.features.currentweather.domain.usecase

import com.weatherapp.core.model.CurrentWeather
import com.weatherapp.features.currentweather.domain.repo.WeatherRepository
import javax.inject.Inject

class GetCurrentWeatherUseCase @Inject constructor(
    private val repository: WeatherRepository,
) {
    suspend operator fun invoke(latitude: Double, longitude: Double): CurrentWeather =
        repository.getCurrentWeather(latitude, longitude)
}

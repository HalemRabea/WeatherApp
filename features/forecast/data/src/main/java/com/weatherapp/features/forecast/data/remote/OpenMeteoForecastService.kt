package com.weatherapp.features.forecast.data.remote

import com.weatherapp.features.forecast.data.response.DailyForecastResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface OpenMeteoForecastService {

    @GET("v1/forecast")
    suspend fun getDailyForecast(
        @Query("latitude") latitude: Double,
        @Query("longitude") longitude: Double,
        @Query("daily") daily: String =
            "weather_code,temperature_2m_max,temperature_2m_min,precipitation_probability_max",
        @Query("timezone") timezone: String = "auto",
    ): DailyForecastResponse
}

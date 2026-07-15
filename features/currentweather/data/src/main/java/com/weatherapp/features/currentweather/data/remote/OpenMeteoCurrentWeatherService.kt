package com.weatherapp.features.currentweather.data.remote

import com.weatherapp.features.currentweather.data.response.CurrentWeatherResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface OpenMeteoCurrentWeatherService {

    @GET("v1/forecast")
    suspend fun getCurrentWeather(
        @Query("latitude") latitude: Double,
        @Query("longitude") longitude: Double,
        @Query("current") current: String =
            "temperature_2m,relative_humidity_2m,apparent_temperature,is_day,weather_code,wind_speed_10m",
        @Query("timezone") timezone: String = "auto",
    ): CurrentWeatherResponse
}

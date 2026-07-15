package com.weatherapp.core.network

import javax.inject.Qualifier

/**
 * Two named Retrofit instances, mirroring the reference blueprint's default/@LoginRetrofit
 * pattern: Open-Meteo splits forecast data and geocoding across two base URLs.
 */
@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class ForecastApi

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class GeocodingApi

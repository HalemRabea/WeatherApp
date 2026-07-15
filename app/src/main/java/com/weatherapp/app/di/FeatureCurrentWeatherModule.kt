package com.weatherapp.app.di

import com.weatherapp.core.network.ForecastApi
import com.weatherapp.features.currentweather.data.remote.OpenMeteoCurrentWeatherService
import com.weatherapp.features.currentweather.data.repo.WeatherRepositoryImpl
import com.weatherapp.features.currentweather.domain.repo.WeatherRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

/**
 * :app is the composition root — feature modules only declare interfaces; the binding between
 * a repository interface and its implementation lives here, one file per feature, exactly as in
 * the reference blueprint's `di/FeatureXxxModule.kt` convention.
 */
@Module
@InstallIn(SingletonComponent::class)
abstract class FeatureCurrentWeatherBinds {
    @Binds
    @Singleton
    abstract fun bindWeatherRepository(impl: WeatherRepositoryImpl): WeatherRepository
}

@Module
@InstallIn(SingletonComponent::class)
object FeatureCurrentWeatherApi {
    @Provides
    @Singleton
    fun provideCurrentWeatherService(@ForecastApi retrofit: Retrofit): OpenMeteoCurrentWeatherService =
        retrofit.create(OpenMeteoCurrentWeatherService::class.java)
}

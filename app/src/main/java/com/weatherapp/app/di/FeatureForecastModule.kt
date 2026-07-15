package com.weatherapp.app.di

import com.weatherapp.core.network.ForecastApi
import com.weatherapp.features.forecast.data.remote.OpenMeteoForecastService
import com.weatherapp.features.forecast.data.repo.ForecastRepositoryImpl
import com.weatherapp.features.forecast.domain.repo.ForecastRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class FeatureForecastBinds {
    @Binds
    @Singleton
    abstract fun bindForecastRepository(impl: ForecastRepositoryImpl): ForecastRepository
}

@Module
@InstallIn(SingletonComponent::class)
object FeatureForecastApi {
    @Provides
    @Singleton
    fun provideForecastService(@ForecastApi retrofit: Retrofit): OpenMeteoForecastService =
        retrofit.create(OpenMeteoForecastService::class.java)
}

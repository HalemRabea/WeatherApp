package com.weatherapp.app.di

import com.weatherapp.core.network.GeocodingApi
import com.weatherapp.features.citysearch.data.remote.OpenMeteoGeocodingService
import com.weatherapp.features.citysearch.data.repo.CityRepositoryImpl
import com.weatherapp.features.citysearch.domain.repo.CityRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class FeatureCitySearchBinds {
    @Binds
    @Singleton
    abstract fun bindCityRepository(impl: CityRepositoryImpl): CityRepository
}

@Module
@InstallIn(SingletonComponent::class)
object FeatureCitySearchApi {
    @Provides
    @Singleton
    fun provideGeocodingService(@GeocodingApi retrofit: Retrofit): OpenMeteoGeocodingService =
        retrofit.create(OpenMeteoGeocodingService::class.java)
}

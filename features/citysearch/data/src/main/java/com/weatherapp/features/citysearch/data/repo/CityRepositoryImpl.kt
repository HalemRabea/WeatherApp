package com.weatherapp.features.citysearch.data.repo

import com.weatherapp.core.model.City
import com.weatherapp.features.citysearch.data.mapping.toEntity
import com.weatherapp.features.citysearch.data.remote.OpenMeteoGeocodingService
import com.weatherapp.features.citysearch.domain.repo.CityRepository
import javax.inject.Inject

class CityRepositoryImpl @Inject constructor(
    private val service: OpenMeteoGeocodingService,
) : CityRepository {
    override suspend fun searchCities(query: String): List<City> {
        if (query.isBlank()) return emptyList()
        return service.search(name = query).results.orEmpty().map { it.toEntity() }
    }
}

package com.weatherapp.features.citysearch.domain.repo

import com.weatherapp.core.model.City

interface CityRepository {
    suspend fun searchCities(query: String): List<City>
}

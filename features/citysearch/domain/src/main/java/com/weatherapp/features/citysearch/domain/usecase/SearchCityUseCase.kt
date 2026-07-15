package com.weatherapp.features.citysearch.domain.usecase

import com.weatherapp.core.model.City
import com.weatherapp.features.citysearch.domain.repo.CityRepository
import javax.inject.Inject

class SearchCityUseCase @Inject constructor(
    private val repository: CityRepository,
) {
    suspend operator fun invoke(query: String): List<City> = repository.searchCities(query)
}

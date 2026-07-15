package com.weatherapp.features.citysearch.data.mapping

import com.weatherapp.core.model.City
import com.weatherapp.features.citysearch.data.response.GeocodingResult

fun GeocodingResult.toEntity(): City = City(
    id = id,
    name = name,
    country = country,
    admin1 = admin1,
    latitude = latitude,
    longitude = longitude,
)

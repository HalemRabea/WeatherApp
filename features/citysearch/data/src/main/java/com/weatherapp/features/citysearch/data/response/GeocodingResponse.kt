package com.weatherapp.features.citysearch.data.response

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class GeocodingResponse(
    @SerialName("results") val results: List<GeocodingResult>? = null,
)

@Serializable
data class GeocodingResult(
    @SerialName("id") val id: Long,
    @SerialName("name") val name: String,
    @SerialName("country") val country: String,
    @SerialName("admin1") val admin1: String? = null,
    @SerialName("latitude") val latitude: Double,
    @SerialName("longitude") val longitude: Double,
)

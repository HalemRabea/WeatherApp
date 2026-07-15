package com.weatherapp.core.model

/** A geocoded place the user can pick as their weather location. */
data class City(
    val id: Long,
    val name: String,
    val country: String,
    val admin1: String?,
    val latitude: Double,
    val longitude: Double,
)

package com.weatherapp.features.citysearch.data.remote

import com.weatherapp.features.citysearch.data.response.GeocodingResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface OpenMeteoGeocodingService {

    @GET("v1/search")
    suspend fun search(
        @Query("name") name: String,
        @Query("count") count: Int = 10,
        @Query("language") language: String = "en",
        @Query("format") format: String = "json",
    ): GeocodingResponse
}

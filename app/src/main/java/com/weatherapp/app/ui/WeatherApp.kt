package com.weatherapp.app.ui

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.weatherapp.app.navigation.CitySearchDestination
import com.weatherapp.app.navigation.WeatherDetailDestination
import com.weatherapp.features.citysearch.presentation.CitySearchRoute

@Composable
fun WeatherApp() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = CitySearchDestination) {
        composable<CitySearchDestination> {
            CitySearchRoute(
                onCitySelected = { city ->
                    navController.navigate(
                        WeatherDetailDestination(
                            cityName = city.name,
                            country = city.country,
                            latitude = city.latitude,
                            longitude = city.longitude,
                        ),
                    )
                },
            )
        }

        composable<WeatherDetailDestination> { backStackEntry ->
            val destination: WeatherDetailDestination = backStackEntry.toRoute()
            WeatherDetailScreen(
                cityName = destination.cityName,
                country = destination.country,
                latitude = destination.latitude,
                longitude = destination.longitude,
                onBack = { navController.popBackStack() },
            )
        }
    }
}

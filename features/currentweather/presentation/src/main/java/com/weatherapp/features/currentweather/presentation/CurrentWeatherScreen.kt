package com.weatherapp.features.currentweather.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.weatherapp.core.common.ApiError
import com.weatherapp.core.common.ApiState
import com.weatherapp.core.designsystem.component.ErrorState
import com.weatherapp.core.designsystem.component.LoadingState
import com.weatherapp.core.model.CurrentWeather
import com.weatherapp.core.model.WeatherCondition

/** Navigator-facing entry point — the composable equivalent of the reference blueprint's XxxFragment. */
@Composable
fun CurrentWeatherRoute(
    latitude: Double,
    longitude: Double,
    locationName: String,
    modifier: Modifier = Modifier,
    viewModel: CurrentWeatherViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsState()

    LaunchedEffect(latitude, longitude) {
        viewModel.load(latitude, longitude)
    }

    CurrentWeatherScreen(
        state = state,
        locationName = locationName,
        onRetry = { viewModel.load(latitude, longitude) },
        modifier = modifier,
    )
}

@Composable
internal fun CurrentWeatherScreen(
    state: ApiState<CurrentWeather>,
    locationName: String,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(modifier = modifier.fillMaxSize()) { padding ->
        when (state) {
            is ApiState.Idle, is ApiState.Loading -> LoadingState(Modifier.padding(padding))
            is ApiState.Failure -> ErrorState(
                message = state.error.toMessage(),
                onRetry = onRetry,
                modifier = Modifier.padding(padding),
            )
            is ApiState.Success -> CurrentWeatherContent(
                weather = state.data,
                locationName = locationName,
                modifier = Modifier.padding(padding),
            )
        }
    }
}

@Composable
private fun CurrentWeatherContent(
    weather: CurrentWeather,
    locationName: String,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Text(text = locationName, style = MaterialTheme.typography.titleLarge)
        Text(
            text = "${weather.temperatureC.toInt()}°",
            style = MaterialTheme.typography.displayLarge,
        )
        Text(
            text = WeatherCondition.fromWmoCode(weather.weatherCode).name.replace('_', ' '),
            style = MaterialTheme.typography.bodyLarge,
        )
        Text(
            text = "Feels like ${weather.apparentTemperatureC.toInt()}°",
            style = MaterialTheme.typography.bodyMedium,
        )
        Text(
            text = "Humidity ${weather.humidityPercent}% · Wind ${weather.windSpeedKmh.toInt()} km/h",
            style = MaterialTheme.typography.bodyMedium,
        )
    }
}

private fun ApiError.toMessage(): String = when (this) {
    is ApiError.Network -> "Network error. Please try again."
    is ApiError.Timeout -> "Request timed out."
    is ApiError.NoConnectivity -> "No internet connection."
    is ApiError.Server -> "Server error ($code)."
    is ApiError.Unknown -> message ?: "Something went wrong."
}

package com.weatherapp.features.forecast.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.weatherapp.core.common.ApiState
import com.weatherapp.core.designsystem.component.ErrorState
import com.weatherapp.core.designsystem.component.LoadingState
import com.weatherapp.core.model.DailyForecast
import com.weatherapp.core.model.Forecast
import com.weatherapp.core.model.WeatherCondition

@Composable
fun ForecastRoute(
    latitude: Double,
    longitude: Double,
    locationName: String,
    modifier: Modifier = Modifier,
    viewModel: ForecastViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsState()

    LaunchedEffect(latitude, longitude) {
        viewModel.load(latitude, longitude, locationName)
    }

    Scaffold(modifier = modifier.fillMaxSize()) { padding ->
        when (state) {
            is ApiState.Idle, is ApiState.Loading -> LoadingState(Modifier.padding(padding))
            is ApiState.Failure -> ErrorState(
                message = "Couldn't load the forecast.",
                onRetry = { viewModel.load(latitude, longitude, locationName) },
                modifier = Modifier.padding(padding),
            )
            is ApiState.Success -> ForecastList(
                forecast = (state as ApiState.Success<Forecast>).data,
                modifier = Modifier.padding(padding),
            )
        }
    }
}

@Composable
private fun ForecastList(forecast: Forecast, modifier: Modifier = Modifier) {
    LazyColumn(modifier = modifier.fillMaxSize()) {
        items(forecast.days) { day -> ForecastRow(day) }
    }
}

@Composable
private fun ForecastRow(day: DailyForecast) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Text(text = day.date, style = MaterialTheme.typography.bodyLarge)
        Text(
            text = WeatherCondition.fromWmoCode(day.weatherCode).name.replace('_', ' '),
            style = MaterialTheme.typography.bodyMedium,
        )
        Text(
            text = "${day.minTemperatureC.toInt()}° / ${day.maxTemperatureC.toInt()}°",
            style = MaterialTheme.typography.bodyLarge,
        )
    }
    HorizontalDivider()
}

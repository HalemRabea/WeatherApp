package com.weatherapp.features.forecast.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.weatherapp.core.common.ApiState
import com.weatherapp.core.common.executeApi
import com.weatherapp.core.model.Forecast
import com.weatherapp.features.forecast.domain.usecase.GetForecastUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ForecastViewModel @Inject constructor(
    private val getForecast: GetForecastUseCase,
) : ViewModel() {

    private val _state = MutableStateFlow<ApiState<Forecast>>(ApiState.Idle)
    val state: StateFlow<ApiState<Forecast>> = _state

    fun load(latitude: Double, longitude: Double, locationName: String) {
        viewModelScope.launch {
            _state.executeApi { getForecast(latitude, longitude, locationName) }
        }
    }
}

package com.weatherapp.features.currentweather.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.weatherapp.core.common.ApiState
import com.weatherapp.core.common.executeApi
import com.weatherapp.core.model.CurrentWeather
import com.weatherapp.features.currentweather.domain.usecase.GetCurrentWeatherUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CurrentWeatherViewModel @Inject constructor(
    private val getCurrentWeather: GetCurrentWeatherUseCase,
) : ViewModel() {

    private val _state = MutableStateFlow<ApiState<CurrentWeather>>(ApiState.Idle)
    val state: StateFlow<ApiState<CurrentWeather>> = _state

    fun load(latitude: Double, longitude: Double) {
        viewModelScope.launch {
            _state.executeApi { getCurrentWeather(latitude, longitude) }
        }
    }
}

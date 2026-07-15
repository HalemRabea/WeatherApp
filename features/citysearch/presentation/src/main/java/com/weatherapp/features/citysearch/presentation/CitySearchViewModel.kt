package com.weatherapp.features.citysearch.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.weatherapp.core.common.ApiState
import com.weatherapp.core.common.executeApi
import com.weatherapp.core.model.City
import com.weatherapp.features.citysearch.domain.usecase.SearchCityUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import javax.inject.Inject

@OptIn(FlowPreview::class)
@HiltViewModel
class CitySearchViewModel @Inject constructor(
    private val searchCity: SearchCityUseCase,
) : ViewModel() {

    private val _query = MutableStateFlow("")
    val query: StateFlow<String> = _query

    private val _state = MutableStateFlow<ApiState<List<City>>>(ApiState.Idle)
    val state: StateFlow<ApiState<List<City>>> = _state

    init {
        _query
            .debounce(300)
            .distinctUntilChanged()
            .onEach { text ->
                if (text.isBlank()) {
                    _state.value = ApiState.Idle
                } else {
                    _state.executeApi { searchCity(text) }
                }
            }
            .launchIn(viewModelScope)
    }

    fun onQueryChange(text: String) {
        _query.value = text
    }
}

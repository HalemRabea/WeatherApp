package com.weatherapp.core.common

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update

/**
 * Runs a suspending use-case call and pushes Loading/Success/Failure into the given
 * MutableStateFlow<ApiState<T>>. Equivalent to `BaseViewModel.executeApi` in the reference
 * blueprint, adapted from LiveData to StateFlow.
 */
suspend fun <T> MutableStateFlow<ApiState<T>>.executeApi(block: suspend () -> T) {
    update { ApiState.Loading }
    runCatching { block() }
        .onSuccess { data -> update { ApiState.Success(data) } }
        .onFailure { throwable -> update { ApiState.Failure(ErrorHandler.map(throwable)) } }
}

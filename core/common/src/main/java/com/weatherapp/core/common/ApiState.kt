package com.weatherapp.core.common

/**
 * Sealed UI state every feature ViewModel exposes, mirroring the ApiState pattern from the
 * reference blueprint but expressed with StateFlow/Compose instead of LiveData/Views.
 */
sealed class ApiState<out T> {
    data object Idle : ApiState<Nothing>()
    data object Loading : ApiState<Nothing>()
    data class Success<out T>(val data: T) : ApiState<T>()
    data class Failure(val error: ApiError) : ApiState<Nothing>()
}

sealed class ApiError {
    data object Network : ApiError()
    data object Timeout : ApiError()
    data object NoConnectivity : ApiError()
    data class Server(val code: Int, val message: String?) : ApiError()
    data class Unknown(val message: String?) : ApiError()
}

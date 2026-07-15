package com.weatherapp.core.common

import kotlinx.coroutines.CancellationException
import retrofit2.HttpException
import java.io.IOException
import java.net.SocketTimeoutException

/** Centralized throwable -> ApiError mapping, shared by every feature repository/ViewModel. */
object ErrorHandler {
    fun map(throwable: Throwable): ApiError = when (throwable) {
        is CancellationException -> throw throwable
        is SocketTimeoutException -> ApiError.Timeout
        is HttpException -> ApiError.Server(throwable.code(), throwable.message())
        is IOException -> ApiError.NoConnectivity
        else -> ApiError.Unknown(throwable.message)
    }
}

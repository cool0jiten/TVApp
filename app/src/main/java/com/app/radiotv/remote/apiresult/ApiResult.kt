package com.app.radiotv.remote.apiresult


sealed interface ApiResult<T : Any>

/**
 * Denotes API success
 */
data class ApiSuccess<T : Any>(val data: T) : ApiResult<T>

/**
 * Denotes error while making an API call
 */
data class ApiError<T : Any>(val code: Int, val message: String?) : ApiResult<T>

/**
 * Denotes exception generated while making an API call
 */
data class ApiException<T : Any>(val exception: Throwable) : ApiResult<T>

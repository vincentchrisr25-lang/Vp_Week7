package com.example.vp_week7.Soal1.util

import retrofit2.Response

sealed class ApiResult<out T> {
    data class Success<T>(val data: T) : ApiResult<T>()
    data class Error(val message: String) : ApiResult<Nothing>()
}

suspend fun <T> safeApiCall(apiCall: suspend () -> Response<T>): ApiResult<T> {
    return try {
        val response = apiCall()
        if (response.isSuccessful) {
            val bodyData = response.body()
            if (bodyData != null) {
                ApiResult.Success(bodyData)
            } else {
                ApiResult.Error("Empty response data")
            }
        } else {
            ApiResult.Error("HTTP " + response.code().toString())
        }
    } catch (exception: Exception) {
        ApiResult.Error(exception.localizedMessage ?: "Unknown Error")
    }
}

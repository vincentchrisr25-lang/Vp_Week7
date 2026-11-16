package com.example.vp_week7.Soal2.data.remote

import okhttp3.Interceptor
import okhttp3.Response

class ApiKeyInterceptor(private val apiKey: String) : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val currentRequest = chain.request()
        val updatedRequest = currentRequest.newBuilder()
            .header("X-API-KEY", apiKey)
            .build()
        return chain.proceed(updatedRequest)
    }
}

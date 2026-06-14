package com.upcycleconnect.app.data.api

import com.upcycleconnect.app.data.local.TokenDataStore
import kotlinx.coroutines.runBlocking
import okhttp3.Interceptor
import okhttp3.Response
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthInterceptor @Inject constructor(
    private val tokenDataStore: TokenDataStore
) : Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {
        val original = chain.request()
        val (token, deviceId) = runBlocking {
            Pair(tokenDataStore.tokenOnce(), tokenDataStore.deviceIdOnce())
        }

        val builder = original.newBuilder()
            .header("Accept", "application/json")
            .header("X-Device-ID", deviceId)
        if (!token.isNullOrBlank()) builder.header("Authorization", "Bearer $token")
        val request = builder.build()

        val response = chain.proceed(request)

        if (response.code == 401 && !token.isNullOrBlank()) {
            SessionEvents.emit(SessionEvent.Unauthorized)
        }

        return response
    }
}

package com.upcycleconnect.app

import android.app.Application
import coil.Coil
import coil.ImageLoader
import com.onesignal.OneSignal
import com.onesignal.debug.LogLevel
import dagger.hilt.android.HiltAndroidApp
import okhttp3.OkHttpClient
import javax.inject.Inject

@HiltAndroidApp
class UpcycleConnectApp : Application() {

    @Inject lateinit var okHttpClient: OkHttpClient

    override fun onCreate() {
        super.onCreate()
        OneSignal.Debug.logLevel = LogLevel.NONE
        OneSignal.initWithContext(this, ONESIGNAL_APP_ID)
        Coil.setImageLoader(
            ImageLoader.Builder(this)
                .okHttpClient(okHttpClient)
                .crossfade(true)
                .build()
        )
    }

    companion object {
        const val ONESIGNAL_APP_ID = "a6434711-4a9d-42d8-a3cd-aa4c805bf252"
    }
}

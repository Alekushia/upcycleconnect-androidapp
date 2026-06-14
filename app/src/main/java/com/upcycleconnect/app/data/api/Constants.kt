package com.upcycleconnect.app.data.api

object Constants {

    const val BASE_URL = "https://upcycleconnect.xyz/"

    const val ASSETS_ORIGIN = "https://upcycleconnect.xyz"

    fun resolveImageUrl(path: String?): String? {
        if (path.isNullOrBlank()) return null
        return when {
            path.startsWith("http://") || path.startsWith("https://") -> path
            path.startsWith("/") -> "$ASSETS_ORIGIN$path"
            else -> "$ASSETS_ORIGIN/$path"
        }
    }
}

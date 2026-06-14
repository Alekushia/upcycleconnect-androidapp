package com.upcycleconnect.app.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import java.util.UUID
import androidx.datastore.preferences.preferencesDataStore
import com.google.gson.Gson
import com.upcycleconnect.app.data.model.UserDto
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "upcycle_session")

@Singleton
class TokenDataStore @Inject constructor(
    private val context: Context,
    private val gson: Gson
) {

    private object Keys {
        val TOKEN = stringPreferencesKey("token")
        val USER_ID = intPreferencesKey("user_id")
        val USER_JSON = stringPreferencesKey("user_json")
        val DEVICE_ID = stringPreferencesKey("device_id")
    }

    val token: Flow<String?> = context.dataStore.data.map { it[Keys.TOKEN] }

    val cachedUser: Flow<UserDto?> = context.dataStore.data.map { prefs ->
        prefs[Keys.USER_JSON]?.let { runCatching { gson.fromJson(it, UserDto::class.java) }.getOrNull() }
    }

    suspend fun tokenOnce(): String? = token.first()

    suspend fun deviceIdOnce(): String {
        val prefs = context.dataStore.data.first()
        val existing = prefs[Keys.DEVICE_ID]
        if (existing != null) return existing
        val newId = UUID.randomUUID().toString()
        context.dataStore.edit { it[Keys.DEVICE_ID] = newId }
        return newId
    }

    suspend fun saveSession(token: String, user: UserDto) {
        context.dataStore.edit { prefs ->
            prefs[Keys.TOKEN] = token
            prefs[Keys.USER_ID] = user.id
            prefs[Keys.USER_JSON] = gson.toJson(user)
        }
    }

    suspend fun saveUser(user: UserDto) {
        context.dataStore.edit { prefs ->
            prefs[Keys.USER_ID] = user.id
            prefs[Keys.USER_JSON] = gson.toJson(user)
        }
    }

    suspend fun clear() {
        context.dataStore.edit { it.clear() }
    }
}

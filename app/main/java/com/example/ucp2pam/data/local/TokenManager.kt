package com.example.ucp2pam.data.local

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "ternaku_prefs")

class TokenManager(context: Context) {

    private val appContext = context.applicationContext
    private val tokenKey = stringPreferencesKey("jwt_token")
    private val usernameKey = stringPreferencesKey("username")

    val token: Flow<String?> = appContext.dataStore.data.map { it[tokenKey] }
    val username: Flow<String?> = appContext.dataStore.data.map { it[usernameKey] }

    suspend fun save(token: String, username: String) {
        appContext.dataStore.edit {
            it[tokenKey] = token
            it[usernameKey] = username
        }
    }

    suspend fun clear() {
        appContext.dataStore.edit { it.clear() }
    }
}


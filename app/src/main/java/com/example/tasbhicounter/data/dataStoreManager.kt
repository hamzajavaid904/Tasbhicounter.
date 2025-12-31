package com.example.tasbhicounter.data

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

// Extension property MUST be outside the class
private val Context.dataStore by preferencesDataStore(name = "settings")

class dataStoreManager(private val context: Context) {

    private val HAS_SEEN_ONBOARDING = booleanPreferencesKey("has_seen_onboarding")

    val hasseenonboarding: Flow<Boolean> = context.dataStore.data.map { preferences -> preferences[HAS_SEEN_ONBOARDING] ?: false }

    suspend fun saveOnboardingSeen(hasSeen: Boolean) {
        context.dataStore.edit { settings ->
            settings[HAS_SEEN_ONBOARDING] = hasSeen
        }
    }
}

package com.example.nomozapp.View.Settings

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class DataStoreManager @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val Context.dataStore by preferencesDataStore("settings")

    companion object {
        val SELECTED_REGION = stringPreferencesKey("selected_region")
    }

    val selectedRegion: Flow<String> = context.dataStore.data
        .map { prefs ->
            prefs[SELECTED_REGION] ?: "Tashkent" // default qiymat
        }

    suspend fun saveSelectedRegion(region: String) {
        context.dataStore.edit { prefs ->
            prefs[SELECTED_REGION] = region
        }
    }


    private val Context.dataStore1 by preferencesDataStore("settings_prefs")

    private object Keys {
        val DARK_MODE = booleanPreferencesKey("dark_mode")
    }

    private val appContext = context.applicationContext

    val isDarkMode: Flow<Boolean> = appContext.dataStore1.data.map { prefs ->
        prefs[Keys.DARK_MODE] ?: false
    }

    suspend fun setDarkMode(enabled: Boolean) {
        appContext.dataStore1.edit { prefs ->
            prefs[Keys.DARK_MODE] = enabled
        }
    }

}

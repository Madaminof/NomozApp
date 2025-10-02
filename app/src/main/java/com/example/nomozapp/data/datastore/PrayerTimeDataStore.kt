package com.example.nomozapp.data.datastore

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.nomozapp.data.api.PrayerTimeResponse
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import javax.inject.Inject
import javax.inject.Singleton

// Extension DataStore
private val Context.prayerTimeDataStore: DataStore<Preferences> by preferencesDataStore(name = "prayer_times")

@Singleton
class PrayerTimeDataStore @Inject constructor(
    @ApplicationContext private val context: Context
) {
    companion object {
        private val PRAYER_TIME_KEY = stringPreferencesKey("prayer_time_json")
    }

    private val json = Json { ignoreUnknownKeys = true }

    // ✅ Saqlash
    suspend fun savePrayerTimes(response: PrayerTimeResponse) {
        val jsonString = json.encodeToString(response)
        context.prayerTimeDataStore.edit { prefs ->
            prefs[PRAYER_TIME_KEY] = jsonString
        }
    }

    // ✅ O‘qish
    fun getPrayerTimes(): Flow<PrayerTimeResponse?> {
        return context.prayerTimeDataStore.data.map { prefs ->
            prefs[PRAYER_TIME_KEY]?.let { jsonString ->
                try {
                    json.decodeFromString<PrayerTimeResponse>(jsonString)
                } catch (e: Exception) {
                    e.printStackTrace()
                    null
                }
            }
        }
    }
}

package com.example.nomozapp.data.repository

import android.content.Context
import com.example.nomozapp.data.api.PrayerTimeApi
import com.example.nomozapp.data.api.PrayerTimeResponse
import com.example.nomozapp.data.datastore.PrayerTimeDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull
import javax.inject.Inject

class PrayerTimeRepository @Inject constructor(
    private val api: PrayerTimeApi,
    private val dataStore: PrayerTimeDataStore,
    @ApplicationContext private val context: Context
) {

    // 🔹 Cache ni Flow sifatida olish
    fun getCachedPrayerTimes(): Flow<PrayerTimeResponse?> {
        return dataStore.getPrayerTimes()
    }

    // 🔹 Offline-first variant
    suspend fun getPrayerTimes(
        city: String,
        country: String,
        method: Int = 2
    ): PrayerTimeResponse? {
        return try {
            // Internetdan olish
            val response = api.getPrayerTimes(city, country, method)
            // ✅ Cache ga saqlash
            dataStore.savePrayerTimes(response)
            response
        } catch (e: Exception) {
            e.printStackTrace()
            // ❌ Internet yo‘q → cache qaytariladi
            dataStore.getPrayerTimes().firstOrNull()
        }
    }
}

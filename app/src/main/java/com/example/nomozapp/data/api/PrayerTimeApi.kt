package com.example.nomozapp.data.api
import retrofit2.http.GET
import retrofit2.http.Query

interface PrayerTimeApi {
    @GET("timingsByCity")
    suspend fun getPrayerTimes(
        @Query("city") city: String,
        @Query("country") country: String,
        @Query("method") method: Int = 2
    ): PrayerTimeResponse
}

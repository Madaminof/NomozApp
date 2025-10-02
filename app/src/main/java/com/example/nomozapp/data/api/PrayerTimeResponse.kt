package com.example.nomozapp.data.api

import kotlinx.serialization.Serializable

@Serializable
data class PrayerTimeResponse(
    val data: Data
) {
    @Serializable
    data class Data(
        val timings: Timings,
        val date: DateInfo
    )

    @Serializable
    data class Timings(
        val Fajr: String,
        val Sunrise: String,
        val Dhuhr: String,
        val Asr: String,
        val Maghrib: String,
        val Isha: String
    )

    @Serializable
    data class DateInfo(
        val readable: String,
        val timestamp: String
    )
}

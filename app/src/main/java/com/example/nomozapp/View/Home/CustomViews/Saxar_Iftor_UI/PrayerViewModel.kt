package com.example.composeapp

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.batoulapps.adhan.CalculationMethod
import com.batoulapps.adhan.Coordinates
import com.batoulapps.adhan.Madhab
import com.batoulapps.adhan.PrayerTimes
import com.batoulapps.adhan.data.DateComponents
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import java.util.TimeZone

class PrayerViewModel : ViewModel() {

    private val _saharlik = mutableStateOf("")
    val saharlik: State<String> = _saharlik

    private val _iftorlik = mutableStateOf("")
    val iftorlik: State<String> = _iftorlik

    init {
        loadPrayerTimes()
    }

    private fun loadPrayerTimes() {
        // Toshkent koordinatalari
        val coordinates = Coordinates(41.2995, 69.2401)

        // Hisoblash metodi
        var params = CalculationMethod.MUSLIM_WORLD_LEAGUE.parameters
        params.madhab = Madhab.SHAFI

        // Bugungi sana (DateComponents)
        val calendar = Calendar.getInstance()
        val dateComponents = DateComponents(
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH) + 1, // 0-based bo‘lgani uchun +1
            calendar.get(Calendar.DAY_OF_MONTH)
        )

        // Namoz vaqtlarini olish
        val prayerTimes = PrayerTimes(coordinates, dateComponents, params)

        // Format
        val formatter = SimpleDateFormat("HH:mm", Locale.getDefault()).apply {
            timeZone = TimeZone.getDefault()
        }

        // Saharlik = Bomdod, Iftorlik = Shom
        _saharlik.value = formatter.format(prayerTimes.fajr)
        _iftorlik.value = formatter.format(prayerTimes.maghrib)
    }
}

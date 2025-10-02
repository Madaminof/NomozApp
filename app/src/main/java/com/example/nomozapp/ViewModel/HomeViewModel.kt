package com.example.nomozapp.ViewModel

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.nomozapp.data.api.PrayerTimeResponse
import com.example.nomozapp.data.repository.PrayerTimeRepository
import com.example.nomozapp.View.Notification.PrayerNotificationHelper
import com.example.nomozapp.data.datastore.PrayerTimeDataStore
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import java.time.LocalTime
import java.time.format.DateTimeFormatter
import java.util.*
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repository: PrayerTimeRepository,
    private val dataStore: PrayerTimeDataStore
) : ViewModel() {

    private val _prayerTimes = MutableStateFlow<PrayerTimeResponse?>(null)
    val prayerTimes: StateFlow<PrayerTimeResponse?> = _prayerTimes

    init {
        // ✅ Cached ma’lumotni o‘qish
        viewModelScope.launch {
            dataStore.getPrayerTimes().collectLatest { cached ->
                if (cached != null) {
                    _prayerTimes.value = cached
                }
            }
        }
    }

    @RequiresApi(Build.VERSION_CODES.O)
    fun getNextPrayer(timings: PrayerTimeResponse.Timings): Pair<String, String> {
        val formatter = DateTimeFormatter.ofPattern("HH:mm")

        // ⏰ "05:12 (GMT)" → "05:12"
        fun clean(time: String) = time.split(" ")[0]

        val prayers = listOf(
            "Bomdod" to LocalTime.parse(clean(timings.Fajr), formatter),
            "Quyosh chiqishi" to LocalTime.parse(clean(timings.Sunrise), formatter),
            "Peshin" to LocalTime.parse(clean(timings.Dhuhr), formatter),
            "Asr" to LocalTime.parse(clean(timings.Asr), formatter),
            "Shom" to LocalTime.parse(clean(timings.Maghrib), formatter),
            "Xufton" to LocalTime.parse(clean(timings.Isha), formatter),
        )

        val now = LocalTime.now()
        return prayers.firstOrNull { now.isBefore(it.second) }
            ?.let { it.first to it.second.format(formatter) }
            ?: ("Bomdod" to clean(timings.Fajr)) // agar hammasi o‘tib ketgan bo‘lsa
    }

    fun loadPrayerTimes(city: String, country: String, context: android.content.Context) {
        viewModelScope.launch {
            try {
                val response = repository.getPrayerTimes(city, country)
                _prayerTimes.value = response

                // ✅ Cache saqlash
                response?.let { dataStore.savePrayerTimes(it) }

                // 🔔 Notification channel
                PrayerNotificationHelper.createNotificationChannel(context)

                // ⏰ Namoz vaqtlari uchun eslatma
                response?.data?.timings?.let { timings ->
                    val prayerMap = mapOf(
                        "Bomdod" to timings.Fajr,
                        "Quyosh chiqishi" to timings.Sunrise,
                        "Peshin" to timings.Dhuhr,
                        "Asr" to timings.Asr,
                        "Shom" to timings.Maghrib,
                        "Xufton" to timings.Isha
                    )

                    val now = Calendar.getInstance()

                    prayerMap.forEach { (name, timeStr) ->
                        val cleanTime = timeStr.split(" ")[0] // faqat "HH:mm"
                        val parts = cleanTime.split(":").map { it.toInt() }

                        val cal = Calendar.getInstance().apply {
                            set(Calendar.HOUR_OF_DAY, parts[0])
                            set(Calendar.MINUTE, parts[1])
                            set(Calendar.SECOND, 0)
                            set(Calendar.MILLISECOND, 0)
                        }

                        if (cal.timeInMillis > now.timeInMillis) {
                            PrayerNotificationHelper.schedulePrayerNotification(
                                context,
                                cal.timeInMillis,
                                name
                            )
                        }
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
                // ❌ Internet yo‘q → cache ishlatiladi
            }
        }
    }
}

package com.example.nomozapp.data.repository.hadisRepository

import android.content.Context
import com.example.composeapp.R
import com.example.nomozapp.data.db.hadisDb.Hadith
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import dagger.hilt.android.qualifiers.ApplicationContext
import java.io.InputStreamReader
import java.util.Calendar
import javax.inject.Inject

class HadithRepository @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private var cachedList: List<Hadith>? = null
    private fun loadFromRaw(): List<Hadith> {
        val input = context.resources.openRawResource(R.raw.hadis) // res/raw/hadis.json
        val reader = InputStreamReader(input, Charsets.UTF_8)
        val type = object : TypeToken<List<Hadith>>() {}.type
        val list: List<Hadith> = Gson().fromJson(reader, type)
        reader.close()
        return list
    }

    private fun ensureLoaded() {
        if (cachedList == null) {
            cachedList = loadFromRaw()
        }
    }

    fun getTodayHadith(): Hadith? {
        ensureLoaded()
        val list = cachedList ?: return null
        if (list.isEmpty()) return null

        val today = Calendar.getInstance().get(Calendar.DAY_OF_MONTH) // 1–31
        val index = (today - 1) % list.size  // 0–29
        return list[index]
    }
}

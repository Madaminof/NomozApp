package com.example.nomozapp.View.Home.CustomViews.Tasbeh

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TasbehViewmodel @Inject constructor(
    private val dataStore: DataStore<Preferences>
) : ViewModel() {

    private val TASBEH_KEY = intPreferencesKey("tasbeh_counter")

    private val _countTasbeh = MutableStateFlow(0)
    val countTasbeh: StateFlow<Int> = _countTasbeh

    init {
        viewModelScope.launch {
            dataStore.data.collect { prefs ->
                _countTasbeh.value = prefs[TASBEH_KEY] ?: 0
            }
        }
    }

    fun increment() {
        _countTasbeh.value++
        saveCount(_countTasbeh.value)
    }

    fun reset() {
        _countTasbeh.value = 0
        saveCount(0)
    }

    private fun saveCount(value: Int) {
        viewModelScope.launch {
            dataStore.edit { prefs ->
                prefs[TASBEH_KEY] = value
            }
        }
    }
}

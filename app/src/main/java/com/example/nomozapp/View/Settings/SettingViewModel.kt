package com.example.nomozapp.View.Settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class SettingViewModel @Inject constructor(
    private val dataStoreManager: DataStoreManager,
    private val dataStore1: DataStoreManager

) : ViewModel() {

    val selectedRegion: StateFlow<String> = dataStoreManager.selectedRegion
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), "Tashkent")

    fun saveSelectedRegion(region: String) {
        viewModelScope.launch {
            dataStoreManager.saveSelectedRegion(region)
        }
    }


    val isDarkMode: StateFlow<Boolean> = dataStore1.isDarkMode.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        false
    )

    fun setDarkMode(enabled: Boolean) {
        viewModelScope.launch {
            dataStore1.setDarkMode(enabled)
        }
    }
}

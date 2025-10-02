package com.example.nomozapp.ViewModel


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.nomozapp.data.db.hadisDb.Hadith
import com.example.nomozapp.data.repository.hadisRepository.HadithRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class HadithViewModel @Inject constructor(
    private val repository: HadithRepository
) : ViewModel() {

    private val _hadith = MutableStateFlow<Hadith?>(null)
    val hadith: StateFlow<Hadith?> = _hadith

    init {
        loadTodayHadith()
    }

    fun loadTodayHadith() {
        viewModelScope.launch {
            _hadith.value = repository.getTodayHadith()
        }
    }
}

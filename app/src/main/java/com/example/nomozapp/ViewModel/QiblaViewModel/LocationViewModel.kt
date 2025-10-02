package com.example.nomozapp.ViewModel.QiblaViewModel

import android.annotation.SuppressLint
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

import android.app.Application
import android.location.Location
import androidx.lifecycle.AndroidViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

@HiltViewModel
class LocationViewModel @Inject constructor(
    application: Application
) : AndroidViewModel(application) {

    private val fusedLocationClient: FusedLocationProviderClient =
        LocationServices.getFusedLocationProviderClient(application)

    // ✅ StateFlow bo‘lishi va initial qiymat null
    private val _userLocation = MutableStateFlow<Location?>(null)
    val userLocation: StateFlow<Location?> = _userLocation

    @SuppressLint("MissingPermission")
    fun fetchLocation() {
        fusedLocationClient.lastLocation.addOnSuccessListener { location ->
            if (location != null) {
                _userLocation.value = location
            } else {
                // Agar lastLocation null bo‘lsa, aktiv update qilamiz
                val request = com.google.android.gms.location.LocationRequest.Builder(
                    com.google.android.gms.location.Priority.PRIORITY_HIGH_ACCURACY,
                    2000L
                ).build()

                fusedLocationClient.requestLocationUpdates(
                    request,
                    object : com.google.android.gms.location.LocationCallback() {
                        override fun onLocationResult(result: com.google.android.gms.location.LocationResult) {
                            if (result.locations.isNotEmpty()) {
                                _userLocation.value = result.lastLocation
                                fusedLocationClient.removeLocationUpdates(this)
                            }
                        }
                    },
                    null
                )
            }
        }
    }


}

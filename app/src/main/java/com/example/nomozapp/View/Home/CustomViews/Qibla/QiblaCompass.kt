package com.example.nomozapp.View.Home.CustomViews.Qibla

import android.location.Location
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.draw.rotate
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Navigation
import kotlin.math.*
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.nomozapp.ViewModel.QiblaViewModel.CompassViewModel
import android.content.Context
import android.location.LocationManager
import android.net.ConnectivityManager
import android.net.NetworkCapabilities

// QiblaCompass.kt
@Composable
fun QiblaCompass(
    viewModel: CompassViewModel = hiltViewModel(),
    location: Location
) {
    val azimuth by viewModel.azimuth

    DisposableEffect(Unit) {
        viewModel.startListening()
        onDispose { viewModel.stopListening() }
    }

    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier.fillMaxSize()
    ) {
        val qiblaBearing = calculateQiblaDirection(location.latitude, location.longitude)
        val direction = (qiblaBearing - azimuth + 360) % 360

        Icon(
            imageVector = Icons.Default.Navigation,
            contentDescription = "Qibla",
            modifier = Modifier
                .size(250.dp)
                .rotate(direction),
            tint = Color.Red
        )
    }
}

fun calculateQiblaDirection(lat: Double, lng: Double): Float {
    val kaabaLat = Math.toRadians(21.4225)
    val kaabaLng = Math.toRadians(39.8262)

    val userLatRad = Math.toRadians(lat)
    val userLngRad = Math.toRadians(lng)

    val longDiff = kaabaLng - userLngRad

    val y = sin(longDiff) * cos(kaabaLat)
    val x = cos(userLatRad) * sin(kaabaLat) -
            sin(userLatRad) * cos(kaabaLat) * cos(longDiff)

    val bearing = (Math.toDegrees(atan2(y, x)).toFloat() + 360) % 360
    return bearing
}


package com.example.nomozapp.View.Home.CustomViews.Qibla


import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.*
import androidx.hilt.navigation.compose.hiltViewModel
import android.Manifest
import android.content.pm.PackageManager
import androidx.core.app.ActivityCompat
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.ui.platform.LocalContext
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.compose.foundation.Image
import androidx.compose.ui.graphics.Color
import com.example.nomozapp.ViewModel.QiblaViewModel.CompassViewModel
import com.example.nomozapp.ViewModel.QiblaViewModel.LocationViewModel
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.ui.graphics.Brush
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.composeapp.R

@Composable
fun QiblaScreen(
    locationViewModel: LocationViewModel = hiltViewModel(),
    compassViewModel: CompassViewModel = hiltViewModel(),
    colors: ColorScheme
) {
    val colorS = MaterialTheme.colorScheme
    val context = LocalContext.current
    val userLocation by locationViewModel.userLocation.collectAsState()

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions()
    ) { permissions ->
        if (permissions[Manifest.permission.ACCESS_FINE_LOCATION] == true) {
            locationViewModel.fetchLocation()
        }
    }

    LaunchedEffect(Unit) {
        if (ActivityCompat.checkSelfPermission(
                context,
                Manifest.permission.ACCESS_FINE_LOCATION
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            permissionLauncher.launch(
                arrayOf(
                    Manifest.permission.ACCESS_FINE_LOCATION,
                    Manifest.permission.ACCESS_COARSE_LOCATION
                )
            )
        } else {
            locationViewModel.fetchLocation()
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {

        Image(
            painter = painterResource(id = R.drawable.image6), // sizning rasmingiz
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.matchParentSize()
        )

        // 🔹 Gradient overlay (ustiga yarim tuman effekt berish uchun)
        Box(
            modifier = Modifier
                .matchParentSize()
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            colorS.surface.copy(alpha = 0.4f),
                            colorS.surface.copy(alpha = 0.6f)
                        ),
                        startY = 0f,
                        endY = Float.POSITIVE_INFINITY
                    )
                )
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()          // 🔹 Ekranni to‘liq egallaydi
                    .padding(16.dp),        // 🔹 Ichki bo‘sh joy
                contentAlignment = Alignment.Center // 🔹 Endi Card markazda bo‘ladi
            ) {
                Card(
                    modifier = Modifier
                        .width(320.dp)
                        .height(320.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceContainerLow.copy(alpha = 0.2f)
                    ),
                    shape = RoundedCornerShape(24.dp), // 🔹 chiroyli burchak
                    elevation = CardDefaults.cardElevation(0.dp) // 🔹 soya
                ) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        if (userLocation != null) {
                            QiblaCompass(
                                viewModel = compassViewModel,
                                location = userLocation!!
                            )
                        } else {
                            Text("Lokatsiya olinmadi", color = Color.Red)
                        }
                    }
                }
            }

        }
    }
}

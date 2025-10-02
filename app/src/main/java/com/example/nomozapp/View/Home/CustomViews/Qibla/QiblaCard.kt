package com.example.nomozapp.View.Home.CustomViews.Qibla


import android.content.Context
import android.location.Location
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.Box
import androidx.compose.material3.CardDefaults
import androidx.compose.foundation.layout.height
import androidx.compose.material3.ElevatedCard
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.material3.*
import androidx.compose.ui.unit.dp
import androidx.compose.material.icons.Icons
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.filled.Navigation
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color


import android.location.LocationManager
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.filled.CompassCalibration
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import com.example.composeapp.R
import kotlinx.coroutines.launch

// 🔹 Helper funksiyalar
fun isGpsEnabled(context: Context): Boolean {
    val locationManager = context.getSystemService(Context.LOCATION_SERVICE) as LocationManager
    return locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER)
}

fun isInternetAvailable(context: Context): Boolean {
    val cm = context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
    val network = cm.activeNetwork ?: return false
    val capabilities = cm.getNetworkCapabilities(network) ?: return false
    return capabilities.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) ||
            capabilities.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR)
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QiblaCard(
    modifier: Modifier = Modifier,
    onNavigate: () -> Unit
) {
    val context = LocalContext.current

    // GPS va Internet tekshiruvi
    val gpsEnabled by remember { mutableStateOf(isGpsEnabled(context)) }
    val internetAvailable by remember { mutableStateOf(isInternetAvailable(context)) }

    val interactionSource = remember { MutableInteractionSource() }


    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        ElevatedCard(
            modifier = modifier
                .width(170.dp)
                .height(100.dp)
                .clickable(
                    interactionSource = interactionSource,
                    indication = null  // 🔹 Soyani o‘chiradi
                ) {

                    if (gpsEnabled && internetAvailable) {
                        onNavigate()
                    } else {
                        // ❗ Toast chaqirish
                        val message = when {
                            !gpsEnabled && !internetAvailable -> "GPS va internetni yoqing"
                            !gpsEnabled -> "GPS yoqilmagan"
                            !internetAvailable -> "Internet yo‘q"
                            else -> "Noma’lum xato"
                        }
                        android.widget.Toast.makeText(context, message, android.widget.Toast.LENGTH_SHORT).show()
                    }
                },
            colors = CardDefaults.cardColors(
                containerColor = if (gpsEnabled && internetAvailable)
                    MaterialTheme.colorScheme.surfaceContainerLow.copy(0.2f)
                else
                    Color.Gray.copy(alpha = 0.3f)
            ),
            elevation = CardDefaults.elevatedCardElevation(0.dp),
            shape = RoundedCornerShape(16.dp)
        ) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                // 🔹 JPG rasm ishlatish
                Image(
                    painter = painterResource(id = R.drawable.compass),
                    contentDescription = "Qibla Compass",
                    modifier = Modifier.size(75.dp),
                    colorFilter = ColorFilter.tint(MaterialTheme.colorScheme.onPrimary)

                )
            }
        }
    }
}

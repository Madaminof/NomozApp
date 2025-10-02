package com.example.nomozapp.View.Home

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.CardDefaults
import androidx.compose.foundation.layout.height
import androidx.compose.material3.ElevatedCard
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.material3.*
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.heightIn
import androidx.compose.material.icons.Icons
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.filled.NightsStay
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material.icons.filled.WbTwilight
import androidx.compose.material.icons.filled.ModeNight
import androidx.compose.material.icons.filled.WbCloudy
import androidx.compose.ui.graphics.Brush
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import com.example.nomozapp.View.Home.CustomViews.KeyingiNomoz.NextPrayerCards
import com.example.nomozapp.View.Home.CustomViews.Qibla.QiblaCard
import com.example.nomozapp.ViewModel.QiblaViewModel.LocationViewModel
import androidx.compose.runtime.getValue
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.nomozapp.View.Home.CustomViews.Saxar_Iftor_UI.PrayerScreen
import com.example.nomozapp.View.Home.CustomViews.Tasbeh.RowScreen
import com.example.nomozapp.View.Settings.SettingViewModel
import com.example.nomozapp.ViewModel.HomeViewModel
import com.example.composeapp.R
import com.google.accompanist.systemuicontroller.rememberSystemUiController

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun HomeScreen(navController: NavHostController) {
    val colors = MaterialTheme.colorScheme
    val systemUiController = rememberSystemUiController()
    val useDarkIcons = false // ❌ qora emas, oq ikonlar bo‘lishi uchun

    SideEffect {
        systemUiController.setSystemBarsColor(
            color = Color.Transparent, // fon rangi
            darkIcons = useDarkIcons   // ikonlarni oq qilish
        )
    }

    Box(modifier = Modifier.fillMaxSize()) {
        // 🔹 Background image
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
                            colors.surface.copy(alpha = 0.4f),
                            colors.surface.copy(alpha = 0.4f)
                        ),
                        startY = 0f,
                        endY = Float.POSITIVE_INFINITY
                    )
                )
        )

        // 🔹 Scaffold (background ustida)
        Scaffold(
            topBar = {
                HomeTopBar(navController = navController)
            },
            containerColor = Color.Transparent // <-- 🔑 background ko‘rinishi uchun
        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentAlignment = Alignment.Center
            ) {
                NomozTimeScreen(navController = navController)
            }
        }
    }
}



@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NomozTimeScreen(
    viewModel: HomeViewModel = hiltViewModel(),
    locationViewModel: LocationViewModel = hiltViewModel(),
    navController: NavHostController,
    settingViewModel: SettingViewModel = hiltViewModel(),
) {
    val prayerTimesState = viewModel.prayerTimes.collectAsState()
    val colors = MaterialTheme.colorScheme
    val context = LocalContext.current

    // State
    val showSheet = remember { mutableStateOf(false) }
    val selectedOption = remember { mutableStateOf("Ovozli") } // default

    // Location olish
    LaunchedEffect(Unit) {
        locationViewModel.fetchLocation()
    }

    // Namoz vaqtlari yuklash
    val selectedRegion by settingViewModel.selectedRegion.collectAsState()
    LaunchedEffect(selectedRegion, selectedOption.value) {
        viewModel.loadPrayerTimes(
            city = selectedRegion,
            country = "Uzbekistan",
            context = context,
        )
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
    ) {
        // 🔹 Content
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            if (prayerTimesState.value != null) {
                val timings = prayerTimesState.value!!.data.timings
                val (nextPrayerName, nextPrayerTime) = viewModel.getNextPrayer(timings)

                // Top Cards Row
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 100.dp, max = 180.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    NextPrayerCards(
                        prayerName = "Keyingi Namoz",
                        prayerTime = nextPrayerTime,
                        nextPrayer = nextPrayerName,
                        colors = colors
                    )
                    QiblaCard(
                        modifier = Modifier,
                        onNavigate = { navController.navigate("qibla") }
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Prayer Times Card
                ElevatedCard(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = colors.surfaceContainerLow.copy(0.2f)
                    ),
                    elevation = CardDefaults.elevatedCardElevation(0.dp),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        listOf(
                            "Bomdod" to timings.Fajr to Icons.Default.NightsStay,
                            "Quyosh chiqishi" to timings.Sunrise to Icons.Default.WbSunny,
                            "Peshin" to timings.Dhuhr to Icons.Default.WbSunny,
                            "Asr" to timings.Asr to Icons.Default.WbCloudy,
                            "Shom" to timings.Maghrib to Icons.Default.WbTwilight,
                            "Xufton" to timings.Isha to Icons.Default.ModeNight
                        ).forEachIndexed { index, (pair, icon) ->
                            PrayerTimeRowWithVolume(
                                name = pair.first,
                                time = pair.second,
                                icon = icon,
                                colors = colors
                            ) { showSheet.value = true }
                            if (index != 5) Divider(modifier = Modifier.padding(vertical = 8.dp))
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Saharlik va Iftorlik
                PrayerScreen(colors)

                Spacer(modifier = Modifier.height(8.dp))

                // Tasbeh va boshqa rowlar
                RowScreen(
                    navController = navController,
                    colors = colors,
                    latitude = 41.311081,
                    longitude = 69.240562
                )
            } else {
                CircularProgressIndicator(
                    modifier = Modifier.padding(24.dp),
                    color = colors.primary
                )
            }
        }
    }
}


@Composable
fun PrayerTimeRowWithVolume(
    name: String,
    time: String,
    icon: ImageVector,
    colors: ColorScheme,
    onVolumeClick: () -> Unit
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Chap tomondagi ikon + nomoz nomi
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, contentDescription = null, tint = colors.onPrimary)
            Spacer(modifier = Modifier.width(8.dp))
            Text(name, color = colors.onPrimary, style = MaterialTheme.typography.bodyLarge)
        }

        // O‘ng tomondagi vaqt + volume icon
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(time, color = colors.onPrimary, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.width(4.dp))
            Box(
                modifier = Modifier
                    .size(35.dp)
                    .clip(RoundedCornerShape(10.dp)) // background uchun clip qilamiz
                    .background(
                        color = MaterialTheme.colorScheme.onPrimary.copy(0.1f)
                    )
                    .clickable { onVolumeClick() }, // oddiy click
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.VolumeUp, contentDescription = "Volume", tint = MaterialTheme.colorScheme.onPrimary) // kerakli icon
            }
        }
    }
}




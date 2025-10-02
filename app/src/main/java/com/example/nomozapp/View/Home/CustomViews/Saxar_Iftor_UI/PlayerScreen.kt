package com.example.nomozapp.View.Home.CustomViews.Saxar_Iftor_UI

import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.*
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import com.example.composeapp.PrayerViewModel
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import com.example.nomozapp.View.Components.BottomSheetSaxarIftor



@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PrayerScreen(
    colors: ColorScheme,
    viewModel: PrayerViewModel = hiltViewModel()
) {
    val saharlik = viewModel.saharlik.value
    val iftorlik = viewModel.iftorlik.value

    var showSheet by remember { mutableStateOf(false) }
    var selectedType by remember { mutableStateOf<String?>(null) }

    // 🔽 BottomSheet composable
    BottomSheetSaxarIftor(
        showSheet = showSheet,
        selectedType = selectedType,
        onDismiss = { showSheet = false }
    )

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(80.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        PrayerTimeCard(
            title = "Saharlik",
            time = saharlik,
            colors = colors,
            onClick = {
                selectedType = "saharlik"
                showSheet = true
            },
            modifier = Modifier
                .weight(1f)
                .padding(end = 8.dp)
                    .width(170.dp) // card kengligi
                .height(70.dp) // card balandligi
        )

        PrayerTimeCard(
            title = "Iftorlik",
            time = iftorlik,
            colors = colors,
            onClick = {
                selectedType = "iftorlik"
                showSheet = true
            },
            modifier = Modifier
                .weight(1f)
                .padding(start = 8.dp)
                .width(170.dp) // card kengligi
                .height(70.dp) // card balandligi
        )
    }
}
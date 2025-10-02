package com.example.nomozapp.View.Home.CustomViews.Saxar_Iftor_UI

import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Text
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.sp


@Composable
fun PrayerTimeCard(
    title: String,
    time: String,
    colors: ColorScheme,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    val interactionSource = remember { MutableInteractionSource() }


    ElevatedCard(
        modifier = modifier.clickable(
            interactionSource = interactionSource,
            indication = null // default ripple olib tashlanadi
        ) { onClick() },
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow.copy(0.2f)
        ),
        elevation = CardDefaults.elevatedCardElevation(0.dp),
        shape = RoundedCornerShape(24.dp), // 🔥 yumaloqroq qilish
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(title, color = colors.onPrimary,fontSize = 16.sp)
            Text(time, color = colors.onPrimary, fontWeight = FontWeight.Bold,fontSize = 14.sp)
        }
    }
}

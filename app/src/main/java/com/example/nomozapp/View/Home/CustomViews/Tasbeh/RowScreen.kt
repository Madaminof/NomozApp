package com.example.nomozapp.View.Home.CustomViews.Tasbeh

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.ColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.composeapp.R
@Composable
fun RowScreen(
    latitude: Double,
    longitude: Double,
    colors: ColorScheme,
    navController: NavController
) {

    val context = LocalContext.current

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(100.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp) // cardlar orasidagi bo'sh joy
    ) {
        RowCard(
            title = "Tasbeh",
            icon = painterResource(id = R.drawable.tasbeh_icon),
            colors = colors,
            onClick = { navController.navigate("tasbeh") },
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight()
        )

        RowCard(
            title = "Kunlik Hadis",
            icon = painterResource(id = R.drawable.hadis_icon1),
            colors = colors,
            onClick = { navController.navigate("hadis") },
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight()
        )

        RowCard(
            title = "Yaqin Masjid",
            icon = painterResource(id = R.drawable.mosque_icon),
            colors = colors,
            onClick = {
                // Google Maps Intent
                val gmmIntentUri = Uri.parse("geo:${latitude},${longitude}?q=masjid")
                val mapIntent = Intent(Intent.ACTION_VIEW, gmmIntentUri)
                mapIntent.setPackage("com.google.android.apps.maps") // agar Google Maps mavjud bo‘lsa
                context.startActivity(mapIntent)

            },
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight()
        )
    }
}











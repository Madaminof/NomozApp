package com.example.nomozapp.Navigation

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.ColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.nomozapp.View.Home.CustomViews.HadisView.HadithCard
import com.example.nomozapp.View.Splash.SplashScreen
import com.example.nomozapp.View.Home.HomeScreen
import com.example.nomozapp.View.Home.CustomViews.Qibla.QiblaScreen
import com.example.nomozapp.View.Home.CustomViews.Tasbeh.TasbehView
import com.example.nomozapp.View.Settings.SettingScreen

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun AppNavHost(colors: ColorScheme) {
    val navController = rememberNavController()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black) // yoki Material3 theme color: colors.background
    ) {
        NavHost(navController = navController, startDestination = "splash") {
            composable("splash") { SplashScreen(navController) }
            composable("home") { HomeScreen(navController) }
            composable("qibla") { QiblaScreen(colors = colors) }
            composable("tasbeh") { TasbehView(navController = navController) }
            composable("hadis") { HadithCard(onBackClick = { navController.popBackStack() }) }
            composable("setting") { SettingScreen(navController) }

        }
    }
}

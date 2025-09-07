package com.example.nomozapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.nomozapp.Navigation.AppNavHost
import com.example.nomozapp.ui.theme.NomozAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NomozAppTheme {
                AppNavHost()
            }
        }
    }
}

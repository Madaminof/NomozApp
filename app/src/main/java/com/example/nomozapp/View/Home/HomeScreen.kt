package com.example.nomozapp.View.Home

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp


@Composable
fun HomeScreen(){
    Box(
        modifier = Modifier
            .padding(16.dp)
            .size(100.dp),
        contentAlignment = Alignment.Center
    ){
        Text("Nomoz App")
    }
}
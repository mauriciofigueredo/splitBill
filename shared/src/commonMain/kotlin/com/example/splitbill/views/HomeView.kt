package com.example.splitbill.views

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarColors
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight

@Suppress("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun HomeView(){
    Scaffold(
        topBar = { CenterAlignedTopAppBar(
            title = { Text("SplitBill", fontWeight = FontWeight.Bold) }
        )
        }
    ) { padding ->
        Text("Pantalla de buienvenida",
            modifier = Modifier.padding(padding))

    }
}
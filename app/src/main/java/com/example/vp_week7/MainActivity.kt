package com.example.vp_week7

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.vp_week7.Soal1.navigation.AppNavHost as Soal1NavHost
import com.example.vp_week7.Soal2.navigation.AppNavHost as Soal2NavHost
import com.example.vp_week7.ui.theme.DarkBackground
import com.example.vp_week7.ui.theme.Vp_Week7Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Vp_Week7Theme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    containerColor = DarkBackground
                ) { innerPadding ->
                    Soal1NavHost(modifier = Modifier.padding(innerPadding))
//                    Soal2NavHost(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

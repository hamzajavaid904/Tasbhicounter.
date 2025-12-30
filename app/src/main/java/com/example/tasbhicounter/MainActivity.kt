package com.example.tasbhicounter

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.example.tasbhicounter.screens.TasbhiCounterScreen
import com.example.tasbhicounter.ui.theme.TasbhiCounterTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen() // splash screen for 2 seconds
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TasbhiCounterTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    TasbhiCounterScreen() // calling the counter screen
                }
            }
        }
    }
}

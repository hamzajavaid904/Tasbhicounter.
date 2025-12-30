package com.example.tasbhicounter

import android.os.Bundle
import android.view.WindowManager
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.tasbhicounter.screens.SplashScreen
import com.example.tasbhicounter.screens.TasbhiCounterScreen
import com.example.tasbhicounter.ui.theme.TasbhiCounterTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
       // installSplashScreen() // splash screen for 2 seconds
        super.onCreate(savedInstanceState)
        // Prevent white flash during launch
        window.setFlags(
            WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS,
            WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS
        )
        enableEdgeToEdge()
        setContent {
            var showsplashscreen by remember { mutableStateOf(true) }
            if (showsplashscreen)
            {
                SplashScreen { showsplashscreen = false} // calling the splash screen
            }
            else
            {
                TasbhiCounterTheme {
                    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                        Box(modifier = Modifier.padding(innerPadding)) {  // ✅ Use innerPadding
                            TasbhiCounterScreen()
                        }
                    }
                }
            }

        }
    }
}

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
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.lifecycleScope
import com.example.tasbhicounter.data.dataStoreManager
import com.example.tasbhicounter.screens.SplashScreen
import com.example.tasbhicounter.screens.TasbhiCounterScreen
import com.example.tasbhicounter.screens.onBoardingScreens
import com.example.tasbhicounter.ui.theme.TasbhiCounterTheme
import kotlinx.coroutines.launch
import kotlin.getValue

class MainActivity : ComponentActivity() {
    private val dataStore by lazy { dataStoreManager(this) }
    override fun onCreate(savedInstanceState: Bundle?) {
       // installSplashScreen() // splash screen for 2 seconds
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            var showsplashscreen by remember { mutableStateOf(true) }
            val hasSeenonboarding by dataStore.hasseenonboarding.collectAsState(initial = false)
            if (showsplashscreen)
            {
                SplashScreen { showsplashscreen = false} // calling the splash screen
            }
            else
            {
                if (hasSeenonboarding){
                    TasbhiCounterTheme {
                        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                            Box(modifier = Modifier.padding(innerPadding)) {
                                TasbhiCounterScreen()
                            }
                        }
                    }
                }
                else{
                    onBoardingScreens(
                        onFinish = { lifecycleScope.launch { dataStore.saveOnboardingSeen(true) } },
                        onSkip = { lifecycleScope.launch { dataStore.saveOnboardingSeen(true) } }
                    )
                }
            }

        }
    }
}

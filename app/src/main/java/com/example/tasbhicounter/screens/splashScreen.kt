package com.example.tasbhicounter.screens

import android.R.attr.contentDescription
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.tasbhicounter.R
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(onFinish : () -> Unit) {
    var pharseIndex by remember { mutableStateOf(0) } // to remember change phrases
    val phrases = listOf( "بِسْمِ ٱللَّٰهِ", "سُبْحَانَ ٱللَّٰهِ", "ٱلْحَمْدُ لِلَّٰهِ", "ٱللَّٰهُ أَكْبَرُ", "لَا إِلَٰهَ إِلَّا ٱللَّٰهُ")

    // change phrase every second
    LaunchedEffect(Unit)
    {
        while (true){
            delay(1000)
            pharseIndex = (pharseIndex + 1) % phrases.size
        }
    }
    // splash duration
    LaunchedEffect(Unit) {
        delay(5000)
        onFinish()
    }
    Box(modifier = Modifier.fillMaxSize().background(Color.White), contentAlignment = Alignment.Center)
    {
        Column(horizontalAlignment = Alignment.CenterHorizontally)
        {
            // App logo in splash screen
            Image(painter = painterResource(id = R.drawable.counter),contentDescription = "Logo",modifier = Modifier.size(200.dp))
            Spacer(modifier = Modifier.height(8.dp))
            // app name
            Text(text = "Tasbih Counter", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color.Black)
            Spacer(modifier = Modifier.height(8.dp))
            // islamic phrases changing in 1 second
            Text(text = phrases[pharseIndex], fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color.Black)
            Spacer(modifier = Modifier.height(8.dp))
            //circular loading icon
            CircularProgressIndicator(color = Color.White, strokeWidth = 3.dp, modifier = Modifier.size(42.dp))

        }
    }


    
}
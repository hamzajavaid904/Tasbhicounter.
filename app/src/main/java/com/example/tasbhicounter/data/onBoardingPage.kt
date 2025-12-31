package com.example.tasbhicounter.data

import com.example.tasbhicounter.R

data class onBoardingPage (val image : Int, val title : String, val description : String)
object onBoardingData {
    val pages = listOf(
        onBoardingPage(image = R.drawable.counter, title = "hi1", description = "hi1"),
        onBoardingPage(image = R.drawable.counter, title = "hi2", description = "hi2"),
        onBoardingPage(image = R.drawable.counter, title = "hi3", description = "hi3")

    )
}
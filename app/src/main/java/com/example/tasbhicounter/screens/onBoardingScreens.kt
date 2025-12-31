package com.example.tasbhicounter.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Done
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.tasbhicounter.data.onBoardingData
import com.example.tasbhicounter.data.onBoardingPage
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.launch


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun  onBoardingScreens(onFinish : () -> Unit,onSkip : () -> Unit) {
    val pages = onBoardingData.pages
    val pagerState = rememberPagerState(pageCount = { pages.size })
    val scope = rememberCoroutineScope() // coroutine scope for launching coroutines


    Column(modifier = Modifier
        .fillMaxSize()
        .background(MaterialTheme.colorScheme.background))
    {
        TopAppBar(
            title = {},
            navigationIcon = { TextButton(onClick = { if (pagerState.currentPage < pages.size - 1) { onSkip() } })
                { Text(text = if (pagerState.currentPage < pages.size -1) " Skip" else "", color = MaterialTheme.colorScheme.primary) }
            },
            colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
            )
        HorizontalPager(state = pagerState, modifier = Modifier.weight(1f))
        {
            page ->
            onBoardingPageView(onBoardingPage = pages[page])
        }
        Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 20.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween)
        {
            //Dot indicator
            DotsIndicator(totalDots = pages.size, selectedIndex = pagerState.currentPage)
            Button(onClick = {
                if (pagerState.currentPage < pages.size -1) {
                //go to next page
                scope.launch {
                    pagerState.animateScrollToPage(pagerState.currentPage + 1)
                }
            }
            else{
                onFinish()
                }
            },
                shape = CircleShape,
                modifier = Modifier.size(56.dp)
            )
            { Icon(imageVector =
                if (pagerState.currentPage < pages.size -1)
                {
                Icons.Default.ArrowForward
                }
                else{
                    Icons.Default.Done
                },
                contentDescription = if (pagerState.currentPage < pages.size -1) "Next" else "Done"
            ) }

        }
    }
}

@Composable
fun onBoardingPageView(onBoardingPage: onBoardingPage)
{
    Column(modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center)
        {
        //image
        Image(painter = painterResource(id = onBoardingPage.image), contentDescription = onBoardingPage.title, modifier = Modifier.size(250.dp).padding(bottom = 40.dp), contentScale = ContentScale.Fit)
            //Title
            Text(text = onBoardingPage.title, style = MaterialTheme.typography.bodyMedium, textAlign = TextAlign.Center, color = MaterialTheme.colorScheme.onBackground, modifier = Modifier.padding(bottom = 16.dp))
            //Description
            Text(text = onBoardingPage.description, style = MaterialTheme.typography.bodyMedium, textAlign = TextAlign.Center, color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f), lineHeight = 24.sp)
        }
}

@Composable
fun DotsIndicator(totalDots: Int, selectedIndex: Int)
{
    Row(horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically)
    {
        repeat(totalDots){index ->
            val color = if(index == selectedIndex){
                MaterialTheme.colorScheme.primary
            }
            else{
                MaterialTheme.colorScheme.primary.copy(alpha = 0.3f)
            }
             val size = if(index == selectedIndex){12.dp} else {8.dp}
            Box(modifier = Modifier.size(size).clip(CircleShape).background(color))
            if (index!= totalDots -1){
                Spacer(modifier = Modifier.width(8.dp))
            }


        }
    }
    
}
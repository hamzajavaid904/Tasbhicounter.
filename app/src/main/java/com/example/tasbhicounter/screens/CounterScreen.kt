package com.example.tasbhicounter.screens

import android.R.attr.contentDescription
import android.R.attr.tint
import android.graphics.drawable.Icon
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.cos
import kotlin.math.sin
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SegmentedButtonDefaults.Icon
import androidx.compose.material3.TextButton


// Circular bar and counter for tasbhi counter
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TasbhiCounterScreen() {
    var tasbihName by remember { mutableStateOf("Tasbih") }
    var maxCount by remember { mutableStateOf(33) }
    var count by remember { mutableStateOf(0) }  //to remember the increment count
    var showEditDialog by remember { mutableStateOf(false) }
    //val maxCount = 33 // the maximum count for the counter
    val isRoundComplete = count > 0 && count % maxCount == 0

    val displayCount = if (isRoundComplete) maxCount else count % maxCount
    val rounds = count / maxCount

    val progressValue = if (isRoundComplete) 1f
    else displayCount / maxCount.toFloat()

    val percentage = (progressValue * 100).toInt()

    val progress by animateFloatAsState(targetValue = progressValue,label = "progress") // progress bar

    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(top = 30.dp))
    {
        IconButton(onClick = { showEditDialog = true }) {
            Icon(
                imageVector = Icons.Filled.Edit,
                contentDescription = "Edit Tasbih",
                tint = Color(0xFF4CAF50)
            )
        }
        if (showEditDialog){
            var nameinput by remember { mutableStateOf(tasbihName) }
            var roundinput by remember { mutableStateOf(maxCount.toString()) }
            var countinput by remember { mutableStateOf(count.toString()) }

            AlertDialog(onDismissRequest = {showEditDialog = false}, title = {Text("Edit tasbih")},

                text = {
                    Column {
                        OutlinedTextField(value = nameinput, onValueChange = {nameinput = it}, label = {Text("Name")}, singleLine = true)
                        Spacer(Modifier.height(8.dp))
                        OutlinedTextField(value = roundinput, onValueChange = {roundinput = it.filter { c -> c.isDigit() }}, label = {Text("Max count")}, singleLine = true )
                        Spacer(Modifier.height(8.dp))
                        OutlinedTextField(value = countinput, onValueChange = {countinput = it.filter { c -> c.isDigit() }}, label = {Text("current count")}, singleLine = true )
                    }
                },
                confirmButton = {
                    TextButton(onClick = {tasbihName = nameinput.ifBlank { tasbihName }
                    maxCount = roundinput.toIntOrNull()?.takeIf { it > 0 }?:maxCount
                        count = countinput.toIntOrNull()?.coerceAtLeast(0) ?:count

                        showEditDialog = false
                    })
                    {Text("Save") }
                },
                dismissButton = {
                    TextButton(onClick = {showEditDialog = false}) { Text("Cancel") }
                }
                )
        }

    }
    Column(modifier = Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally)
    {
        Text(text = tasbihName, fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color(0xFF4CAF50), modifier = Modifier.padding(top = 150.dp))
    }
    Box(modifier = Modifier.fillMaxSize(),contentAlignment = Alignment.Center)
    {
        Box(modifier = Modifier.size(300.dp).padding(16.dp).clickable {
            count++
            //if (count > maxCount) count = 0 // reset the counter if it exceeds the maximum count
        }, contentAlignment = Alignment.Center)
        {
            Canvas(modifier = Modifier.size(300.dp))
            {
                val strokeWidth = 1.dp.toPx() // cap stroke
                val badgeRadius = 15.dp.toPx() // cap circle size
                val radius = size.minDimension / 2 - strokeWidth
                val center = Offset(size.width / 2 , size.height / 2)
                //background circle
                drawArc(
                    color = Color.LightGray,
                    startAngle = -90f,
                    sweepAngle = 360f,
                    useCenter = true,
                    style = Stroke(width = .8.dp.toPx(), cap = StrokeCap.Round)
                )

                //progress arc or circular line of progress
                drawArc(
                    color = Color(0xFF4CAF50),
                    startAngle = -90f,
                    sweepAngle = 360f * progress,
                    useCenter = false,
                    style = Stroke(width = 5.dp.toPx(), cap = StrokeCap.Round)
                )

                // position of cap for the counter percentage
                val angle = Math.toRadians((360f * progress - 90f).toDouble())
                val x = center.x + radius * cos(angle).toFloat()
                val y = center.y + radius * sin(angle).toFloat()

                // small percentage circle
                drawCircle(color = Color(0xFF4CAF50), radius = badgeRadius, center = Offset(x,y))

                // text inside the small cap
                drawContext.canvas.nativeCanvas.apply { drawText("$percentage%",x,y + 15f,android.graphics.Paint().apply { color = android.graphics.Color.BLACK ; textSize = 32f ; textAlign = android.graphics.Paint.Align.CENTER ; isFakeBoldText = true}) }

            }
        }
        Text(text = count.toString(), fontSize = 76.sp, fontWeight = FontWeight.Bold, color = Color(0xFF4CAF50))

        Row(modifier = Modifier.fillMaxWidth().align(Alignment.BottomCenter).padding(32.dp,0.dp,40.dp,200.dp), horizontalArrangement = Arrangement.SpaceBetween)
        {
            Column(horizontalAlignment = Alignment.Start) {
                Text(text = "count", fontSize = 10.sp, color = Color.Gray)
                Text(text = "$displayCount / $maxCount", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Color(0xFF4CAF50))
            }
            Column(horizontalAlignment = Alignment.End){
                Text(text = "Rounds", fontSize = 10.sp,color = Color.Gray)
                Text(text = rounds.toString(), fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Color(0xFF4CAF50))
            }
        }

    }

}
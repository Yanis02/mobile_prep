package com.example.mobileexam

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.GenericShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(modifier: Modifier){
    val triangleShape = GenericShape { size, _ ->
        moveTo(0f, 0f)
        lineTo(size.width,0f)
        lineTo(150f, size.height/2)
        lineTo(size.width, size.height)
        lineTo(0f, size.height)
        close()
    }

    Row(modifier.fillMaxWidth().height(500.dp)){
        Box(modifier.weight(2f).border(2.dp, Color.Black).fillMaxHeight())
        Box(modifier.weight(1f).clip(shape = triangleShape).background(Color.Blue).fillMaxHeight())
    }
}

@Composable
fun ProgressionBar(fillRatio: Float, modifier: Modifier = Modifier){
    Row(modifier.fillMaxWidth().height(100.dp).padding(10.dp).background(Color.Gray)
    ){
        Box(modifier.height(100.dp).background(Color.Black)
            .fillMaxWidth(fillRatio))
    }
}

@Preview
@Composable
fun TestSplashScreen(){
    var ratio by remember { mutableStateOf(0f) }
    var showBtn by remember { mutableStateOf(false) }
    LaunchedEffect(true) {
        delay(1000)
        ratio = 0.2f
        delay(1500)
        ratio = 0.5f
        delay(1000)
        ratio = 1f
        showBtn = true
    }
    Scaffold(bottomBar = {
        if (showBtn){
            Row(modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center) {
            Button(modifier = Modifier.width(200.dp).height(80.dp)
                    ,colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Black,
                contentColor = Color.White
            ),
            shape = RoundedCornerShape(2.dp),
            border = BorderStroke(2.dp, Color.White),
            elevation = ButtonDefaults.buttonElevation(
                defaultElevation = 0.dp
            )
                , onClick = {}) {
                Text(text = "Start")
            }}
        }else
        ProgressionBar(ratio , modifier = Modifier)
    }) {
        SplashScreen(modifier = Modifier)
    }

}
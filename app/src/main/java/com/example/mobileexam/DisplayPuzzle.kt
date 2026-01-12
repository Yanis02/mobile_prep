package com.example.mobileexam

import android.graphics.Bitmap
import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import org.intellij.lang.annotations.JdkConstants
import java.util.logging.Logger

@Composable
fun JigsawPiece(puzzleId: String, pieceRank: Int, modifier: Modifier = Modifier, onClick: () -> Unit)
{
    val url = "https://jigsaw.plade.org/puzzle/$puzzleId/$pieceRank"
    val scope = rememberCoroutineScope()
    var fetchedImg by remember { mutableStateOf<Bitmap?>(null) }
    var loading by remember { mutableStateOf(true) }
    LaunchedEffect(true) {
        val imageResult = httpGet(url)
        Log.d("res",imageResult.toString())
        if (imageResult.code == 200) {
            fetchedImg = imageResult.asBitmap()
            loading = false
            Log.d("heeere",1.toString())
        }
    }
        if (!loading) {
            Image(
                bitmap = fetchedImg!!.asImageBitmap(),
                contentDescription = "puzzle piece",
                modifier.size(80.dp)
            )
        } else {
            Text(text = "LOADING...")
        }
}

@Preview
@Composable
fun test(){
    val array = intArrayOf(0,1,2,3,4,5,6,7,8)
    val row1 = intArrayOf(0,1,2)
    val row2 = intArrayOf(3,4,5)
    val row3 = intArrayOf(6,7,8)
    Column (modifier = Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center){

        array.forEach { index->
            if (index in intArrayOf(0,3,6)){
                Row(modifier = Modifier) {
                    row1.forEach { index ->
                        JigsawPiece("23b5b6cf-1574-4f5b-b4a9-3b438e8a5636",index, modifier = Modifier, onClick = {})
                    }
                }
            }
        }
        Row(modifier = Modifier) {
            row1.forEach { index ->
                JigsawPiece("23b5b6cf-1574-4f5b-b4a9-3b438e8a5636",index, modifier = Modifier, onClick = {})
            }
        }
        Row(modifier = Modifier) {
            row2.forEach { index ->
                JigsawPiece("23b5b6cf-1574-4f5b-b4a9-3b438e8a5636",index, modifier = Modifier, onClick = {})
            }
        }
        Row(modifier = Modifier) {
            row3.forEach { index ->
                JigsawPiece("23b5b6cf-1574-4f5b-b4a9-3b438e8a5636",index, modifier = Modifier, onClick = {})
            }
        }


    }
}
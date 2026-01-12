package com.example.mobileexam

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun ChessBoard(){
    val list = listOf<Int>(1,2,3,4,5,6,7,8)
    Column(modifier = Modifier.fillMaxSize()) {
        var it = true
        list.forEach { row ->
            Row( modifier = Modifier.fillMaxWidth()) {
                list.forEach { col ->
                    val isWhite = if (it) col % 2 == 1 else col % 2 == 0
                    Column(
                        modifier = Modifier.weight(1f).aspectRatio(1f)
                            .background(
                                if (isWhite) Color.White else Color.Black
                            )
                    ) { }
                }
            }
            it = !it
        }
    }

}

@Preview
@Composable
fun TestChessBoard(){
    ChessBoard()
}
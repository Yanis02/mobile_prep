package com.example.mobileexam

import android.content.Context
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext


suspend fun fetchPuzzleFromServer(url: String): String {
    return withContext(Dispatchers.IO) { // run on background thread
        val connection = java.net.URL(url).openConnection() as java.net.HttpURLConnection
        try {
            connection.requestMethod = "GET"
            connection.connectTimeout = 5000
            connection.readTimeout = 5000

            val code = connection.responseCode
            if (code == 200) {
                connection.inputStream.bufferedReader().use { it.readText() }
            } else {
                throw Exception("HTTP Error $code: ${connection.responseMessage}")
            }
        } finally {
            connection.disconnect()
        }
    }
}


@Composable
fun FetchPuzzle(initialEmail: String = "", modifier: Modifier = Modifier, onNewPuzzle: (Puzzle) -> Unit){
    val baseUrl = " https://jigsaw.plade.org/puzzle/new"
    var email by remember { mutableStateOf(initialEmail) }
    var difficulty by remember {mutableStateOf(2f)}
    var emailError by remember { mutableStateOf(false) }
    var statusMessage by remember { mutableStateOf("") }
    val scope = rememberCoroutineScope()
    Column(modifier.fillMaxSize().padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally) {
        TextField(value = email, onValueChange = {
            text ->email = text
            emailError = !android.util.Patterns.EMAIL_ADDRESS.matcher(text).matches() }, label = { Text(text = "Enter your email") })
          if (emailError){
              Text(color = Color.Red, text = "EMAIL NOT VALID")
          }
        Slider(
            value = difficulty,
            onValueChange = { difficulty = it },
            valueRange = 2f..7f,
            steps = 6,
            modifier = Modifier.fillMaxWidth()
        )
        Text(text = statusMessage)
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
            , onClick = {

                scope.launch{
                    try {
                        statusMessage = "Fetching puzzle..."
                        val url = "$baseUrl?email=$email&difficulty=${difficulty.toInt()}"
                        val result = fetchPuzzleFromServer(url)
                        val lines = result.lines()
                        val puzzleId = lines.getOrNull(0) ?: "unknown"
                        val puzzleName = lines.getOrNull(1) ?: "unknown"

                        statusMessage = "Puzzle fetched: $puzzleName"

                        onNewPuzzle(Puzzle(puzzleName, difficulty, email, puzzleId))
                    } catch (e: Exception) {
                        statusMessage = "Error fetching puzzle: ${e.message}"
                    }                }
            },
            enabled = !emailError) {
            Text(text = "Submit")
        }
    }
}

@Preview
@Composable
fun TestFetchPuzzle(){
    FetchPuzzle(initialEmail = "", modifier = Modifier, onNewPuzzle = {})
}
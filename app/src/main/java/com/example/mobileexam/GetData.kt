//package com.example.mobileexam
//
//import android.graphics.Bitmap
//import android.graphics.BitmapFactory
//import androidx.compose.runtime.*
//import kotlinx.coroutines.Dispatchers
//import kotlinx.coroutines.withContext
//import org.json.JSONObject
//import java.net.HttpURLConnection
//import java.net.URL
//
///* ---------------------------------------------------
//   1️⃣ Generic HTTP response model
//   --------------------------------------------------- */
//data class HttpResult(
//    val code: Int,              // HTTP status code (200, 404, ...)
//    val contentType: String?,   // Content-Type header
//    val bytes: ByteArray        // RAW response bytes
//)
//
///* ---------------------------------------------------
//   2️⃣ Generic HTTP fetch function (handles ALL types)
//   --------------------------------------------------- */
//suspend fun fetchHttp(url: String): HttpResult {
//    return withContext(Dispatchers.IO) {
//        val connection = URL(url).openConnection() as HttpURLConnection
//        try {
//            connection.requestMethod = "GET"
//            connection.connectTimeout = 5000
//            connection.readTimeout = 5000
//
//            val code = connection.responseCode
//
//            // Use errorStream if HTTP error
//            val stream =
//                if (code in 200..299) connection.inputStream
//                else connection.errorStream
//
//            val bytes = stream.readBytes()
//
//            HttpResult(
//                code = code,
//                contentType = connection.contentType,
//                bytes = bytes
//            )
//        } finally {
//            connection.disconnect()
//        }
//    }
//}
//
///* ---------------------------------------------------
//   3️⃣ Helpers to decode response by type
//   --------------------------------------------------- */
//
///* TEXT (text/plain, text/html, etc.) */
//fun HttpResult.asText(): String =
//    bytes.toString(Charsets.UTF_8)
//
///* JSON (application/json) */
//fun HttpResult.asJson(): JSONObject =
//    JSONObject(bytes.toString(Charsets.UTF_8))
//
///* IMAGE (image/png, image/jpeg) */
//fun HttpResult.asBitmap(): Bitmap =
//    BitmapFactory.decodeByteArray(bytes, 0, bytes.size)
//
///* ---------------------------------------------------
//   4️⃣ Example usage inside Jetpack Compose
//   --------------------------------------------------- */
//@Composable
//fun HttpDemo() {
//
//    var status by remember { mutableStateOf("Idle") }
//    var resultText by remember { mutableStateOf("") }
//    var bitmap by remember { mutableStateOf<Bitmap?>(null) }
//
//    LaunchedEffect(Unit) {
//
//        /* ---------------------------
//           Example A: TEXT response
//           --------------------------- */
//        val textResult = fetchHttp("https://example.com")
//
//        if (textResult.code == 200) {
//            resultText = textResult.asText()
//            status = "Text fetched"
//        } else {
//            status = "Error ${textResult.code}: ${textResult.asText()}"
//        }
//
//        /* ---------------------------
//           Example B: JSON response
//           --------------------------- */
//        val jsonResult = fetchHttp("https://api.example.com/data")
//
//        if (jsonResult.code == 200) {
//            val json = jsonResult.asJson()
//            val name = json.optString("name")
//            status = "JSON fetched: $name"
//        }
//
//        /* ---------------------------
//           Example C: IMAGE response
//           --------------------------- */
//        val imageResult = fetchHttp("https://example.com/image.png")
//
//        if (imageResult.code == 200) {
//            bitmap = imageResult.asBitmap()
//            status = "Image fetched"
//        }
//    }
//
//    /* UI can now display:
//       - resultText
//       - bitmap
//       - status
//    */
//}

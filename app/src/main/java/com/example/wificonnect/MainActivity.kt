package com.example.wificonnect

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.*
import java.io.BufferedReader
import java.io.InputStreamReader
import java.io.PrintWriter
import java.net.Socket

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            WifiScreen()
        }
    }
}

@Composable
fun WifiScreen() {

    var result by remember { mutableStateOf("Not connected") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {

        Button(
            onClick = {
                CoroutineScope(Dispatchers.IO).launch {
                    try {
                        val socket = Socket(
                            "10.201.87.126",
                            9999
                        )

                        val writer = PrintWriter(
                            socket.getOutputStream(),
                            true
                        )

                        writer.println("LOCK")   // important change
                      //  writer.println("NOTEPAD")   // 
                        socket.close()

                        withContext(Dispatchers.Main) {
                            result = "Laptop locked"
                        }

                    } catch (e: Exception) {
                        withContext(Dispatchers.Main) {
                            result = e.message ?: "Error"
                        }
                    }
                }
            }
        ) {
            Text("Lock Laptop")
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(result)
    }
}
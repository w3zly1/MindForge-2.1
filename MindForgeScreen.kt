package com.mindforge.app.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.*

@Composable
fun MindForgeScreen() {
    val scope = rememberCoroutineScope()
    var status by remember { mutableStateOf("Готов") }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.Center) {
        Text(text = "MindForge 2.1", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(20.dp))
        Button(onClick = {
            status = "Захват..."
            scope.launch {
                delay(1000) // симуляция capture
                status = "Сохранено: ID12345"
            }
        }, modifier = Modifier.fillMaxWidth()) {
            Text("Capture Context")
        }
        Spacer(modifier = Modifier.height(20.dp))
        Text(text = "Статус: $status")
    }
}

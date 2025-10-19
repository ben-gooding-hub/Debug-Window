package com.debug.window.sample.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import io.github.ben.gooding.hub.DebugWindowContainer
import io.github.ben.gooding.hub.DefaultDebugWindow
import com.debug.window.sample.LogProvider
import com.debug.window.sample.Logger
import com.debug.window.sample.isDesktop

@Composable
fun CoreAppLayout() {
    DebugWindowContainer(
        isEnabled = isDesktop,
        debugWindow = { DefaultDebugWindow(
            title = "Logs",
            textProvider = LogProvider.getLogs()
        ) }
    ) {
        Box(
            Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {


            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("Debug Window Sample")
                Spacer(Modifier.height(4.dp))
                Counter()
            }
        }
    }
}

@Composable
fun Counter() {
    val counter = remember { mutableStateOf(0) }
    val incrementCounter = {
        counter.value += 1
        when (counter.value % 5) {
            4 -> Logger.e("CoreAppLayout", "Counter: ${counter.value}")
            else -> Logger.i("CoreAppLayout", "Counter: ${counter.value}")
        }

    }
    Button(
        onClick = incrementCounter
    ) {
        Text("Counter: ${counter.value}")
    }
}
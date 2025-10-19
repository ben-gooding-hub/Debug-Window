package com.debug.window.sample

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import com.debug.window.sample.ui.CoreAppLayout

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "Debug Window"
    ) {
        CoreAppLayout()
    }
}

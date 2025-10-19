package com.debug.window.sample

import io.github.ben.gooding.hub.LogEntry
import io.github.ben.gooding.hub.LogType
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow



object LogHolder {
    private val _logs = MutableSharedFlow<LogEntry>(replay = 100)
    val logs = _logs.asSharedFlow()
    fun i(tag: String, message: String) {

        _logs.tryEmit(LogEntry(LogType.INFO, tag, message))
    }
    fun e(tag: String, message: String) {

        _logs.tryEmit(LogEntry(LogType.ERROR, tag, message))
    }
}

actual class LoggerImpl : InternalLogger {
    actual override fun i(tag: String, message: String) {
        println("LoggerImpl.i: $tag, $message")
        LogHolder.i(tag, message)
    }
    actual override fun e(tag: String, message: String) {
        println("LoggerImpl.e: $tag, $message")
        LogHolder.e(tag, message)
    }
}
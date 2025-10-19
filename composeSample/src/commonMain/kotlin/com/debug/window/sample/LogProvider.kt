package com.debug.window.sample

import io.github.ben.gooding.hub.LogEntry
import kotlinx.coroutines.flow.Flow

object LogProvider {
    fun getLogs(): Flow<List<LogEntry>> = getPlatformLogs()
}

expect fun getPlatformLogs(): Flow<List<LogEntry>>
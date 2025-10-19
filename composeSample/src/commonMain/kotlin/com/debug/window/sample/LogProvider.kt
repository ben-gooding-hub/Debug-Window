package com.debug.window.sample

import com.debug.window.library.LogEntry
import kotlinx.coroutines.flow.Flow

object LogProvider {
    fun getLogs(): Flow<List<LogEntry>> = getPlatformLogs()
}

expect fun getPlatformLogs(): Flow<List<LogEntry>>
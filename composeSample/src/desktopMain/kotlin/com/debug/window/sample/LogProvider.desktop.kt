package com.debug.window.sample

import io.github.ben.gooding.hub.LogEntry
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

actual fun getPlatformLogs(): Flow<List<LogEntry>> = flow {
    val accumulatedLogs = mutableListOf<LogEntry>()
    LogHolder.logs.collect { newLog ->
        accumulatedLogs.add(newLog)

        emit(accumulatedLogs.toList())
    }
}
package com.debug.window.sample

import io.github.ben.gooding.hub.LogEntry
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emptyFlow

actual fun getPlatformLogs(): Flow<List<LogEntry>> = emptyFlow()
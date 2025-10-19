package com.debug.window.sample

import com.debug.window.library.LogEntry
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emptyFlow

actual fun getPlatformLogs(): Flow<List<LogEntry>> = emptyFlow()
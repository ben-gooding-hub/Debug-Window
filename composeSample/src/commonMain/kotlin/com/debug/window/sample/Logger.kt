package com.debug.window.sample

object Logger {
    private val internalLogger: LoggerImpl = LoggerImpl()
    fun i(tag: String, message: String) {
        internalLogger.i(tag, message)
    }
    fun e(tag: String, message: String) {
        internalLogger.e(tag, message)
    }
}

interface InternalLogger {
    fun i(tag: String, message: String)
    fun e(tag: String, message: String)
}

expect class LoggerImpl() : InternalLogger {
    override fun i(tag: String, message: String)
    override fun e(tag: String, message: String)
}


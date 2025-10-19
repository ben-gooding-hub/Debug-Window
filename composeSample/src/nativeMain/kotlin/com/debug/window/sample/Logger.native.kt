package com.debug.window.sample

actual class LoggerImpl: InternalLogger {
    actual override fun i(tag: String, message: String) {
        println("INFO: $tag; $message")
    }
    actual override fun e(tag: String, message: String) {
        println("ERROR: $tag; $message")
    }
}
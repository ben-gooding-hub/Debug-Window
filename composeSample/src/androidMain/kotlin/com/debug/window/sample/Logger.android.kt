package com.debug.window.sample

import android.util.Log

actual class LoggerImpl : InternalLogger {
    actual override fun i(tag: String, message: String) {
        Log.i(tag, message)
    }
    actual override fun e(tag: String, message: String) {
        Log.e(tag, message)
    }
}
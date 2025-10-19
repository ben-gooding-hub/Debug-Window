package io.github.ben.gooding.hub

enum class LogType {
    INFO,
    ERROR
}

data class LogEntry(
    val type: LogType,
    val tag: String,
    val message: String
)

fun LogEntry.toFormattedString() = "$tag: $message"
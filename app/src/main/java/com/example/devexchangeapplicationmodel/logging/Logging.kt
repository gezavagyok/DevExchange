package com.example.devexchangeapplicationmodel.logging

import com.example.devexchangeapplicationmodel.pairOf

typealias LogEntry = Pair<LogType, String>
typealias Message = String

data class Logging(var displayedLogs: List<String> = listOf(),
                   private val collectedLogs: MutableList<LogEntry> = mutableListOf()) {

    fun filterLogsBy(logType: LogType) {
        displayedLogs = collectedLogs.filter { it.first == logType }.map { it.second }.toList()
    }

    fun addLog(logType: LogType, message: Message) {
        collectedLogs.add(pairOf(logType, message))
    }
}


package com.example.devexchangeapplicationmodel.logging

import com.example.devexchangeapplicationmodel.Property

class LoggingAppModel(private val logging: Logging) {

    // Model related property
    val displayedLogs = Property(logging.displayedLogs)

    // UI related property
    val selectedFilter = Property(LogType.DEBUG)

    init {
        selectedFilter.addOnChangeListener { refreshDisplayedLogs() }
    }

    fun refreshDisplayedLogs() {
        logging.filterLogsBy(selectedFilter.value)
        displayedLogs.value = logging.displayedLogs
    }

    fun selectDebugLogs() {
        selectedFilter.value = LogType.DEBUG
    }

    fun selectInfoLogs() {
        selectedFilter.value = LogType.INFO
    }

    fun selectErrorLogs() {
        selectedFilter.value = LogType.ERROR
    }

    fun logDebug(message: String) {
        logging.addLog(LogType.DEBUG, message)
    }

    fun logInfo(message: String) {
        logging.addLog(LogType.INFO, message)
    }

    fun logError(message: String) {
        logging.addLog(LogType.ERROR, message)
    }
}


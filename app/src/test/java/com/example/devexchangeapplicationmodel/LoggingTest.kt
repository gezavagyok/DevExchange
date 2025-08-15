package com.example.devexchangeapplicationmodel

import com.example.devexchangeapplicationmodel.logging.LogType
import com.example.devexchangeapplicationmodel.logging.Logging
import org.junit.Test

class LoggingTest {
    @Test
    fun whenAddLogCalledDisplayedListIsNotUpdated() {
        val displayedList = listOf<String>()

        val sut = Logging(displayedList)
        sut.addLog(LogType.ERROR, "Not found")

        assert(displayedList.isEmpty())
    }

    @Test
    fun whenFilterLogsByCalledDisplayedLogsAssignedWithCorrectValues() {
        val displayedList = listOf("this message will not be seen")

        val sut = Logging(displayedList)
        sut.addLog(LogType.DEBUG, "this will be seen")
        sut.filterLogsBy(LogType.DEBUG)

        assert(sut.displayedLogs.size == 1)
        assert(sut.displayedLogs.first() == "this will be seen")
    }

    @Test
    fun whenFilterLogsByCalledErrorHappens() {
        val sut = Logging()
        sut.filterLogsBy(LogType.DEBUG)

        assert(sut.displayedLogs.isEmpty())
    }
}
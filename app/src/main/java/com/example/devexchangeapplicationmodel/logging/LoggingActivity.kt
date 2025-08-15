package com.example.devexchangeapplicationmodel.logging

import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.devexchangeapplicationmodel.R

class LoggingActivity: AppCompatActivity(R.layout.activity_demo) {

    private val loggingAppModel = LoggingAppModel(Logging())

    lateinit var logsDisplay: TextView

    override fun onStart() {
        super.onStart()

        findViewById<Button>(R.id.debugButton).setOnClickListener {
            loggingAppModel.logDebug("Debug button was pressed")
            loggingAppModel.selectDebugLogs()
        }
        findViewById<Button>(R.id.infoButton).setOnClickListener {
            loggingAppModel.logInfo("Info button was pressed")
            loggingAppModel.selectInfoLogs()
        }
        findViewById<Button>(R.id.errorButton).setOnClickListener {
            loggingAppModel.logError("Error button was pressed")
            loggingAppModel.selectErrorLogs()
        }

        logsDisplay = findViewById(R.id.logView)

        loggingAppModel.displayedLogs.addOnChangeListener { logsToDisplay ->
            logsDisplay.text = logsToDisplay.joinToString("\n")
        }
    }

}
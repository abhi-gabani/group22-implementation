package de.unisaarland.cs.se.selab.logger

import java.io.PrintWriter

/**
 *  This class just have log function, cause we were having 34 functions mod 11 = 1
 */
open class Logger3 {
    var logLevel: LogLevel = LogLevel.DEBUG
    var output = PrintWriter(System.out, true)

    /**
     * Logs a message if its level is at or above the current log level.
     */
    protected fun log(level: LogLevel, message: String) {
        val levels = listOf(LogLevel.DEBUG, LogLevel.INFO, LogLevel.IMPORTANT)
        if (levels.indexOf(level) >= levels.indexOf(this.logLevel)) {
            output.println("[${level.name}] $message")
        }
    }
}

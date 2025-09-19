package de.unisaarland.cs.se.selab

import de.unisaarland.cs.se.selab.logger.LogLevel
import de.unisaarland.cs.se.selab.logger.Logger
import de.unisaarland.cs.se.selab.parser.FarmParser
import de.unisaarland.cs.se.selab.parser.MapParser
import de.unisaarland.cs.se.selab.parser.ScenarioParser
import de.unisaarland.cs.se.selab.simulation.Environment
import de.unisaarland.cs.se.selab.simulation.Simulator
import de.unisaarland.cs.se.selab.tile.Tick

/*

1
The simulator is started with these command line parameters:2
--map Path to the map. (always required) String3
--farms Path to the file with information about the farms. (always required) String4
--scenario Path to the scenario file. (always required) String5
--start_year_tick The tick to start with within a year (optional, default value 1, between6
1 and 24 inclusive) Int7
--max_ticks Maximum allowed number of simulation ticks. (always required, must not8
exceed 1’000) Int9
--log_level The level of log detail that shall be output (always required, either DEBUG,10
INFO or IMPORTANT) String11
--out Path to output file. Uses ’stdout’ by default. String12
--help Usage info

 */

fun main(args: Array<String>) {
    var mapPath: String? = null
    var farmsPath: String? = null
    var scenarioPath: String? = null
    var startYearTick = 1
    var maxTicks: Int? = null
    var logLevel: String? = null
    var outPath: String? = null

    var i = 0
    while (i < args.size) {
        when (args[i]) {
            "--map" -> {
                if (i + 1 < args.size) {
                    mapPath = args[i + 1]
                    i += 2
                } else {
                    throw IllegalArgumentException("Missing value for --map")
                }
            }

            "--farms" -> {
                if (i + 1 < args.size) {
                    farmsPath = args[i + 1]
                    i += 2
                } else {
                    throw IllegalArgumentException("Missing value for --farms")
                }
            }

            "--scenario" -> {
                if (i + 1 < args.size) {
                    scenarioPath = args[i + 1]
                    i += 2
                } else {
                    throw IllegalArgumentException("Missing value for --scenario")
                }
            }

            "--start_year_tick" -> {
                if (i + 1 < args.size) {
                    startYearTick = args[i + 1].toIntOrNull()
                        ?: throw IllegalArgumentException("Invalid value for --start_year_tick")
                    if (startYearTick !in 1..24) {
                        throw IllegalArgumentException("--start_year_tick must be between 1 and 24 inclusive")
                    }
                    i += 2
                } else {
                    throw IllegalArgumentException("Missing value for --start_year_tick")
                }
            }

            "--max_ticks" -> {
                if (i + 1 < args.size) {
                    maxTicks = args[i + 1].toIntOrNull()
                        ?: throw IllegalArgumentException("Invalid value for --max_ticks")
                    if (maxTicks <= 0 || maxTicks > 1000) {
                        throw IllegalArgumentException("--max_ticks must be between 1 and 1000 inclusive")
                    }
                    i += 2
                } else {
                    throw IllegalArgumentException("Missing value for --max_ticks")
                }
            }

            "--log_level" -> {
                if (i + 1 < args.size) {
                    logLevel = args[i + 1]
                    if (logLevel !in listOf("DEBUG", "INFO", "IMPORTANT")) {
                        throw IllegalArgumentException("--log_level must be either DEBUG, INFO or IMPORTANT")
                    }
                    i += 2
                } else {
                    throw IllegalArgumentException("Missing value for --log_level")
                }
            }

            "--out" -> {
                if (i + 1 < args.size) {
                    outPath = args[i + 1]
                    i += 2
                } else {
                    throw IllegalArgumentException("Missing value for --out")
                }
            }

            "--help" -> {
                println(
                    """
                    Usage: 
                    --map Path to the map. (always required) String
                    --farms Path to the file with information about the farms. (always required) String
                    --scenario Path to the scenario file. (always required) String
                    --start_year_tick The tick to start with within a year (optional, default value 1, between 1 and 24 inclusive) Int
                    --max_ticks Maximum allowed number of simulation ticks. (always required, must not exceed 1’000) Int
                    --log_level The level of log detail that shall be output (always required, either DEBUG, INFO or IMPORTANT) String
                    --out Path to output file. Uses ’stdout’ by default. String
                    --help Usage info
                    """.trimIndent()
                )
                return
            }

            else -> {
                throw IllegalArgumentException("Unknown argument: ${args[i]}")
            }
        }
    }

    if (mapPath == null) {
        throw IllegalArgumentException("Missing required argument --map")
    }
    if (farmsPath == null) {
        throw IllegalArgumentException("Missing required argument --farms")
    }
    if (scenarioPath == null) {
        throw IllegalArgumentException("Missing required argument --scenario")
    }
    if (maxTicks == null) {
        throw IllegalArgumentException("Missing required argument --max_ticks")
    }
    if (logLevel == null) {
        throw IllegalArgumentException("Missing required argument --log_level")
    }

    // Configure the logger.
    LogLevel.valueOf(logLevel).let { level ->
        Logger.getInstance().setLogLevel(level)
    }

    // Create print-writer for path
    if (outPath != null && outPath != "stdout") {
        val pw = java.io.PrintWriter(java.io.File(outPath))
        Logger.getInstance().setOutput(pw)
    }

    val env = Environment()
    val mapParser = MapParser(mapPath)
    val farmParser = FarmParser(farmsPath)
    val scenarioParser = ScenarioParser(scenarioPath)
    mapParser.parse(env)
    farmParser.parse(env)
    // mapParser.fixUpFarms(env) => may not be necessary
    scenarioParser.parse(env)
    val sim = Simulator(env, Tick(0, 0, startYearTick))
    sim.run(maxTicks)
}
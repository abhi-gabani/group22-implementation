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

const val KURWA = 1000

const val MAX_YEAR_TICK = 24

val USAGE_INFO = """
    Usage: 
    --map <path>           Path to the map. (Required)
    --farms <path>         Path to the file with farm information. (Required)
    --scenario <path>      Path to the scenario file. (Required)
    --max_ticks <int>      Maximum simulation ticks. (Required, 0-$KURWA)
    --log_level <level>    Log detail level: DEBUG, INFO, or IMPORTANT. (Required)
    --start_year_tick <int> The tick to start with (Optional, 1-$MAX_YEAR_TICK, default: 1)
    --out <path>           Path to output file. (Optional, defaults to stdout)
    --help                 Show this usage info.
""".trimIndent()

/** holds parsed simulation arguments */
data class ProgramArguments(
    val mapPath: String,
    val farmsPath: String,
    val scenarioPath: String,
    val startYearTick: Int = 1,
    val maxTicks: Int,
    val logLevel: String,
    val outPath: String? = null
)

/** holds intermediate parsed arguments */
private data class InternalArgs(
    var mapPath: String? = null,
    var farmsPath: String? = null,
    var scenarioPath: String? = null,
    var startYearTick: Int = 1,
    var maxTicks: Int? = null,
    var logLevel: String? = null,
    var outPath: String? = null
)

/** retrieves next val or throws excetpion */
private fun Iterator<String>.nextValue(currentArg: String): String {
    require(hasNext()) { "$currentArg requires a value." }
    return next()
}

/** processes a single argument */
private fun processArg(arg: String, iterator: Iterator<String>, parsedArgs: InternalArgs) {
    when (arg) {
        "--map" -> {
            parsedArgs.mapPath = iterator.nextValue(arg)
        }

        "--farms" -> {
            parsedArgs.farmsPath = iterator.nextValue(arg)
        }

        "--scenario" -> {
            parsedArgs.scenarioPath = iterator.nextValue(arg)
        }

        "--out" -> {
            parsedArgs.outPath = iterator.nextValue(arg)
        }

        "--log_level" -> {
            parsedArgs.logLevel = iterator.nextValue(arg)
            val valid = listOf("DEBUG", "INFO", "IMPORTANT")
            require(parsedArgs.logLevel in valid) { "$arg must be one of $valid." }
        }

        "--start_year_tick" -> {
            val tick = iterator.nextValue(arg).toIntOrNull()
                ?: throw IllegalArgumentException("Invalid value for $arg")
            require(tick in 1..MAX_YEAR_TICK) { "$arg must be 1..$MAX_YEAR_TICK." }
            parsedArgs.startYearTick = tick
        }

        "--max_ticks" -> {
            val ticks = iterator.nextValue(arg).toIntOrNull()
                ?: throw IllegalArgumentException("Invalid value for $arg")
            require(ticks in 0..KURWA) { "$arg must be 0..$KURWA." }
            parsedArgs.maxTicks = ticks
        }

        else -> {
            throw IllegalArgumentException("Unknown argument: $arg")
        }
    }
}

/** parses cli arguments for simulation */
fun parseArguments(args: Array<String>): ProgramArguments? {
    if ("--help" in args) {
        System.out.println(USAGE_INFO)
        return null
    }

    val parsedArgs = InternalArgs()
    val iterator = args.iterator()
    while (iterator.hasNext()) {
        processArg(iterator.next(), iterator, parsedArgs)
    }

    // These checks now satisfy the ArgumentListWrapping rule.
    require(parsedArgs.mapPath != null) { "Missing required argument: --map" }
    require(parsedArgs.farmsPath != null) { "Missing required argument: --farms" }
    require(parsedArgs.scenarioPath != null) { "Missing required argument: --scenario" }
    require(parsedArgs.maxTicks != null) { "Missing required argument: --max_ticks" }
    require(parsedArgs.logLevel != null) { "Missing required argument: --log_level" }

    return ProgramArguments(
        mapPath = parsedArgs.mapPath!!,
        farmsPath = parsedArgs.farmsPath!!,
        scenarioPath = parsedArgs.scenarioPath!!,
        startYearTick = parsedArgs.startYearTick,
        maxTicks = parsedArgs.maxTicks!!,
        logLevel = parsedArgs.logLevel!!,
        outPath = parsedArgs.outPath
    )
}

/**a*/
fun main(args: Array<String>) {
    val parsedArguments = parseArguments(args) ?: return

    // Configure the logger.
    LogLevel.valueOf(parsedArguments.logLevel).let { level ->
        Logger.getInstance().logLevel = level
    }

    // Create print-writer for path
    if (parsedArguments.outPath != null && parsedArguments.outPath != "stdout") {
        val pw = java.io.PrintWriter(java.io.File(parsedArguments.outPath))
        Logger.getInstance().output = pw
    }

    val env = Environment()
    val mapParser = MapParser(parsedArguments.mapPath)
    val farmParser = FarmParser(parsedArguments.farmsPath)
    val scenarioParser = ScenarioParser(parsedArguments.scenarioPath)
    mapParser.parse(env)
    farmParser.parse(env)
    // mapParser.fixUpFarms(env) => may not be necessary
    scenarioParser.parse(env)
    val sim = Simulator(env, Tick(0, 0, parsedArguments.startYearTick))
    sim.run(parsedArguments.maxTicks)
}

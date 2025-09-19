package de.unisaarland.cs.se.selab.parser

import com.github.erosb.jsonsKema.FormatValidationPolicy
import com.github.erosb.jsonsKema.JsonParser
import com.github.erosb.jsonsKema.SchemaLoader
import com.github.erosb.jsonsKema.Validator
import com.github.erosb.jsonsKema.ValidatorConfig
import de.unisaarland.cs.se.selab.logger.Logger
import de.unisaarland.cs.se.selab.simulation.Environment
import java.nio.file.Files
import java.nio.file.Paths

class FarmParser(
    private val path: String
) {
    private fun parseMachines(json: JSONObject, environment: Environment) {}

    private fun parseMachine(json: JSONObject, environment: Environment) {}

    private fun parseSowingPlans(json: JSONObject, environment: Environment) {}

    private fun parseSowingPlan(json: JSONObject, environment: Environment) {}

    private fun parseFarms(json: JSONObject, environment: Environment) {}

    private fun parseFarm(json: JSONObject, environment: Environment) {}

    fun parse(environment: Environment) {
        // load schema text
        val schemaText = Files.readString(
            Paths.get(ClassLoader.getSystemResource("schema/farms.schema").toURI())
        )
        val schemaJsonValue = JsonParser(schemaText).parse()
        val schema = SchemaLoader(schemaJsonValue).load()

        // load instance JSON
        val instanceText = Files.readString(
            Paths.get(path)
        )
        val instanceJsonValue = JsonParser(instanceText).parse()

        // create validator
        val validator = Validator.create(schema, ValidatorConfig(FormatValidationPolicy.ALWAYS))

        // validate
        val result = validator.validate(instanceJsonValue)
        if (result != null) {
            Logger.getInstance().logFileInvalid(path)
        }
    }
}
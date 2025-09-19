package de.unisaarland.cs.se.selab.parser

import com.github.erosb.jsonsKema.FormatValidationPolicy
import com.github.erosb.jsonsKema.IJsonValue
import com.github.erosb.jsonsKema.JsonParser
import com.github.erosb.jsonsKema.SchemaLoader
import com.github.erosb.jsonsKema.Validator
import com.github.erosb.jsonsKema.ValidatorConfig
import de.unisaarland.cs.se.selab.entity.Cloud
import de.unisaarland.cs.se.selab.incident.BasicIncidentProperties
import de.unisaarland.cs.se.selab.incident.CityExpansionIncident
import de.unisaarland.cs.se.selab.incident.Incident
import de.unisaarland.cs.se.selab.logger.Logger
import de.unisaarland.cs.se.selab.simulation.Environment
import java.nio.file.Files
import java.nio.file.Paths

class ScenarioParser(
    private val path: String
) {
    fun parseClouds(json: IJsonValue, e: Environment): List<Cloud> {
        val jsonArray = json.requireArray()
        val clouds = mutableListOf<Cloud>()
        for (jsonValue in jsonArray.elements) {
            val cloud = parseCloud(jsonValue, e)
            clouds.add(cloud)
        }
        return clouds
    }
    fun parseIncidents(json: IJsonValue, e: Environment): List<Incident> {
        val jsonArray = json.requireArray()
        val incidents = mutableListOf<Incident>()
        for (jsonValue in jsonArray.elements) {
            val incident = parseIncident(jsonValue, e)
            incidents.add(incident)
        }
        return incidents
    }
    fun parseCloud(json: IJsonValue, e: Environment): Cloud {
        // id location duration amount
        val jsonObject = json.requireObject()
        val id = jsonObject.get("id")!!.requireInt()
        val location = jsonObject.get("location")!!.requireInt()
        val duration = jsonObject.get("duration")!!.requireInt()
        val amount = jsonObject.get("amount")!!.requireInt()
        return Cloud(e.getTileById(location)!!, duration, amount, id, 0)
    }
    fun parseIncident(json: IJsonValue, e: Environment): Incident {
        //  id, type, tick
        val jsonObject = json.requireObject()
        val id = jsonObject.get("id")!!.requireInt()
        val type = jsonObject.get("type")!!.requireString()
        val tick = jsonObject.get("tick")!!.requireInt()
        val duration = jsonObject.get("duration")?.requireInt() ?: 0
        val location = jsonObject.get("location")?.requireInt()?.let { e.getTileById(it) }
        val radius = jsonObject.get("radius")?.requireInt()
        val props = BasicIncidentProperties(id, duration, tick, location, radius)
        TODO("extend with other incident types")
    }
    fun parse(e: Environment) {
        // load schema text
        val schemaText = Files.readString(
            Paths.get(ClassLoader.getSystemResource("schema/scenario.schema").toURI())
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

        val clouds = parseClouds(instanceJsonValue.requireObject().get("clouds")!!, e)
        e.clouds.addAll(clouds)
        val incidents = parseIncidents(instanceJsonValue.requireObject().get("incidents")!!, e)
        e.incidents.addAll(incidents)
    }
}
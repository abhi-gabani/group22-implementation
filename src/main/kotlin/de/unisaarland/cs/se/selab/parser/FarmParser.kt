package de.unisaarland.cs.se.selab.parser

import com.github.erosb.jsonsKema.FormatValidationPolicy
import com.github.erosb.jsonsKema.IJsonObject
import com.github.erosb.jsonsKema.IJsonValue
import com.github.erosb.jsonsKema.JsonParser
import com.github.erosb.jsonsKema.SchemaLoader
import com.github.erosb.jsonsKema.Validator
import com.github.erosb.jsonsKema.ValidatorConfig
import de.unisaarland.cs.se.selab.entity.Machine
import de.unisaarland.cs.se.selab.logger.Logger
import de.unisaarland.cs.se.selab.simulation.Environment
import de.unisaarland.cs.se.selab.simulation.Farm
import de.unisaarland.cs.se.selab.simulation.SowingPlan
import java.nio.file.Files
import java.nio.file.Paths

class FarmParser(
    private val path: String
) {
    private fun parseMachines(json: IJsonValue, environment: Environment) : List<Machine> {
        val jsonArray = json.requireArray()
        val machines = mutableListOf<Machine>()
        for (jsonValue in jsonArray.elements) {
            val machine = parseMachine(jsonValue, environment)
            machines.add(machine)
        }
        return machines
    }

    private fun parseMachine(json: IJsonValue, environment: Environment) : Machine {}

    private fun parseSowingPlans(json: IJsonValue, environment: Environment) : List<SowingPlan> {
        val jsonArray = json.requireArray()
        val sowingPlans = mutableListOf<SowingPlan>()
        for (jsonValue in jsonArray.elements) {
            val sowingPlan = parseSowingPlan(jsonValue, environment)
            sowingPlans.add(sowingPlan)
        }
        return sowingPlans
    }

    private fun parseSowingPlan(json: IJsonValue, environment: Environment) : SowingPlan {}

    private fun parseFarms(json: IJsonValue, environment: Environment): List<Farm> {
        val jsonArray = json.requireArray()
        val farms = mutableListOf<Farm>()
        for (jsonValue in jsonArray.elements) {
            val farm = parseFarm(jsonValue.requireObject(), environment)
            farms.add(farm)
        }
        return farms
    }

    private fun parseFarm(json: IJsonValue, environment: Environment): Farm {
        /*
        "id",
        "name",
        "farmsteads",
        "fields",
        "plantations",
        "machines",
        "sowingPlans"
         */
        val jsonObject = json.requireObject()
        val id = jsonObject.get("id")!!.requireInt()
        val name = jsonObject.get("name")!!.requireString()
        val farmsteads = jsonObject.get("farmsteads")!!.requireArray()
        val fields = jsonObject.get("fields")!!.requireArray()
        val plantations = jsonObject.get("plantations")!!.requireArray()
        val machines = jsonObject.get("machines")!!.requireArray()
        val sowingPlans = jsonObject.get("sowingPlans")!!.requireArray()
        val farm = Farm(id, name.value)
        farmsteads.elements.map { it.requireInt() }.map { environment.getTileById(it) }.forEach {
            if(it == null) throw IllegalArgumentException("Farmstead tile with id ${it} does not exist")
            farm.registerOwnedTile(it)
        }
        fields.elements.map { it.requireInt() }.map { environment.getTileById(it) }.forEach {
            if (it == null) throw IllegalArgumentException("Field tile with id ${it} does not exist")
            farm.registerOwnedTile(it)
        }
        plantations.elements.map { it.requireInt() }.map { environment.getTileById(it) }.forEach {
            if (it == null) throw IllegalArgumentException("Plantation tile with id ${it} does not exist")
            farm.registerOwnedTile(it)
        }
        parseMachines(machines, environment).forEach { farm.registerOwnedMachine(it) }
        parseSowingPlans(sowingPlans, environment).forEach { farm.addSowingPlan(it) }
        return farm
    }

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

        val farms = parseFarms(instanceJsonValue.requireObject().get("farms")!!, environment)
        for (f in farms) {
            environment.addFarm(f)
        }
    }
}
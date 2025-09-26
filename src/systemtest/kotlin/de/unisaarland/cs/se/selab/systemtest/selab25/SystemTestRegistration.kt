package de.unisaarland.cs.se.selab.systemtest.selab25

import de.unisaarland.cs.se.selab.systemtest.selab25.basictests.ExampleSystemTest
import de.unisaarland.cs.se.selab.systemtest.selab25.basictests.FarmParserTest
import de.unisaarland.cs.se.selab.systemtest.selab25.basictests.FarmToMap
import de.unisaarland.cs.se.selab.systemtest.selab25.basictests.FarmsteadJoin
import de.unisaarland.cs.se.selab.systemtest.selab25.basictests.IncidentSystemTest
import de.unisaarland.cs.se.selab.systemtest.selab25.basictests.MachineReturns
import de.unisaarland.cs.se.selab.systemtest.selab25.basictests.MachineStuck
import de.unisaarland.cs.se.selab.systemtest.selab25.basictests.MachineStuck1
import de.unisaarland.cs.se.selab.systemtest.selab25.basictests.MachineStuck2
import de.unisaarland.cs.se.selab.systemtest.selab25.basictests.MachineStuck3
import de.unisaarland.cs.se.selab.systemtest.selab25.basictests.MutantTestSowingPlan
import de.unisaarland.cs.se.selab.systemtest.selab25.basictests.ParserTest
import de.unisaarland.cs.se.selab.systemtest.selab25.basictests.Scenario3
import de.unisaarland.cs.se.selab.systemtest.selab25.basictests.Scenario4

/**
 * Used for test registration
 */
object SystemTestRegistration {
    /**
     * Register your tests to run against the reference implementation!
     * This can also be used to debug our system test, or to see if we
     * understood something correctly or not (everything should work
     * the same as their reference implementation)
     */
    fun registerSystemTestsForReferenceImplementation(testSuite: SELab25TestSuite) {
        testSuite.registerTest(ExampleSystemTest())
        testSuite.registerTest(Scenario3())
        testSuite.registerTest(Scenario4())
        testSuite.registerTest(MachineStuck())
        // testSuite.registerTest(SysTest1())
        // testSuite.registerTest(SysTest2())
        testSuite.registerTest(ParserTest())
        testSuite.registerTest(FarmsteadJoin())
        testSuite.registerTest(MutantTestSowingPlan())
        testSuite.registerTest(FarmToMap())
        testSuite.registerTest(MachineReturns())
        testSuite.registerTest(FarmParserTest())
        testSuite.registerTest(MachineStuck1())
        testSuite.registerTest(MachineStuck2())
        testSuite.registerTest(MachineStuck3())
        testSuite.registerTest(IncidentSystemTest())
    }

    /**
     * Register the tests you want to run against the validation mutants here!
     * The test only check validation, so they log messages will only possibly
     * be incorrect during the parsing/validation.
     * Everything after 'Simulation start' works correctly
     */
    fun registerSystemTestsMutantValidation(testSuite: SELab25TestSuite) {
        testSuite.registerTest(ExampleSystemTest())
        testSuite.registerTest(Scenario3())
        testSuite.registerTest(Scenario4())
        testSuite.registerTest(MachineStuck())
        // testSuite.registerTest(SysTest1())
        // testSuite.registerTest(SysTest2())
        testSuite.registerTest(ParserTest())
        testSuite.registerTest(FarmsteadJoin())
        testSuite.registerTest(MutantTestSowingPlan())
        testSuite.registerTest(FarmToMap())
        testSuite.registerTest(MachineReturns())
        testSuite.registerTest(FarmParserTest())
        testSuite.registerTest(MachineStuck1())
        testSuite.registerTest(MachineStuck2())
        testSuite.registerTest(MachineStuck3())
        testSuite.registerTest(IncidentSystemTest())
    }

    /**
     * The same as above, but the log message only (possibly) become incorrect
     * from the 'Simulation start' log onwards
     */
    fun registerSystemTestsMutantSimulation(testSuite: SELab25TestSuite) {
        testSuite.registerTest(ExampleSystemTest())
        testSuite.registerTest(Scenario3())
        testSuite.registerTest(Scenario4())
        testSuite.registerTest(MachineStuck())
        // testSuite.registerTest(SysTest1())
        // testSuite.registerTest(SysTest2())
        testSuite.registerTest(ParserTest())
        testSuite.registerTest(FarmsteadJoin())
        testSuite.registerTest(MutantTestSowingPlan())
        testSuite.registerTest(FarmToMap())
        testSuite.registerTest(MachineReturns())
        testSuite.registerTest(FarmParserTest())
        testSuite.registerTest(MachineStuck1())
        testSuite.registerTest(MachineStuck2())
        testSuite.registerTest(MachineStuck3())
        testSuite.registerTest(IncidentSystemTest())

    }
}

# Implementation Report

## Individual Contributions

The following table summarizes the actual contributions of each group member, including deviations from the planned
responsibilities.
The "implemented components" column should only include major contributions to the respective components (i.e., no
bugfixes or small additions to existing components).

| Member   | Implemented Components                                                                                         | Testing Contributions                                                         | Additional Work                                                            |
|----------|----------------------------------------------------------------------------------------------------------------|-------------------------------------------------------------------------------|----------------------------------------------------------------------------|
| Kamila   | BeeHappyIncident, CityExpansionIncident, DroughtIncident, Main                                                 | Broken machine, City expansion, BFS (unit).                                   | Fixing detekt issues, managing git merging/merge conflicts                 |
|          | Logger (all), FarmParser, MapParser, ScenarioParser, FarmValidator,                                            | Debugging system tests, writing system tests for validation, finding mutants. | set up off-site project structure before impl, moved all to SE gitlab.     |
|          | MapValidator, ScenarioValidator, data classes, BFS, bug fixes to Cloud/Machine, Simulator, Farm, Environment   |                                                                               | Git repo management (clean up branches, resolve merge conflicts, etc).     |
| Abhi     | PlantationTile, FieldTile, Cutting and Mowing Action, some parts of Machine logic, Environment and Farm        | System tests, CloudTesting, MachineTesting, EnvironmentUnitTest, PlantsTests  | Fixing detekt issues, help with parser bug search, json files, bug finding |
| Abhijeet | Clouds, Machine, AnimalAttackIncident, CloudCreation Incident, BrokenMachine, CityExpansion Incident           | CloudTesting, ParserTesting                                                   | trying to find small bug in other components                               |
| Aryan    | Farm, FarmHandler, environment, Simulator, Tile, parts of machine logic, PlantationPlant + help with the plant | system tests                                                                  | helping with debugging cloud, machine, plants                              |
| Denys    | Plant, PlantationPlant, FieldPlant, Pumpkin, Oat, Wheat, Potato, Grape, Cherry, Almond, Apple, Tile            | plants(unit), system tests                                                    | small unit tests for simulator                                             |
| Mika     | Machine, Cloud, SowingAction, WeedingAction, help with Farm.moveMachines                                       | general system tests, integration tests for machine, unit tests for actions   | small fixes in bfs and farm                                                |

---

## Adjustments from the Implementation Plan

- Some of the incidents got reassigned to other group members due to their greater involvement with certain simulation
  components.
- Implementation was finished late, but enough time was reserved in the days 5-7 of the implementation plan to deal with
  it.

---

## Detailed Timeline

For each student, this section should provide a detailed day-by-day timeline of their activities and progress.

### Kamila

- **Day -1**: Fulfill day -1 of the implementation plan.
- **Day 1**: Move the repo to the SE gitlab. Implement Main.kt, set up the development environment. Implement MapParser.
- **Day 2**: Work on MapParser and ScenarioParser.
- **Day 3**: Finalize the basic parser with minimum validation. Fixing 600 detekt issues. Debug schema validator.
- **Day 4**: Fixing detekt issues in the whole codebase all day. Implement MagicGobbler.
- **Day 5**: Bug fixes in the parser, implement most validation components for MapParser and FarmParser. All MapParser
  tests pass. Implement some incidents.
- **Day 6**: Implement validation components for FarmParser and ScenarioParser. Fix bugs in other simulation components.
- **Day 7**: Fix issues with more stringent parser validation, deal with the fallout from code review, probe spec 
  behaviours, bug fixes in cloud/farm.
- **Day 8**: Fix bugs in incidents, city expansion + sowing plan validation, implement the first validation system
  test with intent of finding a mutant. Fix animal attacks: make them additive. Debug and fix infinite loop in Pumpkin.
  Continue work on system tests. 
- **Day 9**: Bug fix in Simulator: tick farms by increasing ID. Start code cleanup and add heredoc comments that
  explain the purpose of various simulation components. Remove usages of the magic gobbler. Document checks made by
  the farm validator. Implement more system tests, this time trying to probe for TerraNullus and NotInMyBackyard.
  Bug fixes in machine action logic and bee happy incident.
- **Day 10**: Rewrite some pipeline logic in the simulator. Clean up deadcode. Relax the farm parser. Fix a class
  cast exception regarding tiles. System test for broken machine getting stuck. Bug fix for drought moisture resetting.
  More system tests for validation. Find "NotInMyBackyard". Update the report and remove commented out code from various
  bits of the codebase. Fix sowing plan logic.
- **Day 11**: SoPra is over, but try to implement some more tests and get all 100/100 tests for sport. 

### Abhi

- **Day -1**: writing the skeleton of the project for Farm, Environment and some classes.
- **Day 1**: Started implementing some farm logic and Environment
- **Day 2**: implementation of plantation and field tiles, mowing action
- **Day 3**: implementation and help with farm actions, cutting action
- **Day 4**: some UnitTesting of Environment and cloud and some bug fixing
- **Day 5**: 'Scenario3 IMPORTANT' Systemtest and machineStuck Systemtest and bug fixing
- **Day 6**: Testing of some Plants and looking for SystemTest fail error.
- **Day 7**: had exam, wrote some system tests and created many json files and debugging 
- **Day 8**:  bug search, wrote system tests, fixed some bugs in cloud creation, 
- **Day 9**:  wrote some unit tests, system tests about machine to find mutants, debugging
- **Day 10**: bug fixing in harvest estimation, wrote system tests for that, found half the mutants
- **Day 11**: wrote Unit tests about Apple, Almond, Cherry, Potato, Oat, Pumpkin

### Abhijeet

- **Day -1**: helped the group to write the skeleton of the project for some classes.
- **Day 1**: Started implementing the Cloud logic
- **Day 2**: Implementation of Cloud logic and Machine logic
- **Day 3**: Resolved Detekt issues to ensure the project could build successfully, and fixed minor problems in the Cloud and Machine implementations.
- **Day 4**: UnitTesting of the Cloud movement and trying to fix some minor bugs in the project, basic implementation
- of BrokenMachine incident, Cloud Creation Incident, Animal Attack Incident, City Expansion Incident, HarvestingAction, IrrigationAction
- **Day 5**: Cross-checked incident implementations, resolved minor issues, and wrote unit tests for the FarmParser.
- **Day 6**: Tested validation components for FarmParser and ScenarioParser, and fixed bugs in the Cloud class. 
- **Day 7**: Helped writing various scenario for the parser and checking its validation, MapParser, FarmParser
- **Day 8**: Helped track down bugs in multiple areas (plant damage, incident damage, affected tiles etc), wrote scenarios for these cases, and created a large set of JSON files to test them
- **Day 9**: Added more system tests, debugged outputs, and fixed minor issues across the codebase.
- **Day 10**: Expanded system testing, reviewed various scenarios for potential bugs, attended office hours, and helped the team identify and resolve the last major bugs.
- **Day 11**: Added additional unit tests, cleaned up existing tests, and improved their quality.

### Aryan

- **Day 1**: implementing the basic methods in the classes
- **Day 2**: implementing tile, plantationPlant and some farm
- **Day 3**: implementing the farm
- **Day 4**: fixing the detekt issues and trying to get the implementation running, simulator class
- **Day 5**: debugging mostly and writing system tests
- **Day 6**: I had an exam and also changed some part of the logic of the choose machine and perform action machine and also debugging cloud
- **Day 7**: one small unit test and also writing system test
- **Day 8**: writing more system tests and trying to improve the logic of the machine in farm
- **Day 9**: writing system test, trying to find bugs in the logic and implementation and trying to also find the mutants
- **Day 10**: again writing more system tests going to the office hours and writing unit tests
- **Day 11**: writing unit tests, commenting the code, fixing some magic numbers

### Denys

- **Day 1**: Implementing basic structure of the classes, started implementing logic 
- **Day 2**: Implementing methods used in machine logic 
- **Day 3**: Fixing detekt issues
- **Day 4**: Changing harvest estimate logic, writing unit tests, fixing bugs and detekt issues
- **Day 5**: System testing, finalising plants 
- **Day 6**: Debugging system tests, reading forum, fixing bugs related to specification, had an exam in another course
- **Day 7**: Fixing a lot of bugs by registering the implementation against the reference implementation, debugging and writing more system tests
- **Day 8**: Helping to change some logic in harvesting action, writing system tests and fixing minor bugs in plants, looking through the fields once again
- **Day 9**: Writing and registering more system tests for mutants, identifying buggy parts of the code and fixing them
- **Day 10**: Writing system tests, finding remaining mutants, attending office hours
- **Day 11**: Writing more unit and system test, trying to find some remaining issues. Fixing magic numbers for plants

### Mika

- **Day -1**: Implemented basic structure for bfs and entity classes
- **Day 1**: Worked on cloud and machine w/ focus on cloud
- **Day 2**: Finished core logic for cloud and machine
- **Day 3**: Fixed detekt issues and started integration tests for machine
- **Day 5**: Fixed more detekt issue and bugs in farm, cloud and actions
- **Day 6**: More bug fixes in various components, more tests for machine+scenario parser+sowing action
- **Day 7**: Write extensive system tests for consecutive city expansion incidents, help debugging other system tests
- **Day 8**: Testing additional incidents (bee happy), fix major bug in the recursive perform action logic, more system tests
- **Day 9**: add more irrigation tests, more cloud system tests
- **Day 10**: register and implement more system tests, helped fixing and debugged the last few remaining bugs
- **Day 11**: more unit tests, code cleanup, report

---

## Usage of Generative AI

No GenAI was used.

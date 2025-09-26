# Implementation Report

## Individual Contributions

The following table summarizes the actual contributions of each group member, including deviations from the planned
responsibilities.
The "implemented components" column should only include major contributions to the respective components (i.e., no
bugfixes or small additions to existing components).

| Member   | Implemented Components                                                                               | Testing Contributions                                                       | Additional Work                                 |
|----------|------------------------------------------------------------------------------------------------------|-----------------------------------------------------------------------------|-------------------------------------------------|
| Kamila   | BeeHappyIncident, CityExpansionIncident, DroughtIncident, Main                                       | Broken machine, BFS (unit).                                                 | Fixing detekt issues, implementation report,    |
|          | Logger, FarmParser, MapParser, ScenarioParser, FarmValidator,                                        | Debugging system tests.                                                     | set up off-site project structure before impl.  |
|          | MapValidator, ScenarioValidator, data classes, BFS, MagicGobbler                                     |                                                                             | Git repo management (clean up branches, resolve |
|          |                                                                                                      |                                                                             | merge conflicts, etc).                          |
| Abhi     |                                                                                                      |                                                                             |                                                 |
| Abhijeet | Clouds, Machine, AnimalAttackIncident, CloudCreation Incident, BrokenMachine, CityExpansion Incident | CloudTesting, ParserTesting                                                 | trying to find small bug in other components    |
| Aryan    | Farm, FarmHandler, environment, Tile, parts of machine logic, PlantationPlant + help with the plant  | system tests                                                                | helping with debugging cloud, machine, plants   |
| Denys    |                                                                                                      |                                                                             |                                                 |
| Mika     | Machine, Cloud, SowingAction, WeedingAction, help with Farm.moveMachines                             | general system tests, integration tests for machine, unit tests for actions | small fixes in bfs and farm                     |
| Member   | Implemented Components                                                                              | Testing Contributions       | Additional Work                                 |
|----------|-----------------------------------------------------------------------------------------------------|-----------------------------|-------------------------------------------------|
| Kamila   | BeeHappyIncident, CityExpansionIncident, DroughtIncident, Main                                      | Broken machine, BFS (unit). | Fixing detekt issues, implementation report,    |
|          | Logger, FarmParser, MapParser, ScenarioParser, FarmValidator,                                       | Debugging system tests.     | set up off-site project structure before impl.  |
|          | MapValidator, ScenarioValidator, data classes, BFS, MagicGobbler                                    |                             | Git repo management (clean up branches, resolve |
|          |                                                                                                     |                             | merge conflicts, etc), debugging clouds.        |
| Abhi     |                                                                                                     |                             |                                                 |
| Abhijeet |                                                                                                     |                             |                                                 |
| Aryan    | Farm, FarmHandler, environment, Tile, parts of machine logic, PlantationPlant + help with the plant | system tests                | helping with debugging cloud, machine, plants   |
| Denys    | Plant, PlantationPlant, FieldPlant, Pumpkin, Oat, Wheat, Potato, Grape, Cherry, Almond, Apple, Tile | plants(unit), system tests  |                                                 |
| Mika     |                                                                                                     |                             |                                                 |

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
- **Day 6**: Implement validation components for FarmParser and ScenarioParser.

### Abhi

- ...

### Abhijeet

- **Day -1**: helped the group to write the skeleton of the project for some classes.
- **Day 1**: Started implementing the Cloud logic
- **Day 2**: Implementation of Cloud logic and Machine logic
- **Day 3**: Fixing detekt issue of the Project to build, fixing minor issue in Cloud and Machine
- **Day 4**: UnitTesting of the Cloud movement and trying to fix some minor bugs in the project, implemented the
  incidents
- **Day 5**: Cross-checking of the incidents, fixing minor issues and unit testing of the farm parser
- **Day 6**: Testing of validation components for FarmParser and ScenarioParser.

### Aryan

- **Day 1**: implementing the basic methods in the classes
- **Day 2**: implementing tile, plantationPlant and some farm
- **Day 3**: implementing the farm
- **Day 4**: fixing the detekt issues and trying to get the implementation running
- **Day 5**: debugging mostly and writing system tests
- **Day 6**: I had an exam and also changed some part of the logic of the choose machine and perform action machine and also debugging cloud

### Denys

- **Day 1**: Implementing basic structure of the classes, started implementing logic 
- **Day 2**: Implementing methods used in machine logic 
- **Day 3**: Fixing detekt issues
- **Day 4**: Changing harvest estimate logic, writing unit tests, fixing bugs and detekt issues
- **Day 5**: System testing, finalising plants 
- **Day 6**: Debugging system tests, reading forum, fixing bugs related to specification, had an exam in another course

### Mika

- **Day -1**: Implemented basic structure for bfs and entity classes
- **Day 1**: Worked on cloud and machine w/ focus on cloud
- **Day 2**: Finished core logic for cloud and machine
- **Day 3**: Fixed detekt issues and started integration tests for machine
- **Day 5**: Fixed more detekt issue and bugs in farm, cloud and actions
- **Day 6**: More bug fixes in various components, more tests for machine+scenario parser+sowing action

---

## Usage of Generative AI

Choose the correct option that applies to each individual student (if you diverted from your initial statement in the
implementation plan, make sure to explicitely state it here):

**Alice:**
*Option 1:*
We did not use generative AI in the implementation phase (neither for code-completion, rewriting code, nor testing).

*Option 2:*
(insert tool names properly; if applicable add links or add version numbers of the used tools)
Alice used the following tools in the implementation phase:
Tool-1 for code completion and tool Tool-2 for ... . In addition, she used Tool-3 for ...

**Bob:**
...

In case of option 2, add additional sentences in which you provide more details on which tools you used for which
specific tasks and to which extent.

We are aware of the potential dangers of using these tools and take full responsibility for any code, documents and
other content produced during the group phase.

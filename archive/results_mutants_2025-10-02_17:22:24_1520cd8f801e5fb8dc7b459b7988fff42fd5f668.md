# Test Result
Commit: 1520cd8f801e5fb8dc7b459b7988fff42fd5f668

The mutant detection was not run, as not all of your registered tests pass against the reference.

See a detailed result of your tests below.

## Tests registered for validation mutants
| Test Name | Result | Description |
| ----------- | ------- | -------- |
| ExampleTest |✅ (Success) | Tests statistics after 0 ticks. |
| Scenario 3 IMPORTANT level test |✅ (Success) | Tests ordering of IMPORTANT log levels for scenario 3 of the script |
| Scenario 4 test |❌ (Failure) |  |
| MachineStuck test |✅ (Success) | Tests if machine traverses through a village tile, and after harvesting is able to return or not |
| Parser test |✅ (Success) | Tests parser, if it validates correctly |
| Adjoin test: Farmstead |✅ (Success) | Tests if a farmtead of farm can adjoin field or plantation tiles of other farm |
| MutantTestSowingPlan |✅ (Success) | Tests for sowing plans containing a plant that the farm cannot plant |
| MachineReturns test |✅ (Success) | Tests if machine traverses through a village tile, and after harvesting is able to return to other shed |
| Farm Parser |✅ (Success) | Tests if a farmtead of farm can adjoin field or plantation tiles of other farm |
| Harvest estimate 2 sowing plans and 1 apple plantation |✅ (Success) | simulate the scenario for 40 ticks and check if the outputs for harvest estimate are correct |
| Pass Mutants Again |✅ (Success) | should pass 2 mutants |
| irrigate 50 below |✅ (Success) | do we need to irrigate for 50 below the required moisture |
| Multiple Bee happy incidents Arian Version |✅ (Success) | how is the effect applied in bee happy incidents Arian version |
| do we print harvest change |✅ (Success) | do we print harvest change?? |
| 2 machine do cutting action |✅ (Success) | two machine do cutting action |
| 2 machine do harvesting action |✅ (Success) | two machines with low cooldown do Harvesting action |
| irrigation on a disconnected map |✅ (Success) | irrigation on a disconnected map |
| Harvest Estimate Abhi version |✅ (Success) | checking for every order for |
| MachineStuck Action continuation test |✅ (Success) | Tests if machine traverses through a village tile, and after harvesting is able to traverse village again to harvest or not |
| Animal Attack on field with no plants |✅ (Success) | logg fields without plant as well |
| My City |✅ (Success) | just testing city expansion, with cloud dissipation |
| My City V1 |✅ (Success) | validation test if we can have a city expansion on a tile which is not adjoined to village but will be after one tick |
| My City V3 |✅ (Success) | validation test if we can have a city expansion on tile adjooining forest |
| two cuttings |✅ (Success) | two cutting, one almond one apple |
| MachineReturns test |✅ (Success) | Tests if machine traverses through a village tile, and after harvesting is able to return to other shed |
| raining on the tile after drought |✅ (Success) | we have a field with a very low moisture capacity, where there is a cloud and we rain there every tick |
| Animal attack resetting mowing |✅ (Success) | animal attack on plantation |
| Cloud ID |✅ (Success) | Tests if clouds are getting right ids in cloud formation merge |
| raining on the tile after drought |✅ (Success) | we have a field with a very low moisture capacity, where there is a cloud and we rain there every tick |
| PumpKinMutant |✅ (Success) | To see if we log the potato tile in affected tiles |
| Bee happy Potato 1 |✅ (Success) | if this passes against their impl, we change ours |
| Harvesting |✅ (Success) | checking for every order for |
| Harvesting1 |✅ (Success) | idk what i'm testing here, but this should pass, if not we have a problem |
| Tests how Bee happy incidents interact with Drought v2 |✅ (Success) | Tests how Bee happy incidents interact with Drought v2 |
| Huge simulation for huge guys |✅ (Success) | 4 tiles, 1 bee happy |
| MachineHarvesting Village |✅ (Success) | Tests if machine traverses through a village tile, and after harvesting is able to return to other shed |
| MachineHarvesting Village |✅ (Success) | Tests if machine traverses through a village tile, and after harvesting is able to return to other shed |
| MutantTestCloud |✅ (Success) |  |
| grape late harvest |✅ (Success) | harvesting the grape late |
| Sowing Action With Cloud Raining System Test |✅ (Success) | tile with capacity 30 |
| Empty Map |✅ (Success) | Map contains a tile linked to a farm that doesn't exist in the farms JSON. |
| Everything |✅ (Success) | testing every machine, every plant, every incident |
| EverythingRest |✅ (Success) | testing every machine, every plant, every incident, rest part incl statistics |
| My City V3 |✅ (Success) | validation test if we can have a city expansion on tile adjooining village |
| Machine that's outside of a shed. |✅ (Success) | Self-explanatory, isn't it? |
| Machine that's outside of a shed (but on a non-farmstead tile). |✅ (Success) | Self-explanatory, isn't it? |
| City expansion on neighbouring tiles. |✅ (Success) | Self-explanatory, isn't it? |
| Machine that's outside of a shed (but on a non-farmstead tile, non-shed tile). |✅ (Success) | Self-explanatory, isn't it? |
| Field Belongs to (Validation) |✅ (Success) | Should not validate, cause field belongs to a farm, but the farm does not have them |
| Sowing Plan25 |✅ (Success) | testing every machine, every plant, every incident, rest part incl statistics |
| Brocken Machine test, harvesting |✅ (Success) | harvesting with delay because of the incident |
| Sowing Plan |✅ (Success) | testing every machine, every plant, every incident, rest part incl statistics |
| Apple test |✅ (Success) | Tests plant Apple |
| Jesus1 |✅ (Success) | sowing radius |

## Tests registered for simulation mutants
| Test Name | Result | Description |
| ----------- | ------- | -------- |
| ExampleTest |✅ (Success) | Tests statistics after 0 ticks. |
| Scenario 3 IMPORTANT level test |✅ (Success) | Tests ordering of IMPORTANT log levels for scenario 3 of the script |
| Scenario 4 test |❌ (Failure) |  |
| MachineStuck test |✅ (Success) | Tests if machine traverses through a village tile, and after harvesting is able to return or not |
| Parser test |✅ (Success) | Tests parser, if it validates correctly |
| Adjoin test: Farmstead |✅ (Success) | Tests if a farmtead of farm can adjoin field or plantation tiles of other farm |
| MutantTestSowingPlan |✅ (Success) | Tests for sowing plans containing a plant that the farm cannot plant |
| MachineReturns test |✅ (Success) | Tests if machine traverses through a village tile, and after harvesting is able to return to other shed |
| Farm Parser |✅ (Success) | Tests if a farmtead of farm can adjoin field or plantation tiles of other farm |
| Harvest estimate 2 sowing plans and 1 apple plantation |✅ (Success) | simulate the scenario for 40 ticks and check if the outputs for harvest estimate are correct |
| Pass Mutants Again |✅ (Success) | should pass 2 mutants |
| irrigate 50 below |✅ (Success) | do we need to irrigate for 50 below the required moisture |
| Multiple Bee happy incidents Arian Version |✅ (Success) | how is the effect applied in bee happy incidents Arian version |
| do we print harvest change |✅ (Success) | do we print harvest change?? |
| 2 machine do cutting action |✅ (Success) | two machine do cutting action |
| 2 machine do harvesting action |✅ (Success) | two machines with low cooldown do Harvesting action |
| irrigation on a disconnected map |✅ (Success) | irrigation on a disconnected map |
| Harvest Estimate Abhi version |✅ (Success) | checking for every order for |
| MachineStuck Action continuation test |✅ (Success) | Tests if machine traverses through a village tile, and after harvesting is able to traverse village again to harvest or not |
| Animal Attack on field with no plants |✅ (Success) | logg fields without plant as well |
| My City |✅ (Success) | just testing city expansion, with cloud dissipation |
| My City V1 |✅ (Success) | validation test if we can have a city expansion on a tile which is not adjoined to village but will be after one tick |
| My City V3 |✅ (Success) | validation test if we can have a city expansion on tile adjooining forest |
| two cuttings |✅ (Success) | two cutting, one almond one apple |
| MachineReturns test |✅ (Success) | Tests if machine traverses through a village tile, and after harvesting is able to return to other shed |
| raining on the tile after drought |✅ (Success) | we have a field with a very low moisture capacity, where there is a cloud and we rain there every tick |
| Animal attack resetting mowing |✅ (Success) | animal attack on plantation |
| Cloud ID |✅ (Success) | Tests if clouds are getting right ids in cloud formation merge |
| PumpKinMutant |✅ (Success) | To see if we log the potato tile in affected tiles |
| DetachedMap |✅ (Success) |  |
| Bee happy Potato 1 |✅ (Success) | if this passes against their impl, we change ours |
| Harvesting |✅ (Success) | checking for every order for |
| Harvesting1 |✅ (Success) | idk what i'm testing here, but this should pass, if not we have a problem |
| Tests how Bee happy incidents interact with Drought v2 |✅ (Success) | Tests how Bee happy incidents interact with Drought v2 |
| Huge simulation for huge guys |✅ (Success) | 4 tiles, 1 bee happy |
| Sowing Action With Cloud Raining System Test |✅ (Success) | tile with capacity 30 |
| MachineHarvesting Village |✅ (Success) | Tests if machine traverses through a village tile, and after harvesting is able to return to other shed |
| MachineHarvesting Village |✅ (Success) | Tests if machine traverses through a village tile, and after harvesting is able to return to other shed |
| MutantTestCloud |✅ (Success) |  |
| grape late harvest |✅ (Success) | harvesting the grape late |
| Empty Map |✅ (Success) | Map contains a tile linked to a farm that doesn't exist in the farms JSON. |
| Everything |✅ (Success) | testing every machine, every plant, every incident |
| EverythingRest |✅ (Success) | testing every machine, every plant, every incident, rest part incl statistics |
| My City V3 |✅ (Success) | validation test if we can have a city expansion on tile adjooining village |
| Sowing Plan25 |✅ (Success) | testing every machine, every plant, every incident, rest part incl statistics |
| Field Belongs to (Validation) |✅ (Success) | Should not validate, cause field belongs to a farm, but the farm does not have them |
| Brocken Machine test, harvesting |✅ (Success) | harvesting with delay because of the incident |
| Sowing Plan |✅ (Success) | testing every machine, every plant, every incident, rest part incl statistics |
| Apple test |✅ (Success) | Tests plant Apple |
| Jesus1 |✅ (Success) | sowing radius |

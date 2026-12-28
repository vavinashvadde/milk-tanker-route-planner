# Start here: Task 4, Milk Tanker Route Planner

This is all you need for your certificate. `README.md` describes the full project. It is optional, for those who want to do more.

## Steps

1. **Meet the map.** Look at starter/docs/network_map.svg. Milk tankers start at the plant, visit collection centres and come back. The files places.csv, roads.csv and tankers.csv are in starter/data.
2. **Load the files.** Write Java classes or records for places, roads and tankers, and load the three files.
3. **Find the shortest way.** Write Dijkstra's algorithm. Print the shortest distance in km from the plant to each of the 30 centres.
4. **Check by hand.** Choose two centres. Work out their distance with the map and roads.csv on paper, and compare.
5. **Load the milk.** Read starter/data/scenarios/A_normal/pickups.csv. It says how many litres wait at each centre.
6. **Plan the trips.** Use a simple rule: drive to the nearest centre that still fits into the tanker. When nothing fits, go back to the plant and start a new trip. Each centre is visited once.
7. **Work out the cost.** Cost = km x cost_per_km, plus day_cost for each tanker you used. Change one thing in your rule, and see if it gets cheaper.
8. **Test and explain.** Write three unit tests, for example "no tanker is too full". In the README, show the plan, both costs, and which rules of starter/docs/planning_rules.md you left out.

## What you submit

- One public GitHub link with the code, the plan, the three tests and a README

Write this title at the top of your work: **Task 4: Milk Tanker Route Planner**

Paste one link that opens without signing in into Task 4 on your Torodo dashboard. More links go into the note for your reviewer.

## What your reviewer looks for

- The shortest distances are right for the two centres that were checked by hand.
- No tanker carries more than its capacity, and each centre is visited once.
- The cost before and after the change is shown.
- Three tests pass.

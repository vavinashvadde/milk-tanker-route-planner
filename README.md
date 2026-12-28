# Task 4: Milk Tanker Route Planner

## Project goal

This Java 17 project reads the Dhenugiri plant, road, tanker and `A_normal` pickup CSV files. It uses Dijkstra's algorithm to find the fastest allowed route from each place to every other place. If two routes take the same time, it chooses the route with fewer kilometres. It then uses a simple nearest-fitting-centre greedy rule to group collection centres into tanker trips.

## How the planner works

1. Read `places.csv`, `roads.csv`, `tankers.csv` and `scenarios/A_normal/pickups.csv`.
2. Build a road graph. A road is available to a tanker only when its `max_tanker_litres` is at least that tanker's capacity.
3. Run Dijkstra from each place. The path priority is total driving minutes, then total kilometres.
4. Start each trip at the plant. Repeatedly choose the nearest centre that still has milk, is reachable by the tanker, and fits in the remaining capacity.
5. Return to the plant when no more centre fits. Continue with another trip until every centre with milk has been assigned.
6. Calculate travel cost from route kilometres and the tanker's cost per kilometre. Add the daily cost once for each tanker used.

## Generated A_normal plan

The generated plan is in [`plans/A_normal.plan`](plans/A_normal.plan). It visits all 30 centres with milk exactly once. It uses T1 and T3 over 19 trips.

## Shortest-distance hand checks

The shortest-route report for all 30 centres is in [`results/shortest-distances.csv`](results/shortest-distances.csv).

- **C06:** Road R01 connects PLANT directly to C06 and is 10.2 km. The report gives 10.2 km.
- **C13:** Road R02 connects PLANT directly to C13 and is 5.5 km. The report gives 5.5 km.

These two direct roads are the fastest allowed routes for their respective centres, so the hand calculations match the program.

## Cost comparison

The dispatcher baseline in `docs/dispatcher_brief.md` costs **₹27,447.40** for A_normal. The nearest-fitting-centre plan costs **₹24,310.20**.

**Saving: ₹3,137.20.**

The calculation is route kilometres multiplied by the tanker cost per kilometre, plus ₹900 daily cost for each tanker used. The generated total uses T1 and T3.

## Tests

Three checks are included in `src/test/java/coop/dhenugiri/routes/PlannerTest.java`:

1. Every positive-milk centre appears exactly once.
2. No trip load exceeds the assigned tanker's capacity.
3. The reported shortest distances for C06 and C13 match the hand calculations.

Run them after compiling the application:

```bash
javac -d out src/main/java/coop/dhenugiri/routes/PlannerApp.java
javac -cp out -d test-out src/test/java/coop/dhenugiri/routes/PlannerTest.java
java -cp "out;test-out" coop.dhenugiri.routes.PlannerTest
```

Expected test output: `3 tests passed.`

## Run the planner

From the project root:

```bash
javac -d out src/main/java/coop/dhenugiri/routes/PlannerApp.java
java -cp out coop.dhenugiri.routes.PlannerApp data A_normal plans/A_normal.plan
```

The program writes the plan to `plans/A_normal.plan` and the distance report to `results/shortest-distances.csv`.

## Scope and limitations

This is the certificate-level greedy planner requested in `START-HERE.md`, not a complete implementation of every hard rule in `docs/planning_rules.md`. It checks reachability and tanker capacity and visits every centre once. It does **not** schedule realistic trip departure/return times, enforce freshness deadlines, loading/unloading durations, shift end, road closures or scenario-specific travel-time percentages. The generated A_normal plan is therefore an educational greedy plan and is not claimed to pass the full official `PlanChecker`. The full rules are documented in `docs/planning_rules.md` for reference.

# Brief from the transport desk

**Dhenugiri Milk Producers' Co-operative (fictional)**
**To:** Software intern · **Date:** 4 December 2026

## Why we need a planner

Every evening our dispatcher plans the next morning's tanker runs by hand, on a wall map, in about two hours. The method is simple: send every tanker out at 05:00 to the most urgent centre, then add the nearest centres that still fit. It works on an ordinary day, but it is expensive, and when something changes (rain, a festival, a tanker in the workshop) the plan breaks.

Two examples are in `plans/`:

- `dispatcher_A_normal.plan` is last Tuesday's plan. The checker accepts it. It cost **₹27,447.40** and used all seven tankers.
- `dispatcher_B_monsoon.plan` is the same plan reused on a rainy day without changes. Run the checker on it to see what happens.

We want a Java program that reads the data files and writes a valid, cheaper plan in seconds, for any day.

## What the desk knows from experience

- **Can centres are the urgent ones.** Milk in cans is not chilled. It must be back at the plant within 3 hours of being ready. Chilled centres (bulk coolers) can wait up to 7 hours, but their milk is ready early.
- **The ghat villages** in the north-east hills can only be reached on ghat roads, which carry 3000-litre tankers at most. Only T1 and T2 can go there.
- **Five weak bridges** carry 5000-litre tankers at most. T6 and T7 (8000 L) must go around them.
- **Day cost matters.** Every tanker we take out costs ₹900 for the driver and helper, whether it makes one trip or three. Sometimes it is cheaper to run fewer tankers with more trips.
- Waiting at a centre costs nothing but time. Time is what runs out.

## The three days you must plan

| Scenario | What is different |
| --- | --- |
| `A_normal` | An ordinary weekday. |
| `B_monsoon` | Heavy rain: four roads closed (see the red crosses on the map), every road 20% slower. The plant keeps reception open until 14:00. |
| `C_festival` | Festival week: 12 centres send much more milk, one centre is closed for its village fair, and T7 is in the workshop. |

## What we expect

- A **valid** plan for each of the three days, built by your program (not edited by hand).
- The **total cost of the three plans at most ₹82,300.00**. For comparison, the dispatcher's method costs ₹27,447.40 on day A alone and cannot produce a valid plan for B or C.
- The planner must finish in under a minute per day and give the same plan every time for the same input.
- A short design note we can read in ten minutes, and tests we can trust.

We do not mind which algorithm you use, as long as you can explain it and it follows `planning_rules.md` exactly.

— Transport desk

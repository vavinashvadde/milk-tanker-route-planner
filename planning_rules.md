# Morning tanker planning rules

**Dhenugiri Milk Producers' Co-operative (fictional)** — transport desk, version 4

Every morning, tankers leave the chilling plant, collect milk from the village centres and bring it back. These are the exact rules the official checker (`checker/PlanChecker.java`) uses. Your planner must follow the same rules, or its plans will be rejected.

All times are whole minutes. All distances are in tenths of a kilometre. There are no fractions anywhere, so two correct programs always agree to the paisa.

---

## 1. The data

| File | Columns | Notes |
| --- | --- | --- |
| `data/places.csv` | `place_id,name,kind,x_km,y_km,chilled` | `PLANT` plus 30 centres `C01`–`C30`. `chilled` is `Y` for centres with a bulk milk cooler and `N` for centres that collect milk in cans. `x_km,y_km` are map positions for drawing only; **never** use them as distances. |
| `data/roads.csv` | `road_id,from,to,km,minutes,road_type,max_tanker_litres` | Two-way roads. `minutes` is the normal driving time. A tanker may use a road only if its capacity is **at most** `max_tanker_litres` (weak bridges carry 5000 L tankers at most; ghat roads 3000 L). |
| `data/tankers.csv` | `tanker_id,capacity_litres,cost_per_km,day_cost` | Seven tankers in three sizes. |
| `data/scenarios/<name>/scenario.properties` | Java `Properties` file | `travel_time_percent`, `closed_roads`, `unavailable_tankers`, `shift_start`, `shift_end`. Lists are comma-separated and may be empty. |
| `data/scenarios/<name>/pickups.csv` | `centre_id,litres,ready_at` | Litres to collect today and the time (`HH:mm`) the milk is ready. A centre with `0` litres has no milk today and **must not** be visited. |

`docs/network_map.svg` draws the network. It is a schematic: the CSV files are the truth.

## 2. Driving

- A tanker drives from one place to the next by the **fastest allowed path** (it may pass through other centres without stopping).
- Allowed: the road is not in `closed_roads`, and `max_tanker_litres` ≥ the tanker's capacity.
- Driving time on a road = `ceil(minutes × travel_time_percent ÷ 100)`, rounded up **per road**, in whole minutes.
- Fastest = fewest total minutes. If two paths take the same minutes, the one with fewer kilometres wins. The kilometres of that path are the kilometres you pay for.

## 3. A trip

A trip starts at `PLANT`, visits one or more centres in the order you choose, and ends at `PLANT`.

1. The tanker leaves the plant at its **departure** time.
2. At each centre: if it arrives before `ready_at`, it **waits** until `ready_at`. Loading then takes `8 + ceil(litres ÷ 400)` minutes. The tanker takes **all** of that centre's milk (no splitting a centre between tankers).
3. After the last centre it drives back to the plant. Unloading takes `15 + ceil(total load ÷ 500)` minutes. The plant has enough bays, so tankers never queue.

## 4. The hard rules (a plan breaking any of these is invalid)

1. Every centre with milk is visited **exactly once** in the whole plan. Centres with 0 litres are not visited.
2. Total litres on a trip ≤ the tanker's capacity.
3. Every leg of a trip has an allowed path for that tanker.
4. **Freshness:** the tanker's arrival back at the plant (before unloading) must be no later than `ready_at + 180 minutes` for every **can** centre (`chilled = N`) on the trip, and `ready_at + 420 minutes` for every **chilled** centre (`chilled = Y`).
5. No trip departs before `shift_start`. Every trip finishes unloading by `shift_end`.
6. A tanker can do several trips, one after the other: a trip may not depart before the same tanker's previous trip has finished unloading.
7. Unavailable tankers are not used.

## 5. Cost

```
cost = (day_cost of every tanker used at least once) + (sum over trips of km × cost_per_km)
```

Day cost covers the driver and helper for the day, so it is paid once per tanker however many trips it makes. Lower cost is better. Waiting time is free.

## 6. The plan file

Plain text. Lines starting with `#` and blank lines are ignored. One trip per line:

```
# tanker departure stops...
T1 05:00 C05 C03
T2 05:00 C20 C13
T2 09:12 C24
```

- `tanker`: a `tanker_id`. `departure`: `HH:mm` (24-hour, two digits each). Then the centres in visiting order, separated by spaces.
- Trips may be listed in any order. The checker sorts each tanker's trips by departure time.

## 7. The checker

From the project root, with Java 17 or newer:

```
java checker/PlanChecker.java data A_normal plans/A_normal.plan
```

It prints each trip's timeline, every problem it finds, and a last line such as:

```
RESULT scenario=A_normal valid=true cost=27447.40 tankers=7 trips=11 km=665.5 problems=0
```

Exit code: `0` valid, `1` invalid, `2` files could not be read. Your planner should never produce a plan that this checker rejects.

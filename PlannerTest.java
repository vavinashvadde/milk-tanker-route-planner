package coop.dhenugiri.routes;

import java.nio.file.*;
import java.util.*;

/** Three lightweight tests; run with: java -cp out PlannerTest */
public class PlannerTest {
    private static final Path ROOT = Path.of("").toAbsolutePath();

    public static void main(String[] args) throws Exception {
        testEveryMilkCentreVisitedOnce();
        testNoTripExceedsCapacity();
        testTwoHandCheckedShortestDistances();
        System.out.println("3 tests passed.");
    }

    static void testEveryMilkCentreVisitedOnce() throws Exception {
        Map<String,Integer> litres = new HashMap<>();
        for (String line : Files.readAllLines(ROOT.resolve("data/scenarios/A_normal/pickups.csv")).subList(1,31)) {
            String[] c=line.split(",");
            if (Integer.parseInt(c[1])>0) litres.put(c[0],Integer.parseInt(c[1]));
        }
        Map<String,Integer> visits=new HashMap<>();
        for (String line : Files.readAllLines(ROOT.resolve("plans/A_normal.plan"))) {
            if (line.isBlank() || line.startsWith("#")) continue;
            String[] c=line.trim().split("\\s+");
            for(int i=2;i<c.length;i++) visits.merge(c[i],1,Integer::sum);
        }
        if (!litres.keySet().equals(visits.keySet()) || visits.values().stream().anyMatch(n -> n!=1))
            throw new AssertionError("Every milk centre must be visited exactly once");
    }

    static void testNoTripExceedsCapacity() throws Exception {
        Map<String,Integer> capacity=new HashMap<>();
        for(String line:Files.readAllLines(ROOT.resolve("data/tankers.csv")).subList(1,8)) {
            String[] c=line.split(","); capacity.put(c[0],Integer.parseInt(c[1]));
        }
        Map<String,Integer> litres=new HashMap<>();
        for(String line:Files.readAllLines(ROOT.resolve("data/scenarios/A_normal/pickups.csv")).subList(1,31)) {
            String[] c=line.split(","); litres.put(c[0],Integer.parseInt(c[1]));
        }
        for(String line:Files.readAllLines(ROOT.resolve("plans/A_normal.plan"))) {
            if(line.isBlank()||line.startsWith("#")) continue;
            String[] c=line.trim().split("\\s+"); int load=0;
            for(int i=2;i<c.length;i++) load+=litres.get(c[i]);
            if(load>capacity.get(c[0])) throw new AssertionError("Trip exceeds capacity: "+line);
        }
    }

    static void testTwoHandCheckedShortestDistances() throws Exception {
        List<String> lines=Files.readAllLines(ROOT.resolve("results/shortest-distances.csv"));
        Map<String,String> km=new HashMap<>();
        for(int i=1;i<lines.size();i++) { String[] c=lines.get(i).split(","); km.put(c[0],c[1]); }
        if (!"10.2".equals(km.get("C06")) || !"5.5".equals(km.get("C13")))
            throw new AssertionError("Hand checked distances do not match");
    }
}

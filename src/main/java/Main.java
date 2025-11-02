import util.*;
import graph.scc.TarjanSCC;
import graph.topo.Condensation;
import graph.topo.KahnTopo;
import graph.dagsp.DAGShortestPaths;
import java.io.File;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        if (args.length == 0) {
            System.out.println("Usage: java Main <path_to_json>");
            System.out.println("Example: java Main data/small-1.json");
            return;
        }

        File f = new File(args[0]);
        Graph g = JsonLoader.loadGraph(f);
        SimpleMetrics metrics = new SimpleMetrics();

        metrics.startTimer();
        TarjanSCC tarjan = new TarjanSCC(g, metrics);
        var comps = tarjan.run();
        long sccTime = metrics.stopTimerNs();

        System.out.println("=== STRONGLY CONNECTED COMPONENTS ===");
        for (int i = 0; i < comps.size(); i++) {
            System.out.println("Component " + i + ": " + comps.get(i));
        }
        System.out.println("Total SCCs: " + comps.size());
        System.out.println("SCC Time (ns): " + sccTime);

        Condensation cond = new Condensation(comps, g);
        System.out.println("\n=== CONDENSATION GRAPH ===");
        for (var e : cond.compAdj.entrySet()) {
            System.out.println("Comp " + e.getKey() + " -> " + e.getValue());
        }

        System.out.println("\n=== TOPOLOGICAL ORDER (COMPONENTS) ===");
        var topo = KahnTopo.topoOrder(cond.compAdj);
        System.out.println("Order: " + topo);

        Map<Integer, Integer> compDur = new HashMap<>();
        for (int i = 0; i < comps.size(); i++) {
            int total = 0;
            for (String n : comps.get(i))
                total += g.duration.getOrDefault(n, 1);
            compDur.put(i, total);
        }

        DAGShortestPaths sp = new DAGShortestPaths(cond.compAdj, compDur);
        int source = topo.get(0); // начинаем с первой компоненты
        var shortest = sp.shortestFrom(source);
        var longest = sp.longestFrom(source);

        System.out.println("\n=== SHORTEST PATHS ===");
        System.out.println(shortest);
        System.out.println("\n=== LONGEST PATHS (CRITICAL) ===");
        System.out.println(longest);
    }
}

package graph.dagsp;
import java.util.*;
import util.Graph;

public class DAGShortestPaths {
    private final Map<Integer, List<Integer>> adjComp; // if using condensation with integer ids
    private final Map<Integer, Integer> compDuration; // total duration for component (sum of node durations)
    public DAGShortestPaths(Map<Integer,List<Integer>> adjComp, Map<Integer,Integer> compDur){
        this.adjComp = adjComp; this.compDuration = compDur;
    }

    // single-source shortest distances (node durations as weights)
    public Map<Integer, Long> shortestFrom(int source){
        // topo order
        List<Integer> topo = new ArrayList<>(adjComp.keySet());
        // compute topo using Kahn (reuse KahnTopo if you adapt)
        // For brevity: assume adjComp keys 0..k-1 and a valid topological order exists in topo
        // Real code: compute topo via KahnTopo.topoOrder
        topo = graph.topo.KahnTopo.topoOrder(adjComp);

        Map<Integer, Long> dist = new HashMap<>();
        for(int v : adjComp.keySet()) dist.put(v, Long.MAX_VALUE/4);
        dist.put(source, (long) compDuration.getOrDefault(source,0));

        for(int u : topo){
            if(dist.get(u) == Long.MAX_VALUE/4) continue;
            for(int v : adjComp.getOrDefault(u, List.of())){
                long nd = dist.get(u) + compDuration.getOrDefault(v,0);
                if(nd < dist.get(v)){
                    dist.put(v, nd);
                }
            }
        }
        return dist;
    }

    // longest path (critical path) - works for DAG
    public Map<Integer, Long> longestFrom(int source){
        List<Integer> topo = graph.topo.KahnTopo.topoOrder(adjComp);
        Map<Integer, Long> dp = new HashMap<>();
        for(int v : adjComp.keySet()) dp.put(v, Long.MIN_VALUE/4);
        dp.put(source, (long) compDuration.getOrDefault(source,0));
        for(int u : topo){
            if(dp.get(u) == Long.MIN_VALUE/4) continue;
            for(int v : adjComp.getOrDefault(u, List.of())){
                long cand = dp.get(u) + compDuration.getOrDefault(v,0);
                if(cand > dp.get(v)) dp.put(v, cand);
            }
        }
        return dp;
    }
}

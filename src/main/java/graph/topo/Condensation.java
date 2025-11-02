package graph.topo;
import util.Graph;
import java.util.*;

public class Condensation {
    public final Map<Integer, List<Integer>> compAdj = new HashMap<>();
    public final Map<String,Integer> nodeToComp = new HashMap<>();
    public final int compCount;

    public Condensation(List<List<String>> comps, Graph g){
        int k = comps.size();
        compCount = k;
        for(int i=0;i<k;i++){
            for(String node: comps.get(i)) nodeToComp.put(node, i);
            compAdj.put(i, new ArrayList<>());
        }
        // create edges between components
        for(String u : g.nodes()){
            int cu = nodeToComp.get(u);
            for(String v : g.adj.getOrDefault(u, List.of())){
                int cv = nodeToComp.get(v);
                if(cu != cv){
                    compAdj.get(cu).add(cv);
                }
            }
        }
        // optionally deduplicate adjacency lists
        for(int i=0;i<k;i++){
            compAdj.put(i, new ArrayList<>(new LinkedHashSet<>(compAdj.get(i))));
        }
    }
}

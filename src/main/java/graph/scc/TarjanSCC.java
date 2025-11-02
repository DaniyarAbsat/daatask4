package graph.scc;
import util.Graph;
import util.Metrics;
import java.util.*;

public class TarjanSCC {
    private Graph g;
    private Metrics metrics;
    public TarjanSCC(Graph g, Metrics m){ this.g = g; this.metrics = m; }

    public List<List<String>> run(){
        Map<String,Integer> index = new HashMap<>();
        Map<String,Integer> low = new HashMap<>();
        Deque<String> stack = new ArrayDeque<>();
        Set<String> onStack = new HashSet<>();
        List<List<String>> comps = new ArrayList<>();
        int[] idx = {0};

        for(String v : g.nodes()){
            if(!index.containsKey(v)) dfs(v, index, low, stack, onStack, idx, comps);
        }
        return comps;
    }

    private void dfs(String v, Map<String,Integer> index, Map<String,Integer> low, Deque<String> stack, Set<String> onStack, int[] idx, List<List<String>> comps){
        index.put(v, idx[0]);
        low.put(v, idx[0]);
        idx[0]++; stack.push(v); onStack.add(v);
        metrics.inc("scc_dfs_visits");
        for(String w : g.adj.getOrDefault(v, List.of())){
            metrics.inc("scc_edges_scanned");
            if(!index.containsKey(w)){
                dfs(w, index, low, stack, onStack, idx, comps);
                low.put(v, Math.min(low.get(v), low.get(w)));
            } else if(onStack.contains(w)){
                low.put(v, Math.min(low.get(v), index.get(w)));
            }
        }
        if(low.get(v).equals(index.get(v))){
            List<String> comp = new ArrayList<>();
            String w;
            do {
                w = stack.pop();
                onStack.remove(w);
                comp.add(w);
            } while(!w.equals(v));
            comps.add(comp);
        }
    }
}

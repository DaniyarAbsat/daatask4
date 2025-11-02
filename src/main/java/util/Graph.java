package util;
import java.util.*;

public class Graph {
    public final Map<String, List<String>> adj = new HashMap<>();
    public final Map<String, Integer> duration = new HashMap<>(); // node durations
    public void addNode(String id, int dur){ duration.putIfAbsent(id, dur); adj.putIfAbsent(id, new ArrayList<>()); }
    public void addEdge(String from, String to){ adj.computeIfAbsent(from, k->new ArrayList<>()).add(to); adj.putIfAbsent(to, new ArrayList<>()); }
    public Set<String> nodes(){ return adj.keySet(); }
}

package util;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.*;
import java.io.File;
import java.util.*;

public class GraphGenerator {
    public static void generate(String path, int n, double density, boolean forceDAG) throws Exception {
        ObjectMapper M = new ObjectMapper();
        ObjectNode root = M.createObjectNode();
        ArrayNode nodes = M.createArrayNode();
        for(int i=0;i<n;i++){
            ObjectNode nd = M.createObjectNode();
            nd.put("id", "v"+i);
            nd.put("duration", 1 + (int)(Math.random()*10));
            nodes.add(nd);
        }
        ArrayNode edges = M.createArrayNode();
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(i==j) continue;
                if(Math.random() < density){
                    // if forceDAG ensure i < j (no back edges)
                    if(forceDAG && i > j) continue;
                    ObjectNode e = M.createObjectNode();
                    e.put("from","v"+i);
                    e.put("to","v"+j);
                    edges.add(e);
                }
            }
        }
        root.set("nodes", nodes);
        root.set("edges", edges);
        M.writerWithDefaultPrettyPrinter().writeValue(new File(path), root);
    }
}

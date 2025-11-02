package util;
import com.fasterxml.jackson.databind.*;
import java.io.File;
import java.util.*;

public class JsonLoader {
  public static Graph loadGraph(File f) throws Exception {
    ObjectMapper M = new ObjectMapper();
    JsonNode root = M.readTree(f);
    Graph g = new Graph();
    for(JsonNode n : root.get("nodes")){
      String id = n.get("id").asText();
      int dur = n.has("duration") ? n.get("duration").asInt() : 1;
      g.addNode(id, dur);
    }
    for(JsonNode e : root.get("edges")){
      g.addEdge(e.get("from").asText(), e.get("to").asText());
    }
    return g;
  }
}

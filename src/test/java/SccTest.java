import org.junit.jupiter.api.Test;
import util.Graph;
import util.SimpleMetrics;
import static org.junit.jupiter.api.Assertions.*;

public class SccTest {
    @Test
    public void testSimpleCycle(){
        Graph g = new Graph();
        g.addNode("A",1); g.addNode("B",1); g.addNode("C",1);
        g.addEdge("A","B"); g.addEdge("B","C"); g.addEdge("C","A");
        var metrics = new SimpleMetrics();
        var tarjan = new graph.scc.TarjanSCC(g, metrics);
        var comps = tarjan.run();
        assertEquals(1, comps.size());
        assertTrue(comps.get(0).size()==3);
    }
}

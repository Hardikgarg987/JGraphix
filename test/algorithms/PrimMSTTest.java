package algorithms;

import core.Graph;
import core.SimpleGraph;
import core.Edge;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PrimMSTTest {

    @Test
    void testFindMST() {
        Graph graph = new SimpleGraph(false);
        graph.addEdge("A", "B", 4);
        graph.addEdge("A", "C", 3);
        graph.addEdge("B", "C", 1);
        graph.addEdge("B", "D", 2);
        graph.addEdge("C", "D", 4);
        graph.addEdge("D", "E", 2);
        graph.addEdge("E", "F", 6);

        List<Edge> mst = PrimMST.findMST(graph);

        int totalWeight = mst.stream().mapToInt(e -> e.weight).sum();

        assertEquals(14, totalWeight, "MST total weight should be 14");
        assertEquals(graph.getAllNodes().size() - 1, mst.size(), "MST edge count should be nodes - 1");
    }

    @Test
    void emptyAndSingletonHaveNoEdges() {
        Graph g = new SimpleGraph();
        assertTrue(PrimMST.findMST(g).isEmpty());
        g.addNode("only");
        assertTrue(PrimMST.findMST(g).isEmpty());
    }

    @Test
    void rejectDisconnectedInputInsteadOfReturningPartialTree() {
        Graph g = new SimpleGraph();
        g.addEdge("A", "B");
        g.addNode("isolated");
        assertThrows(IllegalArgumentException.class, () -> PrimMST.findMST(g));
    }

    @Test
    void rejectDirectedInput() {
        Graph g = new SimpleGraph(true);
        g.addEdge("A", "B");
        assertThrows(IllegalArgumentException.class, () -> PrimMST.findMST(g));
    }
}

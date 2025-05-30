package algorithms;

import core.Graph;
import core.SimpleGraph;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CycleDetectionDirectedTest {

    @Test
    public void testCycleExists() {
        Graph graph = new SimpleGraph(true);  // directed graph

        // A -> B -> C -> A creates a cycle
        graph.addEdge("A", "B", 1);
        graph.addEdge("B", "C", 1);
        graph.addEdge("C", "A", 1);

        assertTrue(CycleDetectionDirected.hasCycle(graph));
    }

    @Test
    public void testNoCycle() {
        Graph graph = new SimpleGraph(true);

        // A -> B -> C has no cycle
        graph.addEdge("A", "B", 1);
        graph.addEdge("B", "C", 1);

        assertFalse(CycleDetectionDirected.hasCycle(graph));
    }
}

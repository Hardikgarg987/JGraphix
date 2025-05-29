package algorithms;

import core.Graph;
import core.SimpleGraph;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CycleDetectionUndirectedTest {

    @Test
    public void testCycleExists() {
        Graph graph = new SimpleGraph(false);  // undirected graph

        // Create a cycle: A-B-C-A
        graph.addEdge("A", "B", 1);
        graph.addEdge("B", "C", 1);
        graph.addEdge("C", "A", 1);

        assertTrue(CycleDetectionUndirected.hasCycle(graph));
    }

    @Test
    public void testNoCycle() {
        Graph graph = new SimpleGraph(false);

        // No cycle here: A-B, B-C
        graph.addEdge("A", "B", 1);
        graph.addEdge("B", "C", 1);

        assertFalse(CycleDetectionUndirected.hasCycle(graph));
    }
}

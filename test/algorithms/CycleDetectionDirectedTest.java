package algorithms;

import core.Graph;
import core.SimpleGraph;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for detecting cycles in directed graphs using the CycleDetectionDirected class.
 */
public class CycleDetectionDirectedTest {

    /**
     * Tests that a cycle is correctly detected in a directed graph.
     *
     * Graph structure:
     * A → B → C → A
     * This forms a cycle.
     */
    @Test
    public void testCycleExists() {
        Graph graph = new SimpleGraph(true);  // directed graph

        // A -> B -> C -> A creates a cycle
        graph.addEdge("A", "B", 1);
        graph.addEdge("B", "C", 1);
        graph.addEdge("C", "A", 1);

        assertTrue(CycleDetectionDirected.hasCycle(graph));
    }

    /**
     * Tests that no cycle is detected in an acyclic directed graph.
     *
     * Graph structure:
     * A → B → C
     * No cycle present.
     */
    @Test
    public void testNoCycle() {
        Graph graph = new SimpleGraph(true);

        // A -> B -> C has no cycle
        graph.addEdge("A", "B", 1);
        graph.addEdge("B", "C", 1);

        assertFalse(CycleDetectionDirected.hasCycle(graph));
    }
}

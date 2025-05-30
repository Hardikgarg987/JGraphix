package algorithms;

import core.Graph;
import core.SimpleGraph;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for detecting cycles in undirected graphs using the CycleDetectionUndirected class.
 */
public class CycleDetectionUndirectedTest {

    /**
     * Tests that a cycle is correctly detected in an undirected graph.
     *
     * Graph structure:
     * A — B — C
     *  \_______/
     * This forms a cycle: A–B–C–A
     */
    @Test
    public void testCycleExists() {
        Graph graph = new SimpleGraph(false);  // undirected graph

        // Create a cycle: A-B-C-A
        graph.addEdge("A", "B", 1);
        graph.addEdge("B", "C", 1);
        graph.addEdge("C", "A", 1);

        assertTrue(CycleDetectionUndirected.hasCycle(graph));
    }

    /**
     * Tests that no cycle is detected in an acyclic undirected graph.
     *
     * Graph structure:
     * A — B — C
     * No cycle present.
     */
    @Test
    public void testNoCycle() {
        Graph graph = new SimpleGraph(false);

        // No cycle here: A-B, B-C
        graph.addEdge("A", "B", 1);
        graph.addEdge("B", "C", 1);

        assertFalse(CycleDetectionUndirected.hasCycle(graph));
    }
}

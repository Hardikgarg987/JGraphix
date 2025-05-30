package algorithms;

import core.Graph;
import core.SimpleGraph;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the Dijkstra algorithm implementation.
 * Verifies shortest path calculations from a given source node in a directed graph.
 */
public class DijkstraTest {

    /**
     * Tests shortest path distances from source node "A" in a connected directed graph.
     *
     * Graph structure:
     * A → B (1), A → C (4), B → C (2), B → D (5), C → D (1)
     *
     * Expected shortest distances from A:
     * A = 0, B = 1, C = 3 (via B), D = 4 (via C)
     */
    @Test
    public void testShortestPaths() {
        Graph graph = new SimpleGraph(true);  // directed graph

        graph.addEdge("A", "B", 1);
        graph.addEdge("A", "C", 4);
        graph.addEdge("B", "C", 2);
        graph.addEdge("B", "D", 5);
        graph.addEdge("C", "D", 1);

        Map<String, Integer> distances = Dijkstra.shortestPaths(graph, "A");

        assertEquals(0, distances.get("A"));
        assertEquals(1, distances.get("B"));
        assertEquals(3, distances.get("C"));
        assertEquals(4, distances.get("D"));
    }

    /**
     * Tests that Dijkstra handles disconnected nodes correctly.
     * Node "D" is added but not connected to the graph, so its distance should remain Integer.MAX_VALUE.
     */
    @Test
    public void testDisconnectedGraph() {
        Graph graph = new SimpleGraph(true);
        graph.addEdge("A", "B", 1);
        graph.addEdge("B", "C", 2);
        graph.addNode("D");  // D is disconnected

        Map<String, Integer> distances = Dijkstra.shortestPaths(graph, "A");

        assertEquals(0, distances.get("A"));
        assertEquals(1, distances.get("B"));
        assertEquals(3, distances.get("C"));
        assertEquals(Integer.MAX_VALUE, distances.get("D"));  // unreachable node
    }
}

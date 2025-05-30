package algorithms;

import core.Graph;
import core.SimpleGraph;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the {@link TopologicalSort} class which performs
 * topological sorting on directed graphs.
 */
public class TopologicalSortTest {

    /**
     * Tests whether a valid topological order is produced for a directed acyclic graph (DAG).
     *
     * Graph structure:
     * A → C
     * B → C
     * C → D
     *
     * Expected constraints:
     * - A appears before C
     * - B appears before C
     * - C appears before D
     */
    @Test
    public void testValidTopologicalOrder() {
        Graph graph = new SimpleGraph(true); // Directed

        graph.addEdge("A", "C", 1);
        graph.addEdge("B", "C", 1);
        graph.addEdge("C", "D", 1);

        List<String> order = TopologicalSort.sort(graph);
        System.out.println(order);

        // Validate topological constraints
        assertTrue(order.indexOf("A") < order.indexOf("C"));
        assertTrue(order.indexOf("B") < order.indexOf("C"));
        assertTrue(order.indexOf("C") < order.indexOf("D"));
    }

    /**
     * Tests whether an exception is thrown when attempting to perform topological sort
     * on a graph containing a cycle.
     *
     * Graph structure:
     * A → B → C → A (Cycle)
     *
     * Expected result: IllegalArgumentException
     */
    @Test
    public void testCycleDetection() {
        Graph graph = new SimpleGraph(true); // Directed

        graph.addEdge("A", "B", 1);
        graph.addEdge("B", "C", 1);
        graph.addEdge("C", "A", 1); // Cycle

        assertThrows(IllegalArgumentException.class, () -> {
            TopologicalSort.sort(graph);
        });
    }
}

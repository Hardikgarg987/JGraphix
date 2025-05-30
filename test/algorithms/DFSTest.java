package algorithms;

import core.Graph;
import core.SimpleGraph;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit test for the DFS (Depth-First Search) traversal strategy.
 * Verifies that DFS returns a valid traversal order on a sample undirected graph.
 */
public class DFSTest {

    /**
     * Tests the DFS traversal starting from node "A" in a predefined undirected graph.
     *
     * Graph structure:
     *     A
     *    / \
     *   B   C
     *  /     \
     * D       E
     *
     * Expected DFS order (one valid path): A → B → D → C → E
     * Note: DFS order may vary depending on neighbor ordering in the graph implementation.
     */
    @Test
    public void testDFS() {
        // Create a sample undirected graph
        Graph graph = new SimpleGraph(false);
        graph.addEdge("A", "B", 1);
        graph.addEdge("A", "C", 1);
        graph.addEdge("B", "D", 1);
        graph.addEdge("C", "E", 1);

        DFS dfs = new DFS();

        List<String> result = dfs.traverse(graph, "A");

        // Check the result is not null and contains expected nodes
        assertNotNull(result);
        assertEquals(5, result.size());
        assertTrue(result.contains("A"));
        assertTrue(result.contains("B"));
        assertTrue(result.contains("C"));
        assertTrue(result.contains("D"));
        assertTrue(result.contains("E"));

        // You can also check order if your Graph neighbors order is consistent:
        assertEquals("A", result.get(0));
        assertEquals("B", result.get(1));
        assertEquals("D", result.get(2));
        assertEquals("C", result.get(3));
        assertEquals("E", result.get(4));
    }
}

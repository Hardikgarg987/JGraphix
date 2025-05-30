package core;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the {@link SimpleGraph} class.
 * This test validates basic graph operations such as adding nodes.
 */
public class SimpleGraphTest {

    /**
     * Tests whether a node can be successfully added to the graph.
     * Verifies that the node appears in the graph's node set after insertion.
     */
    @Test
    public void testAddNode() {
        SimpleGraph graph = new SimpleGraph(false); // Undirected graph
        graph.addNode("X");
        assertTrue(graph.getAllNodes().contains("X"));
    }
}

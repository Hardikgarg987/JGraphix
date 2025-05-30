package algorithms;

import core.Graph;
import core.SimpleGraph;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class TopologicalSortTest {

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

package algorithms;

import core.Graph;
import core.SimpleGraph;
import algorithms.BFS;
import algorithms.TraversalStrategy;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class BFSTest {

    @Test
    public void testBFSTraversal() {
        // Create an undirected graph
        Graph graph = new SimpleGraph(false);
        graph.addEdge("A", "B");
        graph.addEdge("A", "C");
        graph.addEdge("B", "D");
        graph.addEdge("C", "E");

        TraversalStrategy bfs = new BFS();
        List<String> traversalOrder = bfs.traverse(graph, "A");

        // Expected BFS order starting at A:
        List<String> expectedOrder = Arrays.asList("A", "B", "C", "D", "E");

        assertEquals(expectedOrder, traversalOrder, "BFS traversal order is incorrect");
    }
}

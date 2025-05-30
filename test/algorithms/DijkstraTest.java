package algorithms;

import core.Graph;
import core.SimpleGraph;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class DijkstraTest {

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

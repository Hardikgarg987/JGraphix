import core.*;
import algorithms.*;

import java.util.Map;

public class Main {
    public static void main(String[] args) {
        Graph graph = new SimpleGraph(true); // Directed graph

        graph.addEdge("A", "B", 1);
        graph.addEdge("A", "C", 4);
        graph.addEdge("B", "C", 2);
        graph.addEdge("B", "D", 5);
        graph.addEdge("C", "D", 1);

        graph.display();

        TraversalContext context = new TraversalContext();
        context.setStrategy(new BFS());
        context.execute(graph, "A");

        context.setStrategy(new DFS());
        context.execute(graph, "A");

        Map<String, Integer> distances = Dijkstra.shortestPaths(graph, "A");
        System.out.println("\nDijkstra Shortest Paths from A:");
        for (String node : distances.keySet()) {
            System.out.println("Distance to " + node + " = " + distances.get(node));
        }
    }
}

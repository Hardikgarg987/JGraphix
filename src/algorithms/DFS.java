package algorithms;

import core.Graph;
import java.util.*;

public class DFS implements TraversalStrategy {
    @Override
    public void traverse(Graph graph, String startNodeId) {
        Set<String> visited = new HashSet<>();
        System.out.print("DFS Traversal: ");
        dfsUtil(graph, startNodeId, visited);
        System.out.println();
    }

    private void dfsUtil(Graph graph, String current, Set<String> visited) {
        visited.add(current);
        System.out.print(current + " ");

        for (String neighbor : graph.getNeighbors(current)) {
            if (!visited.contains(neighbor)) {
                dfsUtil(graph, neighbor, visited);
            }
        }
    }
}

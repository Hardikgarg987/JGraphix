package algorithms;

import core.Graph;

import java.util.*;

/**
 * Implements Depth-First Search (DFS) traversal strategy for graphs.
 */
public class DFS implements TraversalStrategy {

    /**
     * Traverses the given graph using DFS starting from the specified node.
     *
     * @param graph       The graph to traverse.
     * @param startNodeId The starting node ID for the traversal.
     * @return List of nodes in the order they were visited.
     */
    @Override
    public List<String> traverse(Graph graph, String startNodeId) {
        Set<String> visited = new HashSet<>();
        List<String> order = new ArrayList<>();
        dfsUtil(graph, startNodeId, visited, order);
        return order;
    }

    private void dfsUtil(Graph graph, String current, Set<String> visited, List<String> order) {
        visited.add(current);
        order.add(current);

        for (String neighbor : graph.getNeighbors(current)) {
            if (!visited.contains(neighbor)) {
                dfsUtil(graph, neighbor, visited, order);
            }
        }
    }
}

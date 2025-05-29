package algorithms;

import core.Graph;

import java.util.*;

/**
 * Implements Breadth-First Search (BFS) traversal strategy for graphs.
 */
public class BFS implements TraversalStrategy {

    /**
     * Traverses the given graph using BFS starting from the specified node.
     *
     * @param graph        The graph to traverse.
     * @param startNodeId  The starting node ID for the traversal.
     */
    @Override
    public List<String> traverse(Graph graph, String startNodeId) {
        Set<String> visited = new HashSet<>();
        Queue<String> queue = new LinkedList<>();
        List<String> order = new ArrayList<>();

        visited.add(startNodeId);
        queue.add(startNodeId);

        while (!queue.isEmpty()) {
            String current = queue.poll();
            order.add(current);

            for (String neighbor : graph.getNeighbors(current)) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }
        return order;
    }
}

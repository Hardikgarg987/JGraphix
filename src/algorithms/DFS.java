package algorithms;

import core.Graph;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import java.util.List;
/**
 * Depth-First Search (DFS) traversal strategy implementation.
 */
public class DFS implements TraversalStrategy {

    /**
     * Performs a DFS traversal starting from the given node.
     *
     * @param graph        The graph to traverse.
     * @param startNodeId  The node ID to start the traversal from.
     */
    @Override
    public List<String> traverse(Graph graph, String startNodeId) {
        Set<String> visited = new HashSet<>();
        List<String> order = new ArrayList<>();
        System.out.print("DFS Traversal: ");
        dfsUtil(graph, startNodeId, visited);
        System.out.println();
        return order;
    }

    /**
     * Recursive helper method for DFS traversal.
     *
     * @param graph   The graph to traverse.
     * @param current The current node being visited.
     * @param visited Set of nodes already visited.
     */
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

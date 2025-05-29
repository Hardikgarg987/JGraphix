package algorithms;

import core.Graph;

import java.util.HashSet;
import java.util.Set;

/**
 * Detects cycles in an undirected graph using depth-first search (DFS).
 */
public class CycleDetectionUndirected {

    /**
     * Checks if the given undirected graph contains any cycle.
     *
     * @param graph The graph to check.
     * @return {@code true} if a cycle exists, {@code false} otherwise.
     */
    public static boolean hasCycle(Graph graph) {
        Set<String> visited = new HashSet<>();

        for (String node : graph.getAllNodes()) {
            if (!visited.contains(node)) {
                if (dfs(node, null, graph, visited)) {
                    return true;
                }
            }
        }

        return false;
    }

    /**
     * Helper DFS method to detect cycles by avoiding revisiting the parent node.
     *
     * @param current The current node being visited.
     * @param parent  The parent of the current node.
     * @param graph   The graph to traverse.
     * @param visited Set of already visited nodes.
     * @return {@code true} if a cycle is detected, {@code false} otherwise.
     */
    private static boolean dfs(String current, String parent, Graph graph, Set<String> visited) {
        visited.add(current);

        for (String neighbor : graph.getNeighbors(current)) {
            if (!visited.contains(neighbor)) {
                if (dfs(neighbor, current, graph, visited)) {
                    return true;
                }
            } else if (!neighbor.equals(parent)) {
                return true; // Found a back edge to a visited node that's not the parent
            }
        }

        return false;
    }
}

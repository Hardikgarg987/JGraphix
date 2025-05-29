package algorithms;

import core.Graph;

import java.util.HashSet;
import java.util.Set;

/**
 * Detects cycles in a directed graph using depth-first search (DFS).
 */
public class CycleDetectionDirected {

    /**
     * Checks if the given directed graph contains a cycle.
     *
     * @param graph The directed graph to check.
     * @return {@code true} if a cycle exists, {@code false} otherwise.
     */
    public static boolean hasCycle(Graph graph) {
        Set<String> visited = new HashSet<>();
        Set<String> recursionStack = new HashSet<>();

        for (String node : graph.getAllNodes()) {
            if (!visited.contains(node)) {
                if (dfs(node, graph, visited, recursionStack)) {
                    return true;
                }
            }
        }

        return false;
    }

    /**
     * Helper DFS function to detect back edges in the graph.
     *
     * @param node            The current node.
     * @param graph           The graph being explored.
     * @param visited         Set of visited nodes.
     * @param recursionStack  Set representing the recursion stack for cycle detection.
     * @return {@code true} if a cycle is detected, {@code false} otherwise.
     */
    private static boolean dfs(String node, Graph graph, Set<String> visited, Set<String> recursionStack) {
        visited.add(node);
        recursionStack.add(node);

        for (String neighbor : graph.getNeighbors(node)) {
            if (!visited.contains(neighbor)) {
                if (dfs(neighbor, graph, visited, recursionStack)) return true;
            } else if (recursionStack.contains(neighbor)) {
                return true; // Cycle found via back edge
            }
        }

        recursionStack.remove(node);
        return false;
    }
}

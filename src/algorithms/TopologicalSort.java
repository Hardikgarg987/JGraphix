package algorithms;

import core.Graph;

import java.util.*;

/**
 * Performs topological sorting on a directed acyclic graph (DAG).
 * If the graph contains a cycle, an exception is thrown.
 */
public class TopologicalSort {

    /**
     * Returns a topological order of nodes in the given directed acyclic graph (DAG).
     *
     * @param graph The directed graph to be sorted.
     * @return A list of node IDs in topological order.
     * @throws IllegalArgumentException if the graph contains a cycle.
     */
    public static List<String> sort(Graph graph) {
        Set<String> visited = new HashSet<>();
        Set<String> onPath = new HashSet<>();
        Deque<String> stack = new ArrayDeque<>();
        boolean[] hasCycle = new boolean[1]; // mutable boolean to capture cycle detection

        for (String node : graph.getAllNodes()) {
            if (!visited.contains(node)) {
                dfs(node, graph, visited, onPath, stack, hasCycle);
                if (hasCycle[0]) {
                    throw new IllegalArgumentException("Graph has a cycle, topological sort not possible.");
                }
            }
        }

        // Reverse the stack to get the correct topological order
        List<String> result = new ArrayList<>(stack);
        Collections.reverse(result);
        return result;
    }

    /**
     * Depth-First Search with cycle detection and topological stack buildup.
     */
    private static void dfs(
            String node,
            Graph graph,
            Set<String> visited,
            Set<String> onPath,
            Deque<String> stack,
            boolean[] hasCycle
    ) {
        visited.add(node);
        onPath.add(node);

        for (String neighbor : graph.getNeighbors(node)) {
            if (onPath.contains(neighbor)) {
                hasCycle[0] = true;
                return;
            }
            if (!visited.contains(neighbor)) {
                dfs(neighbor, graph, visited, onPath, stack, hasCycle);
                if (hasCycle[0]) return;
            }
        }

        onPath.remove(node);
        stack.push(node); // Post-order addition
    }
}

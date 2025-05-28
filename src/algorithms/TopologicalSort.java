package algorithms;

import core.Graph;

import java.util.*;

public class TopologicalSort {

    public static List<String> sort(Graph graph) {
        Set<String> visited = new HashSet<>();
        Set<String> onPath = new HashSet<>();
        Deque<String> stack = new ArrayDeque<>();
        boolean[] hasCycle = new boolean[1];  // use array to mutate inside lambda

        for (String node : graph.getAllNodes()) {
            if (!visited.contains(node)) {
                dfs(node, graph, visited, onPath, stack, hasCycle);
            }
        }

        if (hasCycle[0]) {
            throw new IllegalArgumentException("Graph has a cycle, topological sort not possible.");
        }

        List<String> result = new ArrayList<>(stack);
        Collections.reverse(result);
        return result;
    }

    private static void dfs(String node, Graph graph, Set<String> visited, Set<String> onPath,
                            Deque<String> stack, boolean[] hasCycle) {
        visited.add(node);
        onPath.add(node);

        for (String neighbor : graph.getNeighbors(node)) {
            if (onPath.contains(neighbor)) {
                hasCycle[0] = true;
                return;
            }
            if (!visited.contains(neighbor)) {
                dfs(neighbor, graph, visited, onPath, stack, hasCycle);
            }
        }

        onPath.remove(node);
        stack.push(node);
    }
}

package algorithms;

import core.Graph;

import java.util.HashSet;
import java.util.Set;

public class CycleDetectionDirected {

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

    private static boolean dfs(String node, Graph graph, Set<String> visited, Set<String> recursionStack) {
        visited.add(node);
        recursionStack.add(node);

        for (String neighbor : graph.getNeighbors(node)) {
            if (!visited.contains(neighbor)) {
                if (dfs(neighbor, graph, visited, recursionStack)) return true;
            } else if (recursionStack.contains(neighbor)) {
                return true; // back edge found
            }
        }

        recursionStack.remove(node);
        return false;
    }
}

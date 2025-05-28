package algorithms;

import core.Graph;

import java.util.*;

public class CycleDetectionUndirected {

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

    private static boolean dfs(String current, String parent, Graph graph, Set<String> visited) {
        visited.add(current);

        for (String neighbor : graph.getNeighbors(current)) {
            if (!visited.contains(neighbor)) {
                if (dfs(neighbor, current, graph, visited)) return true;
            } else if (!neighbor.equals(parent)) {
                return true;
            }
        }

        return false;
    }
}

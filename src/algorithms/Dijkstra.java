package algorithms;

import core.Graph;

import java.util.*;

public class Dijkstra {
    public static Map<String, Integer> shortestPaths(Graph graph, String startNode) {
        Map<String, Integer> distances = new HashMap<>();
        PriorityQueue<Node> pq = new PriorityQueue<>(Comparator.comparingInt(n -> n.distance));
        Set<String> visited = new HashSet<>();

        for (String node : graph.getNeighbors(startNode)) {
            distances.put(node, Integer.MAX_VALUE);
        }
        distances.put(startNode, 0);
        pq.add(new Node(startNode, 0));

        while (!pq.isEmpty()) {
            Node current = pq.poll();
            if (visited.contains(current.id)) continue;
            visited.add(current.id);

            for (String neighbor : graph.getNeighbors(current.id)) {
                int weight = graph.getEdgeWeight(current.id, neighbor);
                int newDist = distances.get(current.id) + weight;
                if (newDist < distances.getOrDefault(neighbor, Integer.MAX_VALUE)) {
                    distances.put(neighbor, newDist);
                    pq.add(new Node(neighbor, newDist));
                }
            }
        }

        return distances;
    }

    private static class Node {
        String id;
        int distance;

        Node(String id, int distance) {
            this.id = id;
            this.distance = distance;
        }
    }
}

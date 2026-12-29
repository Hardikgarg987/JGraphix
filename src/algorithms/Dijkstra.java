package algorithms;

import core.Graph;

import java.util.*;

/**
 * Implements Dijkstra's algorithm to compute the shortest paths
 * from a starting node to all other reachable nodes in a weighted graph.
 */
public class Dijkstra {

    /**
     * Computes the shortest path distances from a starting node to all other nodes using Dijkstra's algorithm.
     *
     * @param graph     The graph to traverse.
     * @param startNode The ID of the starting node.
     * @return A map containing the shortest distances from the start node to each reachable node.
     */
    public static Map<String, Integer> shortestPaths(Graph graph, String startNode) {
        Map<String, Integer> distances = new HashMap<>();
        PriorityQueue<Node> pq = new PriorityQueue<>(Comparator.comparingInt(n -> n.distance));
        Set<String> visited = new HashSet<>();

        // Initialize distances to infinity for all nodes
        for (String node : graph.getAllNodes()) {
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
                int distance = distances.get(current.id);
                if (weight < 0) throw new IllegalArgumentException("Negative edge weight");
                if (distance > Integer.MAX_VALUE - weight) continue;
                int newDist = distance + weight;

                if (newDist < distances.get(neighbor)) {
                    distances.put(neighbor, newDist);
                    pq.add(new Node(neighbor, newDist));
                }
            }
        }

        return distances;
    }

    /**
     * Helper class representing a node and its current distance from the source.
     */
    private static class Node {
        String id;
        int distance;

        Node(String id, int distance) {
            this.id = id;
            this.distance = distance;
        }
    }
}

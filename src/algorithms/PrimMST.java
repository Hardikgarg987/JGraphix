package algorithms;

import core.Edge;
import core.Graph;

import java.util.*;

/**
 * Implements Prim's algorithm to compute the Minimum Spanning Tree (MST)
 * of a connected, undirected weighted graph.
 */
public class PrimMST {

    /**
     * Finds the Minimum Spanning Tree (MST) of the given graph using Prim's algorithm.
     *
     * @param graph The graph (assumed undirected) for which MST is to be computed.
     * @return Edges in the MST, or an empty list for an empty or singleton graph.
     * @throws IllegalArgumentException for directed or disconnected input
     */
    public static List<Edge> findMST(Graph graph) {
        Set<String> visited = new HashSet<>();
        PriorityQueue<Edge> minHeap = new PriorityQueue<>();
        List<Edge> mst = new ArrayList<>();

        if (graph.isDirected()) {
            throw new IllegalArgumentException("Prim requires an undirected graph");
        }
        if (graph.getAllNodes().isEmpty()) return mst;

        // Start with an arbitrary node
        String start = graph.getAllNodes().iterator().next();
        visited.add(start);

        // Add all edges from the starting node
        for (String neighbor : graph.getNeighbors(start)) {
            int weight = graph.getWeight(start, neighbor);
            minHeap.add(new Edge(start, neighbor, weight));
        }

        while (!minHeap.isEmpty()) {
            Edge edge = minHeap.poll();

            // Skip if the destination node is already included in MST
            if (visited.contains(edge.to)) continue;

            // Add this edge to MST and mark the node as visited
            mst.add(edge);
            visited.add(edge.to);

            // Add all edges from the newly added node
            for (String neighbor : graph.getNeighbors(edge.to)) {
                if (!visited.contains(neighbor)) {
                    int weight = graph.getWeight(edge.to, neighbor);
                    minHeap.add(new Edge(edge.to, neighbor, weight));
                }
            }
        }

        if (visited.size() != graph.getAllNodes().size()) {
            throw new IllegalArgumentException("A disconnected graph has no spanning tree");
        }
        return mst;
    }
}

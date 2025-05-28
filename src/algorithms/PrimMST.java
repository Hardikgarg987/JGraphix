package algorithms;

import core.Edge;
import core.Graph;

import java.util.*;

public class PrimMST {

    public static List<Edge> findMST(Graph graph) {
        Set<String> visited = new HashSet<>();
        PriorityQueue<Edge> minHeap = new PriorityQueue<>();
        List<Edge> mst = new ArrayList<>();

        // Pick any node as the starting point
        String start = graph.getAllNodes().iterator().next();
        visited.add(start);

        for (String neighbor : graph.getNeighbors(start)) {
            int weight = graph.getWeight(start, neighbor);
            minHeap.add(new Edge(start, neighbor, weight));
        }

        while (!minHeap.isEmpty()) {
            Edge edge = minHeap.poll();

            if (visited.contains(edge.to)) continue;

            mst.add(edge);
            visited.add(edge.to);

            for (String neighbor : graph.getNeighbors(edge.to)) {
                if (!visited.contains(neighbor)) {
                    int weight = graph.getWeight(edge.to, neighbor);
                    minHeap.add(new Edge(edge.to, neighbor, weight));
                }
            }
        }

        return mst;
    }
}

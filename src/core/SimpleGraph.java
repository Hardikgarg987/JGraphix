package core;

import java.util.*;

/**
 * A simple implementation of the Graph interface using adjacency lists.
 * Supports directed and undirected graphs with weighted edges.
 */
public class SimpleGraph implements Graph {

    private final Map<String, List<String>> adjacencyList;
    private final Map<String, Map<String, Integer>> weights;
    private final boolean directed;

    /**
     * Constructs a SimpleGraph.
     *
     * @param directed True if the graph is directed; false if undirected.
     */
    public SimpleGraph(boolean directed) {
        this.directed = directed;
        this.adjacencyList = new HashMap<>();
        this.weights = new HashMap<>();
    }

    /**
     * Constructs an undirected SimpleGraph by default.
     */
    public SimpleGraph() {
        this(false);
    }

    @Override
    public void addNode(String id) {
        adjacencyList.putIfAbsent(id, new ArrayList<>());
        weights.putIfAbsent(id, new HashMap<>());
    }

    @Override
    public void addEdge(String from, String to) {
        addEdge(from, to, 1);
    }

    @Override
    public void addEdge(String from, String to, int weight) {
        addNode(from);
        addNode(to);

        adjacencyList.get(from).add(to);
        weights.get(from).put(to, weight);

        if (!directed) {
            adjacencyList.get(to).add(from);
            weights.get(to).put(from, weight);
        }
    }

    @Override
    public List<String> getNeighbors(String id) {
        return adjacencyList.getOrDefault(id, new ArrayList<>());
    }

    @Override
    public int getEdgeWeight(String from, String to) {
        return weights.getOrDefault(from, Collections.emptyMap()).getOrDefault(to, -1);
    }

    @Override
    public boolean isDirected() {
        return directed;
    }

    @Override
    public void display() {
        System.out.println((directed ? "Directed" : "Undirected") + " Graph:");
        for (String node : adjacencyList.keySet()) {
            System.out.print(node + " -> ");
            List<String> neighbors = adjacencyList.get(node);
            System.out.print("[");
            for (int i = 0; i < neighbors.size(); i++) {
                String neighbor = neighbors.get(i);
                System.out.print(neighbor + "(" + getEdgeWeight(node, neighbor) + ")");
                if (i != neighbors.size() - 1) System.out.print(", ");
            }
            System.out.println("]");
        }
    }

    @Override
    public Set<String> getAllNodes() {
        return adjacencyList.keySet();
    }

    @Override
    public int getWeight(String from, String to) {
        return weights.getOrDefault(from, Collections.emptyMap()).getOrDefault(to, Integer.MAX_VALUE);
    }
}

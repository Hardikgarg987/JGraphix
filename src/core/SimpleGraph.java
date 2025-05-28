package core;

import java.util.*;

public class SimpleGraph implements Graph {
    private Map<String, Node> nodes = new HashMap<>();
    private Map<String, List<String>> adjacencyList = new HashMap<>();

    @Override
    public void addNode(String id) {
        if (!nodes.containsKey(id)) {
            Node node = new Node(id);
            nodes.put(id, node);
            adjacencyList.put(id, new ArrayList<>());
        }
    }

    @Override
    public void addEdge(String sourceId, String targetId) {
        if (!nodes.containsKey(sourceId)) addNode(sourceId);
        if (!nodes.containsKey(targetId)) addNode(targetId);

        adjacencyList.get(sourceId).add(targetId);
        adjacencyList.get(targetId).add(sourceId); // Undirected for now
    }

    @Override
    public void display() {
        for (String node : adjacencyList.keySet()) {
            System.out.println(node + " -> " + adjacencyList.get(node));
        }
    }

    @Override
    public List<String> getNeighbors(String id) {
        return adjacencyList.getOrDefault(id, new ArrayList<>());
    }
}

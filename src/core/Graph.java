package core;

import java.util.List;

public interface Graph {
    void addNode(String id);
    void addEdge(String from, String to);
    void addEdge(String from, String to, int weight);
    List<String> getNeighbors(String id);
    int getEdgeWeight(String from, String to);
    boolean isDirected();
    void display();
}

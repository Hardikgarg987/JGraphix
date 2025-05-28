package core;
import java.util.List;
import java.util.Set;

public interface Graph {
    void addNode(String id);
    void addEdge(String from, String to);
    void addEdge(String from, String to, int weight);
    List<String> getNeighbors(String id);
    int getEdgeWeight(String from, String to);
    Set<String> getAllNodes();
    int getWeight(String from, String to);
    boolean isDirected();
    void display();
}

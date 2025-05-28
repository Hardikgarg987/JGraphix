package core;
import java.util.*;

public interface Graph {
    void addNode(String id);
    void addEdge(String sourceId, String targetId);
    void display(); // For now, basic adjacency list print
    List<String> getNeighbors(String id);
}

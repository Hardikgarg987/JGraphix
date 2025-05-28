import core.*;
import algorithms.*;
import algorithms.CycleDetectionUndirected;
import java.util.List;
import algorithms.CycleDetectionDirected;

public class Main {
    public static void main(String[] args) {
        Graph directed = new SimpleGraph(true); // directed graph

        directed.addEdge("A", "B", 1);
        directed.addEdge("B", "C", 1);
        directed.addEdge("C", "D", 1);
        directed.addEdge("D", "B", 1); // introduces cycle

        directed.display();

        boolean hasCycle = CycleDetectionDirected.hasCycle(directed);
        System.out.println("\nCycle in directed graph: " + hasCycle);
    }
}


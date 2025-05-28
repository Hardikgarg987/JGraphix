import core.*;
import algorithms.*;
import algorithms.CycleDetectionUndirected;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Graph undirected = new SimpleGraph(false); // undirected

        undirected.addEdge("A", "B", 1);
        undirected.addEdge("B", "C", 1);
        undirected.addEdge("C", "D", 1);
        undirected.addEdge("D", "A", 1); // introduces a cycle

        undirected.display();

        boolean cycle = CycleDetectionUndirected.hasCycle(undirected);
        System.out.println("\nCycle in undirected graph: " + cycle);
    }
}

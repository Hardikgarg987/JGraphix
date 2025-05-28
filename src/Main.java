import core.*;
import algorithms.*;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        Graph dag = new SimpleGraph(true); // Directed Acyclic Graph

        dag.addEdge("A", "C", 1);
        dag.addEdge("B", "C", 1);
        dag.addEdge("C", "D", 1);
        dag.addEdge("D", "E", 1);
        dag.addEdge("E", "F", 1);

        dag.display();

        List<String> sorted = TopologicalSort.sort(dag);
        System.out.println("\nTopological Sort Order: " + sorted);
    }
}

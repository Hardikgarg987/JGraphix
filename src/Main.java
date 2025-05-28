import core.*;
import algorithms.BFS;
import algorithms.DFS;

public class Main {
    public static void main(String[] args) {
        Graph graph = new SimpleGraph();

        graph.addEdge("A", "B");
        graph.addEdge("A", "C");
        graph.addEdge("B", "D");
        graph.addEdge("C", "E");

        graph.display();
        BFS.traverse(graph, "A");
        DFS.traverse(graph, "A");
    }
}

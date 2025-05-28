import core.*;
import algorithms.*;

public class Main {
    public static void main(String[] args) {
        Graph graph = new SimpleGraph(true); // directed graph

        graph.addEdge("A", "B", 3);
        graph.addEdge("A", "C", 2);
        graph.addEdge("B", "D", 4);
        graph.addEdge("C", "E", 5);

        graph.display();

        TraversalContext context = new TraversalContext();
        context.setStrategy(new BFS());
        context.execute(graph, "A");

        context.setStrategy(new DFS());
        context.execute(graph, "A");
    }
}

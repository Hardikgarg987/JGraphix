import core.*;
import algorithms.*;

public class Main {
    public static void main(String[] args) {
        Graph graph = new SimpleGraph();

        graph.addEdge("A", "B");
        graph.addEdge("A", "C");
        graph.addEdge("B", "D");
        graph.addEdge("C", "E");

        graph.display();

        TraversalContext context = new TraversalContext();

        context.setStrategy(new BFS());
        context.execute(graph, "A");

        context.setStrategy(new DFS());
        context.execute(graph, "A");
    }
}

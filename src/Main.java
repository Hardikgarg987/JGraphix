import core.*;

public class Main {
    public static void main(String[] args) {
        Graph graph = new SimpleGraph();

        graph.addNode("A");
        graph.addNode("B");
        graph.addEdge("A", "B");
        graph.addEdge("A", "C");

        graph.display();
    }
}

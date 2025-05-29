import core.*;
import algorithms.*;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Create an undirected graph
        Graph g = new SimpleGraph(false);

        // Add edges with weights
        g.addEdge("A", "B", 4);
        g.addEdge("A", "C", 3);
        g.addEdge("B", "C", 1);
        g.addEdge("B", "D", 2);
        g.addEdge("C", "D", 4);
        g.addEdge("D", "E", 2);
        g.addEdge("E", "F", 6);

        // Display the graph
        System.out.println("Graph Structure:");
        g.display();

        // Compute and display MST
        System.out.println("\nMinimum Spanning Tree using Prim’s Algorithm:");
        List<Edge> mst = PrimMST.findMST(g);
        for (Edge e : mst) {
            System.out.println(e);
        }

        // Optional: Display total weight
        int totalWeight = mst.stream().mapToInt(Edge::getWeight).sum();
        System.out.println("Total MST Weight: " + totalWeight);
    }
}

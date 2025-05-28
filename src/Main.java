import core.*;
import algorithms.*;
import algorithms.CycleDetectionUndirected;
import java.util.List;
import algorithms.CycleDetectionDirected;

import algorithms.PrimMST;
import core.Edge;

public class Main {
    public static void main(String[] args) {
        Graph g = new SimpleGraph(false); // undirected

        g.addEdge("A", "B", 4);
        g.addEdge("A", "C", 3);
        g.addEdge("B", "C", 1);
        g.addEdge("B", "D", 2);
        g.addEdge("C", "D", 4);
        g.addEdge("D", "E", 2);
        g.addEdge("E", "F", 6);

        g.display();

        System.out.println("\nMinimum Spanning Tree using Prim’s Algorithm:");
        List<Edge> mst = PrimMST.findMST(g);
        for (Edge e : mst) {
            System.out.println(e);
        }
    }
}



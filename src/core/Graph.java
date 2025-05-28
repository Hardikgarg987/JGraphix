package core;

import java.util.List;
import java.util.Set;

/**
 * The Graph interface defines the essential operations for a graph data structure.
 * It supports both directed and undirected graphs, with weighted edges.
 */
public interface Graph {

    /**
     * Adds a node to the graph.
     *
     * @param id The unique identifier of the node.
     */
    void addNode(String id);

    /**
     * Adds an edge with a default weight (e.g., 1) between two nodes.
     *
     * @param from The source node ID.
     * @param to   The destination node ID.
     */
    void addEdge(String from, String to);

    /**
     * Adds an edge with a specific weight between two nodes.
     *
     * @param from   The source node ID.
     * @param to     The destination node ID.
     * @param weight The weight of the edge.
     */
    void addEdge(String from, String to, int weight);

    /**
     * Returns a list of neighbors for a given node.
     *
     * @param id The node ID.
     * @return A list of neighboring node IDs.
     */
    List<String> getNeighbors(String id);

    /**
     * Returns the weight of the edge between two nodes.
     *
     * @param from The source node ID.
     * @param to   The destination node ID.
     * @return The weight of the edge, or -1 if no edge exists.
     */
    int getEdgeWeight(String from, String to);

    /**
     * Returns a set of all node IDs in the graph.
     *
     * @return A set containing all node IDs.
     */
    Set<String> getAllNodes();

    /**
     * Returns the weight of the edge between two nodes (alternate form).
     * May return a large value if no edge exists.
     *
     * @param from The source node ID.
     * @param to   The destination node ID.
     * @return The edge weight, or Integer.MAX_VALUE if not found.
     */
    int getWeight(String from, String to);

    /**
     * Indicates whether the graph is directed.
     *
     * @return True if directed, false if undirected.
     */
    boolean isDirected();

    /**
     * Displays a visual/textual representation of the graph.
     */
    void display();
}

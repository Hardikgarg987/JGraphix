package core;

/**
 * Represents a node (vertex) in the graph.
 */
public class Node {

    /** Unique identifier for this node. */
    private String id;

    /**
     * Constructs a node with the given identifier.
     *
     * @param id The unique ID for this node.
     */
    public Node(String id) {
        this.id = id;
    }

    /**
     * Returns the node's identifier.
     *
     * @return The unique ID of the node.
     */
    public String getId() {
        return id;
    }
}

package core;

/**
 * Represents a weighted edge between two nodes in a graph.
 * Implements Comparable to allow sorting edges by their weight.
 */
public class Edge implements Comparable<Edge> {

    /** The source node ID. */
    public String from;

    /** The destination node ID. */
    public String to;

    /** The weight associated with the edge. */
    public int weight;

    /**
     * Constructs an Edge with specified source, destination, and weight.
     *
     * @param from   The source node ID.
     * @param to     The destination node ID.
     * @param weight The weight of the edge.
     */
    public Edge(String from, String to, int weight) {
        this.from = from;
        this.to = to;
        this.weight = weight;
    }

    /**
     * Compares this edge with another edge based on their weights.
     *
     * @param other The other edge to compare to.
     * @return A negative integer, zero, or a positive integer
     *         as this edge's weight is less than, equal to,
     *         or greater than the other edge's weight.
     */
    @Override
    public int compareTo(Edge other) {
        return Integer.compare(this.weight, other.weight);
    }

    /**
     * Returns a string representation of the edge.
     *
     * @return A string in the format: from --(weight)--> to
     */
    @Override
    public String toString() {
        return from + " --(" + weight + ")--> " + to;
    }

    /**
     * Returns the weight of this edge.
     *
     * @return The edge weight.
     */
    public int getWeight() {
        return weight;
    }
}

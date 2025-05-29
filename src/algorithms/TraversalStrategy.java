package algorithms;

import core.Graph;

/**
 * Interface for defining graph traversal strategies like BFS or DFS.
 */
public interface TraversalStrategy {

    /**
     * Traverses the given graph starting from the specified node.
     *
     * @param graph        The graph to traverse.
     * @param startNodeId  The ID of the starting node.
     */
    void traverse(Graph graph, String startNodeId);
}

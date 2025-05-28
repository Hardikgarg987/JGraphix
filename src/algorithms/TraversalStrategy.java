package algorithms;

import core.Graph;

public interface TraversalStrategy {
    void traverse(Graph graph, String startNodeId);
}

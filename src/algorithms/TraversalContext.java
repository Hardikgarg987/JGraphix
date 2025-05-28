package algorithms;

import core.Graph;

public class TraversalContext {
    private TraversalStrategy strategy;

    public void setStrategy(TraversalStrategy strategy) {
        this.strategy = strategy;
    }

    public void execute(Graph graph, String startNodeId) {
        if (strategy == null) {
            throw new IllegalStateException("Traversal strategy not set.");
        }
        strategy.traverse(graph, startNodeId);
    }
}

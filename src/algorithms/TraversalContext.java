package algorithms;

import core.Graph;

/**
 * Context class for applying different graph traversal strategies
 * (e.g., BFS, DFS) using the Strategy Pattern.
 */
public class TraversalContext {
    private TraversalStrategy strategy;

    /**
     * Sets the traversal strategy to be used.
     *
     * @param strategy The traversal strategy (e.g., new BFS(), new DFS()).
     */
    public void setStrategy(TraversalStrategy strategy) {
        this.strategy = strategy;
    }

    /**
     * Executes the traversal from the given start node using the set strategy.
     *
     * @param graph        The graph to traverse.
     * @param startNodeId  The ID of the node to start traversal from.
     * @throws IllegalStateException if no traversal strategy is set.
     */
    public void execute(Graph graph, String startNodeId) {
        if (strategy == null) {
            throw new IllegalStateException("Traversal strategy not set.");
        }
        strategy.traverse(graph, startNodeId);
    }
}

package core;

import algorithms.BFS;
import algorithms.DFS;
import algorithms.Dijkstra;
import java.util.*;

/**
 * Fixed vertices 0..size-1, with hGraph's last-write-wins edge semantics.
 * Matrix and list accessors return snapshots. Only the matrix costs O(size^2).
 */
public final class IndexedGraph {
    private final List<Map<Integer, Integer>> rows = new ArrayList<>();
    private final boolean directed;

    public IndexedGraph(int size, boolean directed) {
        if (size < 0) throw new IllegalArgumentException("Negative size");
        this.directed = directed;
        for (int i = 0; i < size; i++) rows.add(new LinkedHashMap<>());
    }

    private String id(int vertex) {
        if (vertex < 0 || vertex >= rows.size())
            throw new IllegalArgumentException("Invalid vertex " + vertex);
        return Integer.toString(vertex);
    }

    public void addEdge(int from, int to) { addEdge(from, to, 1); }

    public void addEdge(int from, int to, int weight) {
        id(from);
        id(to);
        if (weight < 0 || weight == Integer.MAX_VALUE)
            throw new IllegalArgumentException("Expected a finite nonnegative weight");
        rows.get(from).put(to, weight);
        if (!directed) rows.get(to).put(from, weight);
    }

    public Map<Integer, Map<Integer, Integer>> getList() {
        Map<Integer, Map<Integer, Integer>> result = new LinkedHashMap<>();
        for (int i = 0; i < rows.size(); i++)
            result.put(i, new LinkedHashMap<>(rows.get(i)));
        return result;
    }

    public int[][] getMatrix() {
        int[][] result = new int[rows.size()][rows.size()];
        for (int i = 0; i < rows.size(); i++) {
            int[] row = result[i];
            Arrays.fill(row, Integer.MAX_VALUE);
            row[i] = 0;
            rows.get(i).forEach((to, weight) -> row[to] = weight);
        }
        return result;
    }

    /** Materialize each stored arc once, including reverse arcs for undirected edges. */
    private Graph traversalGraph() {
        SimpleGraph graph = new SimpleGraph(true);
        for (int i = 0; i < rows.size(); i++) {
            String from = id(i);
            graph.addNode(from);
            rows.get(i).forEach((to, weight) -> graph.addEdge(from, id(to), weight));
        }
        return graph;
    }

    public List<Integer> bfs(int start) {
        return new BFS().traverse(traversalGraph(), id(start)).stream().map(Integer::valueOf).toList();
    }

    public List<Integer> dfs(int start) {
        return new DFS().traverse(traversalGraph(), id(start)).stream().map(Integer::valueOf).toList();
    }

    /** Integer.MAX_VALUE indicates an unreachable or unrepresentable distance. */
    public int[] dijkstra(int start) {
        Map<String, Integer> distances = Dijkstra.shortestPaths(traversalGraph(), id(start));
        int[] result = new int[rows.size()];
        for (int i = 0; i < rows.size(); i++) result[i] = distances.get(id(i));
        return result;
    }
}

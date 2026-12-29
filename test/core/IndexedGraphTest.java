package core;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class IndexedGraphTest {
    @Test void sixVertexExample() {
        IndexedGraph graph = new IndexedGraph(6, false);
        graph.addEdge(0, 1);
        graph.addEdge(0, 4, 5);
        graph.addEdge(1, 2);
        graph.addEdge(2, 3);
        graph.addEdge(5, 4, 2);
        graph.addEdge(3, 4, 7);
        assertEquals(List.of(0, 1, 4, 2, 5, 3), graph.bfs(0));
        assertEquals(List.of(0, 1, 2, 3, 4, 5), graph.dfs(0));
        assertArrayEquals(new int[]{0, 1, 2, 3, 5, 7}, graph.dijkstra(0));
        assertEquals(2, graph.getMatrix()[4][5]);
    }

    @Test void directedReplacementAndIsolation() {
        IndexedGraph g = new IndexedGraph(3, true);
        g.addEdge(0, 1, 4);
        g.addEdge(0, 1, 0);
        g.getList().get(0).clear();
        assertEquals(0, g.getList().get(0).get(1));
        assertEquals(Integer.MAX_VALUE, g.getMatrix()[1][0]);
        assertArrayEquals(new int[]{0, 0, Integer.MAX_VALUE}, g.dijkstra(0));
        assertThrows(IllegalArgumentException.class, () -> g.addEdge(1, 3));
        assertThrows(IllegalArgumentException.class, () -> g.dfs(-1));
        assertThrows(IllegalArgumentException.class, () -> g.addEdge(0, 1, -1));
    }

    @Test void largePathsCannotWrapNegative() {
        IndexedGraph g = new IndexedGraph(3, true);
        g.addEdge(0, 1, Integer.MAX_VALUE - 1);
        g.addEdge(1, 2, 2);
        assertEquals(Integer.MAX_VALUE, g.dijkstra(0)[2]);
    }
}

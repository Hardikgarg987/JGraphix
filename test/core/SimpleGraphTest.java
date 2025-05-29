package core;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SimpleGraphTest {

    @Test
    public void testAddNode() {
        SimpleGraph graph = new SimpleGraph(false);
        graph.addNode("X");
        assertTrue(graph.getAllNodes().contains("X"));
    }
}

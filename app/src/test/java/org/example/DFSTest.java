package org.example;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class DFSTest {

    @Test
    void testDFS_SimpleConnectedGraph() {
        Graph g = new Graph();
        g.addEdge(1, 2);

        DFS dfs = new DFS(g);
        dfs.run(1);
        List<String> trace = dfs.getTrace();

        List<String> expected = List.of(
            "ENTER_NODE 1",
            "MARK_VISITED 1",
            "CHECK_NEIGHBOR 2 OF 1",
            "VISIT_NEIGHBOR 2",
                "ENTER_NODE 2",
                "MARK_VISITED 2",
                "CHECK_NEIGHBOR 1 OF 2",
                "SKIP_VISITED 1",
                "EXIT_NODE 2",
            "EXIT_NODE 1"
        );

        assertIterableEquals(expected, trace);
    }

    @Test
    void testDFS_TriangleCycle() {
        Graph g = new Graph();
        g.addEdge(1, 2);
        g.addEdge(2, 3);
        g.addEdge(3, 1);

        DFS dfs = new DFS(g);
        dfs.run(1);
        List<String> trace = dfs.getTrace();

        List<String> expected = List.of(
            "ENTER_NODE 1",
            "MARK_VISITED 1",
            "CHECK_NEIGHBOR 2 OF 1",
            "VISIT_NEIGHBOR 2",
                "ENTER_NODE 2",
                "MARK_VISITED 2",
                "CHECK_NEIGHBOR 1 OF 2",
                "SKIP_VISITED 1",
                "CHECK_NEIGHBOR 3 OF 2",
                "VISIT_NEIGHBOR 3",
                    "ENTER_NODE 3",
                    "MARK_VISITED 3",
                    "CHECK_NEIGHBOR 1 OF 3",
                    "SKIP_VISITED 1",
                    "CHECK_NEIGHBOR 2 OF 3",
                    "SKIP_VISITED 2",
                    "EXIT_NODE 3",
                "EXIT_NODE 2",
            "CHECK_NEIGHBOR 3 OF 1",
            "SKIP_VISITED 3",
            "EXIT_NODE 1"
        );

        assertIterableEquals(expected, trace);
    }
    
    @Test
    void testDFS_DisconnectedNode() {
        Graph g = new Graph();
        g.addEdge(1, 2);
        g.addVertex(3);

        DFS dfs = new DFS(g);
        dfs.run(1);
        List<String> trace = dfs.getTrace();

        List<String> expected = List.of(
            "ENTER_NODE 1",
            "MARK_VISITED 1",
            "CHECK_NEIGHBOR 2 OF 1",
            "VISIT_NEIGHBOR 2",
                "ENTER_NODE 2",
                "MARK_VISITED 2",
                "CHECK_NEIGHBOR 1 OF 2",
                "SKIP_VISITED 1",
                "EXIT_NODE 2",
            "EXIT_NODE 1"
        );

        assertIterableEquals(expected, trace);
    }
}

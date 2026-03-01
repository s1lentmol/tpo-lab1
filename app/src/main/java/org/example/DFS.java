package org.example;

import java.util.*;

public class DFS {
    
    private final List<String> executionTrace = new ArrayList<>();
    private final Set<Integer> visited = new HashSet<>();
    private final Graph graph;

    public DFS(Graph graph) {
        this.graph = graph;
    }

    public List<String> getTrace() {
        return executionTrace;
    }

    public void run(int startVertex) {
        executionTrace.clear();
        visited.clear();
        dfs(startVertex);
    }
    
    private void dfs(int v) {
        log("ENTER_NODE " + v);
        
        visited.add(v);
        log("MARK_VISITED " + v);
        
        for (int neighbor : graph.getAdjVertices(v)) {
            log("CHECK_NEIGHBOR " + neighbor + " OF " + v);
            
            if (!visited.contains(neighbor)) {
                log("VISIT_NEIGHBOR " + neighbor);
                dfs(neighbor);
            } else {
                log("SKIP_VISITED " + neighbor);
            }
        }
        
        log("EXIT_NODE " + v);
    }
    
    private void log(String event) {
        executionTrace.add(event);
    }
}

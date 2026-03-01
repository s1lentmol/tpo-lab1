package org.example;

import java.util.*;

public class Graph {
    private final Map<Integer, List<Integer>> adjVertices = new HashMap<>();

    public void addVertex(int v) {
        adjVertices.putIfAbsent(v, new ArrayList<>());
    }

    public void addEdge(int v1, int v2) {
        adjVertices.putIfAbsent(v1, new ArrayList<>());
        adjVertices.putIfAbsent(v2, new ArrayList<>());
        adjVertices.get(v1).add(v2);
        adjVertices.get(v2).add(v1);
    }
    

    public List<Integer> getAdjVertices(int v) {
        List<Integer> neighbors = adjVertices.getOrDefault(v, new ArrayList<>());
        Collections.sort(neighbors);
        return neighbors;
    }
    
    public Set<Integer> getAllVertices() {
        return adjVertices.keySet();
    }
}

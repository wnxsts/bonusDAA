package org.example;
import java.util.ArrayList;
import java.util.List;

public class Graph {
    private final int n;
    private final List<Edge> edges = new ArrayList<>();

    public Graph(int n) {
        this.n = n;
    }

    public void addEdge(int u, int v, int w) {
        edges.add(new Edge(u, v, w));
    }

    public List<Edge> getEdges() {
        return edges;
    }

    public int getVertexCount() {
        return n;
    }
}
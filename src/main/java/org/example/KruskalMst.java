package org.example;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class KruskalMst {


    public static List<Edge> buildMst(Graph graph) {
        int n = graph.getVertexCount();
        List<Edge> edges = new ArrayList<>(graph.getEdges());
        Collections.sort(edges);

        DisjointSetUnion dsu = new DisjointSetUnion(n);
        List<Edge> mstEdges = new ArrayList<>();

        for (Edge e : edges) {
            if (dsu.union(e.u, e.v)) {
                e.inMst = true;
                mstEdges.add(e);
                if (mstEdges.size() == n - 1) break;
            }
        }
        return mstEdges;
    }

    public static int totalWeight(List<Edge> mstEdges) {
        int sum = 0;
        for (Edge e : mstEdges) {
            sum += e.weight;
        }
        return sum;
    }
}
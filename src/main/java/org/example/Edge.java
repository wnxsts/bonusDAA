
package org.example;
public class Edge implements Comparable<Edge> {
    int u;
    int v;
    int weight;
    boolean inMst;

    public Edge(int u, int v, int weight) {
        this.u = u;
        this.v = v;
        this.weight = weight;
    }

    @Override
    public int compareTo(Edge other) {
        return Integer.compare(this.weight, other.weight);
    }

    @Override
    public String toString() {
        return "(" + u + " - " + v + ", w=" + weight + ")";
    }
}
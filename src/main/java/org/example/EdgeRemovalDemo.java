package org.example;
import java.util.*;
public class EdgeRemovalDemo {

    public static void main(String[] args) {

        Graph g = new Graph(6);
        g.addEdge(0, 1, 4);
        g.addEdge(0, 2, 3);
        g.addEdge(1, 2, 1);
        g.addEdge(1, 3, 2);
        g.addEdge(2, 3, 4);
        g.addEdge(3, 4, 2);
        g.addEdge(4, 5, 6);
        g.addEdge(2, 5, 5);

        List<Edge> mst = KruskalMst.buildMst(g);

        System.out.println("Initial MST edges:");
        for (int i = 0; i < mst.size(); i++) {
            System.out.println(i + ": " + mst.get(i));
        }
        System.out.println("Total MST weight = " + KruskalMst.totalWeight(mst));
        System.out.println();

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter index of edge to remove from MST (0.." + (mst.size() - 1) + "): ");
        int idx = sc.nextInt();
        if (idx < 0 || idx >= mst.size()) {
            System.out.println("Invalid index.");
            return;
        }

        Edge removed = mst.get(idx);
        System.out.println("Removing edge: " + removed);
        System.out.println();

        int n = g.getVertexCount();
        List<List<Integer>> adj = buildAdjacencyFromMstWithoutEdge(n, mst, removed);
        int[] comp = new int[n];
        Arrays.fill(comp, -1);

        int compId = 0;
        for (int v = 0; v < n; v++) {
            if (comp[v] == -1) {
                dfs(v, compId, comp, adj);
                compId++;
            }
        }

        System.out.println("Components after removing the edge:");
        for (int c = 0; c < compId; c++) {
            System.out.print("Component " + c + ": ");
            for (int v = 0; v < n; v++) {
                if (comp[v] == c) {
                    System.out.print(v + " ");
                }
            }
            System.out.println();
        }
        System.out.println();

        Edge replacement = findReplacementEdge(g, removed, comp);
        if (replacement == null) {
            System.out.println("No replacement edge found. Graph becomes disconnected.");
            return;
        }

        System.out.println("Replacement edge to reconnect MST: " + replacement);
        System.out.println();

        List<Edge> newMstEdges = new ArrayList<>();
        int newTotal = 0;
        for (Edge e : mst) {
            if (e != removed) {
                newMstEdges.add(e);
                newTotal += e.weight;
            }
        }
        newMstEdges.add(replacement);
        newTotal += replacement.weight;

        System.out.println("New MST edges after reconnection:");
        for (Edge e : newMstEdges) {
            System.out.println(e);
        }
        System.out.println("New MST total weight = " + newTotal);
    }

    private static List<List<Integer>> buildAdjacencyFromMstWithoutEdge(
            int n, List<Edge> mst, Edge removed) {

        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for (Edge e : mst) {
            if (e == removed) continue;
            adj.get(e.u).add(e.v);
            adj.get(e.v).add(e.u);
        }
        return adj;
    }

    private static void dfs(int v, int compId, int[] comp, List<List<Integer>> adj) {
        comp[v] = compId;
        for (int to : adj.get(v)) {
            if (comp[to] == -1) {
                dfs(to, compId, comp, adj);
            }
        }
    }

    private static Edge findReplacementEdge(Graph g, Edge removed, int[] comp) {
        Edge best = null;
        for (Edge e : g.getEdges()) {
            if (e == removed) continue;
            if (comp[e.u] != comp[e.v]) {         // пересекает разрез
                if (best == null || e.weight < best.weight) {
                    best = e;
                }
            }
        }
        return best;
    }
}
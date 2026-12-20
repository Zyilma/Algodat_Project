package algodat.graph;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.PriorityQueue;

/**
 * Minimum spanning trees of undirected graphs (a minimum spanning <em>forest</em> if the graph is
 * disconnected). Both algorithms return edges whose total weight is minimal.
 */
public final class MST {
    private MST() {
    }

    private static void requireUndirected(Graph g) {
        if (g.isDirected()) throw new IllegalArgumentException("MST requires an undirected graph");
    }

    /** Kruskal: sort edges, add each one that joins two components. O(E log E). */
    public static List<Edge> kruskal(Graph g) {
        requireUndirected(g);
        List<Edge> sorted = new ArrayList<>(g.getEdges());
        Collections.sort(sorted);
        DisjointSet sets = new DisjointSet(g.getVertexCount());
        List<Edge> result = new ArrayList<>();
        for (Edge e : sorted) {
            if (sets.union(e.getFrom(), e.getTo())) result.add(e);
        }
        return result;
    }

    /** Prim with a binary min-heap of frontier edges. O(E log V). */
    public static List<Edge> prim(Graph g) {
        requireUndirected(g);
        int n = g.getVertexCount();
        boolean[] inTree = new boolean[n];
        List<Edge> result = new ArrayList<>();
        PriorityQueue<Edge> frontier = new PriorityQueue<>();
        for (int start = 0; start < n; start++) {
            if (inTree[start]) continue;
            inTree[start] = true;
            frontier.addAll(g.getNeighbors(start));
            while (!frontier.isEmpty()) {
                Edge e = frontier.poll();
                if (inTree[e.getTo()]) continue;                   // would close a cycle
                inTree[e.getTo()] = true;
                result.add(e);
                frontier.addAll(g.getNeighbors(e.getTo()));
            }
        }
        return result;
    }

    public static long totalWeight(List<Edge> edges) {
        long sum = 0;
        for (Edge e : edges) sum += e.getWeight();
        return sum;
    }

    public static void printMST(String title, List<Edge> mst) {
        System.out.println(title + ":");
        for (Edge e : mst) {
            System.out.println("  " + e.getFrom() + " -- " + e.getTo() + "  (w=" + e.getWeight() + ")");
        }
        System.out.println("  total weight = " + totalWeight(mst));
    }

    /** Disjoint-set forest with path compression and union by rank. */
    private static final class DisjointSet {
        private final int[] parent;
        private final int[] rank;

        DisjointSet(int n) {
            parent = new int[n];
            rank = new int[n];
            for (int i = 0; i < n; i++) parent[i] = i;
        }

        int find(int x) {
            if (parent[x] != x) parent[x] = find(parent[x]);
            return parent[x];
        }

        /** @return {@code true} if the two elements were in different sets */
        boolean union(int a, int b) {
            int ra = find(a);
            int rb = find(b);
            if (ra == rb) return false;
            if (rank[ra] < rank[rb]) { int t = ra; ra = rb; rb = t; }
            parent[rb] = ra;
            if (rank[ra] == rank[rb]) rank[ra]++;
            return true;
        }
    }
}

package algodat.graph;

/** Cycle detection by depth-first search; O(V + E). */
public final class CycleDetection {
    private CycleDetection() {
    }

    public static boolean hasCycle(Graph g) {
        return g.isDirected() ? hasDirectedCycle(g) : hasUndirectedCycle(g);
    }

    // ---------- directed: three-state DFS (0 = unvisited, 1 = on current path, 2 = finished) ----------

    private static boolean hasDirectedCycle(Graph g) {
        int[] state = new int[g.getVertexCount()];
        for (int v = 0; v < g.getVertexCount(); v++) {
            if (state[v] == 0 && dfsDirected(g, v, state)) return true;
        }
        return false;
    }

    private static boolean dfsDirected(Graph g, int u, int[] state) {
        state[u] = 1;
        for (Edge e : g.getNeighbors(u)) {
            int v = e.getTo();
            if (state[v] == 1) return true;                       // back edge (also a self-loop)
            if (state[v] == 0 && dfsDirected(g, v, state)) return true;
        }
        state[u] = 2;
        return false;
    }

    // ---------- undirected: DFS with parent tracking ----------

    private static boolean hasUndirectedCycle(Graph g) {
        boolean[] visited = new boolean[g.getVertexCount()];
        for (int v = 0; v < g.getVertexCount(); v++) {
            if (!visited[v] && dfsUndirected(g, v, -1, visited)) return true;
        }
        return false;
    }

    /**
     * The edge back to the parent is skipped exactly once; a second edge to the parent is a parallel
     * edge, hence a cycle. A self-loop is a cycle by itself.
     */
    private static boolean dfsUndirected(Graph g, int u, int parent, boolean[] visited) {
        visited[u] = true;
        boolean parentEdgeSkipped = false;
        for (Edge e : g.getNeighbors(u)) {
            int v = e.getTo();
            if (v == u) return true;                               // self-loop
            if (v == parent && !parentEdgeSkipped) {               // the tree edge we came through
                parentEdgeSkipped = true;
                continue;
            }
            if (visited[v]) return true;                           // back edge or parallel edge
            if (dfsUndirected(g, v, u, visited)) return true;
        }
        return false;
    }
}

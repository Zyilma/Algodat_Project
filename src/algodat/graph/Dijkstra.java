package algodat.graph;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

public final class Dijkstra {
    private Dijkstra() {
    }

    public static final class Result {
        private final int source;
        private final long[] dist;
        private final int[] prev;

        private Result(int source, long[] dist, int[] prev) {
            this.source = source;
            this.dist = dist;
            this.prev = prev;
        }

        public int getSource() { return source; }

        public boolean isReachable(int v) { return dist[v] != Long.MAX_VALUE; }

        public long getDistance(int v) { return dist[v]; }

        public List<Integer> getPath(int v) {
            List<Integer> path = new ArrayList<>();
            if (!isReachable(v)) return path;
            for (int cur = v; cur != -1; cur = prev[cur]) path.add(cur);
            Collections.reverse(path);
            return path;
        }

        public void print() {
            System.out.println("Shortest paths from " + source + ":");
            for (int v = 0; v < dist.length; v++) {
                if (isReachable(v)) {
                    System.out.println("  to " + v + ": distance " + dist[v] + ", path " + getPath(v));
                } else {
                    System.out.println("  to " + v + ": unreachable");
                }
            }
        }
    }

    public static Result shortestPaths(Graph g, int source) {
        int n = g.getVertexCount();
        if (source < 0 || source >= n) throw new IllegalArgumentException("Invalid source " + source);
        for (Edge e : g.getEdges()) {
            if (e.getWeight() < 0) {
                throw new IllegalArgumentException("Dijkstra requires non-negative weights, found " + e);
            }
        }
        long[] dist = new long[n];
        int[] prev = new int[n];
        java.util.Arrays.fill(dist, Long.MAX_VALUE);
        java.util.Arrays.fill(prev, -1);
        dist[source] = 0;

        PriorityQueue<long[]> pq = new PriorityQueue<>(Comparator.comparingLong((long[] a) -> a[0]));
        pq.add(new long[] {0, source});
        while (!pq.isEmpty()) {
            long[] top = pq.poll();
            long d = top[0];
            int u = (int) top[1];
            if (d > dist[u]) continue;
            for (Edge e : g.getNeighbors(u)) {
                long nd = d + e.getWeight();
                if (nd < dist[e.getTo()]) {
                    dist[e.getTo()] = nd;
                    prev[e.getTo()] = u;
                    pq.add(new long[] {nd, e.getTo()});
                }
            }
        }
        return new Result(source, dist, prev);
    }
}

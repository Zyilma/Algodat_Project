package algodat.graph;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Graph {
    private final int vertexCount;
    private final boolean directed;
    private final boolean weighted;
    private final List<List<Edge>> adjacency = new ArrayList<>();
    private final List<Edge> edges = new ArrayList<>();

    public Graph(int vertexCount, boolean directed, boolean weighted) {
        if (vertexCount < 0) throw new IllegalArgumentException("vertexCount must be >= 0");
        this.vertexCount = vertexCount;
        this.directed = directed;
        this.weighted = weighted;
        for (int i = 0; i < vertexCount; i++) adjacency.add(new ArrayList<>());
    }

    public int getVertexCount() { return vertexCount; }
    public boolean isDirected() { return directed; }
    public boolean isWeighted() { return weighted; }
    public int getEdgeCount() { return edges.size(); }

    public void addEdge(int u, int v) {
        if (weighted) {
            throw new IllegalStateException("Weighted graph: use addEdge(u, v, weight)");
        }
        add(u, v, 1);
    }

    public void addEdge(int u, int v, int weight) {
        if (!weighted) {
            throw new IllegalStateException("Unweighted graph: use addEdge(u, v)");
        }
        add(u, v, weight);
    }

    private void add(int u, int v, int weight) {
        checkVertex(u);
        checkVertex(v);
        edges.add(new Edge(u, v, weight));
        adjacency.get(u).add(new Edge(u, v, weight));
        if (!directed && u != v) adjacency.get(v).add(new Edge(v, u, weight));
    }

    private void checkVertex(int v) {
        if (v < 0 || v >= vertexCount) {
            throw new IllegalArgumentException("Vertex " + v + " out of range 0.." + (vertexCount - 1));
        }
    }

    public List<Edge> getNeighbors(int u) {
        checkVertex(u);
        return Collections.unmodifiableList(adjacency.get(u));
    }

    public List<Edge> getEdges() {
        return Collections.unmodifiableList(edges);
    }

    public void printGraph() {
        System.out.println("Graph: " + (directed ? "directed" : "undirected") + ", "
                + (weighted ? "weighted" : "unweighted") + ", V=" + vertexCount + ", E=" + edges.size());
        for (int u = 0; u < vertexCount; u++) {
            StringBuilder sb = new StringBuilder("  " + u + " ->");
            for (Edge e : adjacency.get(u)) {
                sb.append(' ').append(e.getTo());
                if (weighted) sb.append('(').append(e.getWeight()).append(')');
            }
            System.out.println(sb);
        }
    }
}

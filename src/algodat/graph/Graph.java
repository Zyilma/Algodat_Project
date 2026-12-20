package algodat.graph;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Graph on vertices {@code 0..n-1}, stored as an adjacency list plus a list of unique edges.
 * Supports all four combinations of directed/undirected and weighted/unweighted.
 *
 * <p>{@link #addEdge(int, int)} is only legal on unweighted graphs and
 * {@link #addEdge(int, int, int)} only on weighted ones; the wrong overload throws
 * {@link IllegalStateException}. Unweighted edges have weight 1. Parallel edges and self-loops are allowed.
 * An undirected edge appears once in {@link #getEdges()} but in the adjacency lists of both endpoints.</p>
 */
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

    /** Adds an edge to an <em>unweighted</em> graph. */
    public void addEdge(int u, int v) {
        if (weighted) {
            throw new IllegalStateException("Weighted graph: use addEdge(u, v, weight)");
        }
        add(u, v, 1);
    }

    /** Adds an edge to a <em>weighted</em> graph. */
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

    /** Outgoing edges of {@code u} (read-only view). */
    public List<Edge> getNeighbors(int u) {
        checkVertex(u);
        return Collections.unmodifiableList(adjacency.get(u));
    }

    /** Every edge exactly once, in insertion order (read-only view). */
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

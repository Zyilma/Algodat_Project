package algodat.graph;

/** Weighted edge {@code from -> to}; natural order is by weight, then {@code from}, then {@code to}. */
public class Edge implements Comparable<Edge> {
    private final int from;
    private final int to;
    private final int weight;

    public Edge(int from, int to, int weight) {
        this.from = from;
        this.to = to;
        this.weight = weight;
    }

    public int getFrom() { return from; }
    public int getTo() { return to; }
    public int getWeight() { return weight; }

    @Override
    public int compareTo(Edge other) {
        int c = Integer.compare(weight, other.weight);
        if (c != 0) return c;
        c = Integer.compare(from, other.from);
        return c != 0 ? c : Integer.compare(to, other.to);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Edge)) return false;
        Edge e = (Edge) o;
        return from == e.from && to == e.to && weight == e.weight;
    }

    @Override
    public int hashCode() {
        return 31 * (31 * from + to) + weight;
    }

    @Override
    public String toString() {
        return "(" + from + ", " + to + ", w=" + weight + ")";
    }
}

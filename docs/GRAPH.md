<table>
<tr>
<td><a href="../README.md">Overview</a></td>
<td><a href="LINKED_LIST.md">Linked Lists</a></td>
<td><a href="SORTING.md">Sorting</a></td>
<td><a href="STACK.md">Stack</a></td>
<td><a href="QUEUE.md">Queue</a></td>
<td><a href="TREE.md">Tree</a></td>
<td>[ Graph ]</td>
<td><a href="TECHNICAL_REPORT.md">Report</a></td>
</tr>
</table>

---

# Graph (`algodat.graph`)

Package `algodat.graph`: a graph that supports all four directed/undirected × weighted/unweighted combinations, with cycle detection, minimum spanning trees and shortest paths. Vertices are the integers `0 .. n-1`.

## Overview

| Class | Role | Key Algorithm / Data Structure |
|---|---|---|
| `Edge` | Weighted edge record | `from`, `to`, `weight`; `Comparable<Edge>` |
| `Graph` | Unified graph representation | Adjacency list + unique edge list; enforces valid `addEdge` overload |
| `CycleDetection` | Cycle checker | 3-state DFS (directed) and parent-tracking DFS with self-loop / parallel-edge support (undirected) |
| `MST` | Minimum spanning tree algorithms | Kruskal (internal disjoint set with path compression and union by rank) and Prim (min-heap PQ) |
| `Dijkstra` | Single-source shortest paths | Priority-queue relaxation with negative-weight guard and path reconstruction |

## API Reference

### `Graph`

- `new Graph(int vertexCount, boolean directed, boolean weighted)` — Create an empty graph
- `void addEdge(int u, int v)` — Only for **unweighted** graphs (weight 1); on a weighted graph it throws `IllegalStateException`
- `void addEdge(int u, int v, int weight)` — Only for **weighted** graphs; on an unweighted graph it throws `IllegalStateException`
- `List<Edge> getNeighbors(int u)` — Outgoing edges of `u` (read-only). An undirected edge appears in both endpoints' lists
- `List<Edge> getEdges()` — Every edge exactly once, in insertion order (read-only)
- `int getVertexCount()` / `int getEdgeCount()` — Sizes
- `boolean isDirected()` / `boolean isWeighted()` — Kind of graph
- `void printGraph()` — Prints the adjacency list

An out-of-range vertex throws `IllegalArgumentException`. Parallel edges and self-loops are allowed.

### `CycleDetection`

- `static boolean hasCycle(Graph g)` — Chooses the directed or undirected algorithm from the graph

Undirected detection skips the edge back to the parent exactly once, so a second edge to the parent (a parallel edge) and a self-loop are reported as cycles, while a single tree edge is not.

### `MST`

- `static List<Edge> kruskal(Graph g)` — Minimum spanning tree (a spanning forest if disconnected)
- `static List<Edge> prim(Graph g)` — Same result weight; runs from every unvisited vertex so forests work too
- `static long totalWeight(List<Edge> edges)` — Sum of weights
- `static void printMST(String title, List<Edge> mst)` — Prints the edges and the total weight

Both throw `IllegalArgumentException` for a directed graph. Unweighted undirected graphs are accepted (all weights are 1).

### `Dijkstra`

- `static Dijkstra.Result shortestPaths(Graph g, int source)` — Throws `IllegalArgumentException` for a negative edge weight or an invalid source
- `Result.getDistance(int v)` — Shortest distance, or `Long.MAX_VALUE` if unreachable
- `Result.isReachable(int v)` — Reachability from the source
- `Result.getPath(int v)` — Vertices from the source to `v`; empty if unreachable
- `Result.getSource()` / `Result.print()` — Source vertex and a printed summary

## Time & Space Complexity

`V` is the number of vertices and `E` the number of edges.

| Algorithm | Time | Space | Notes |
|---|---|---|---|
| `Graph.addEdge` | O(1) amortized | O(1) | |
| `Graph.getNeighbors` | O(1) | O(1) | Returns a view |
| `CycleDetection.hasCycle` | O(V + E) | O(V) | Recursion depth up to V |
| `MST.kruskal` | O(E log E) | O(V + E) | Dominated by sorting; disjoint set is nearly O(α(V)) per operation |
| `MST.prim` | O(E log V) | O(V + E) | Lazy min-heap of frontier edges |
| `Dijkstra.shortestPaths` | O((V + E) log V) | O(V + E) | Stale heap entries are skipped |

## Java Usage Example

```java
import algodat.graph.CycleDetection;
import algodat.graph.Dijkstra;
import algodat.graph.Edge;
import algodat.graph.Graph;
import algodat.graph.MST;
import java.util.List;

public class Example {
    public static void main(String[] args) {
        Graph g = new Graph(4, false, true);       // undirected, weighted
        g.addEdge(0, 1, 1);
        g.addEdge(1, 2, 2);
        g.addEdge(2, 3, 3);
        g.addEdge(0, 3, 10);

        System.out.println(CycleDetection.hasCycle(g));   // true (0-1-2-3-0)

        List<Edge> kruskal = MST.kruskal(g);
        List<Edge> prim = MST.prim(g);
        System.out.println(MST.totalWeight(kruskal) + " " + MST.totalWeight(prim));  // 6 6

        Dijkstra.Result r = Dijkstra.shortestPaths(g, 0);
        System.out.println(r.getDistance(3) + " " + r.getPath(3));  // 6 [0, 1, 2, 3]
    }
}
```

## Run the Demo

```bash
java -cp out test.GraphDemo
```

---

[← Prev: Tree](TREE.md) | [Home](../README.md) | [Next: Report →](TECHNICAL_REPORT.md)

package algodat.demo;

import static algodat.demo.Checks.check;
import static algodat.demo.Checks.section;
import static algodat.demo.Checks.throwsEx;

import algodat.graph.CycleDetection;
import algodat.graph.Dijkstra;
import algodat.graph.Edge;
import algodat.graph.Graph;
import algodat.graph.MST;
import java.util.Arrays;
import java.util.List;

/** Demonstrates Graph (4 kinds), CycleDetection, Kruskal/Prim MST and Dijkstra. */
public class GraphDemo {

    public static void main(String[] args) {
        run();
        Checks.finish();
    }

    public static void run() {
        Checks.module("Graph");
        System.out.println("################ GRAPH DEMO ################");
        construction();
        cycles();
        mst();
        dijkstra();
    }

    private static Graph weightedUndirected() {
        Graph g = new Graph(6, false, true);
        g.addEdge(0, 1, 5);
        g.addEdge(0, 2, 3);
        g.addEdge(1, 2, 1);
        g.addEdge(1, 3, 2);
        g.addEdge(2, 3, 4);
        g.addEdge(3, 4, 2);
        g.addEdge(4, 5, 6);
        return g;
    }

    private static void construction() {
        section("Graph: four combinations and strict addEdge overloads");
        Graph uu = new Graph(3, false, false);
        uu.addEdge(0, 1);
        uu.addEdge(1, 2);
        Graph ud = new Graph(3, true, false);
        ud.addEdge(0, 1);
        ud.addEdge(1, 2);
        Graph wu = new Graph(3, false, true);
        wu.addEdge(0, 1, 7);
        wu.addEdge(1, 2, 2);
        Graph wd = new Graph(3, true, true);
        wd.addEdge(0, 1, 7);
        wd.addEdge(1, 2, 2);
        for (Graph g : new Graph[] {uu, ud, wu, wd}) g.printGraph();

        check("undirected: 2 unique edges but 4 adjacency entries",
                uu.getEdgeCount() == 2 && uu.getNeighbors(1).size() == 2 && uu.getNeighbors(0).size() == 1);
        check("directed: edge only in the source's adjacency list", ud.getNeighbors(1).size() == 1 && ud.getNeighbors(2).isEmpty());
        check("unweighted edges have weight 1", uu.getEdges().get(0).getWeight() == 1);
        check("weighted edges keep their weight", wu.getEdges().get(0).getWeight() == 7 && wd.isWeighted() && wd.isDirected());
        check("addEdge(u, v, w) on an unweighted graph throws IllegalStateException",
                throwsEx(IllegalStateException.class, () -> uu.addEdge(0, 2, 5)));
        check("addEdge(u, v) on a weighted graph throws IllegalStateException",
                throwsEx(IllegalStateException.class, () -> wu.addEdge(0, 2)));
        check("out-of-range vertex throws IllegalArgumentException",
                throwsEx(IllegalArgumentException.class, () -> uu.addEdge(0, 9)));
        check("Edge natural order is by weight",
                new Edge(0, 1, 2).compareTo(new Edge(0, 1, 5)) < 0 && new Edge(1, 2, 3).compareTo(new Edge(0, 2, 3)) > 0);
    }

    private static void cycles() {
        section("CycleDetection");
        Graph dag = new Graph(4, true, false);
        dag.addEdge(0, 1); dag.addEdge(0, 2); dag.addEdge(1, 3); dag.addEdge(2, 3);
        check("directed diamond DAG: no cycle", !CycleDetection.hasCycle(dag));

        Graph dcycle = new Graph(4, true, false);
        dcycle.addEdge(0, 1); dcycle.addEdge(1, 2); dcycle.addEdge(2, 3); dcycle.addEdge(3, 1);
        check("directed 1->2->3->1: cycle", CycleDetection.hasCycle(dcycle));

        Graph dself = new Graph(2, true, false);
        dself.addEdge(1, 1);
        check("directed self-loop: cycle", CycleDetection.hasCycle(dself));

        Graph dlate = new Graph(5, true, false);   // cycle only reachable from a later DFS root
        dlate.addEdge(0, 1); dlate.addEdge(2, 3); dlate.addEdge(3, 4); dlate.addEdge(4, 2);
        check("directed, cycle in a second component: cycle", CycleDetection.hasCycle(dlate));

        Graph tree = new Graph(5, false, false);
        tree.addEdge(0, 1); tree.addEdge(0, 2); tree.addEdge(1, 3); tree.addEdge(1, 4);
        check("undirected tree: no cycle", !CycleDetection.hasCycle(tree));

        Graph tri = new Graph(3, false, false);
        tri.addEdge(0, 1); tri.addEdge(1, 2); tri.addEdge(2, 0);
        check("undirected triangle: cycle", CycleDetection.hasCycle(tri));

        Graph loop = new Graph(3, false, false);
        loop.addEdge(0, 1); loop.addEdge(2, 2);
        check("undirected self-loop: cycle", CycleDetection.hasCycle(loop));

        Graph parallel = new Graph(2, false, true);
        parallel.addEdge(0, 1, 3); parallel.addEdge(0, 1, 4);
        check("undirected parallel edges: cycle", CycleDetection.hasCycle(parallel));

        Graph single = new Graph(2, false, false);
        single.addEdge(0, 1);
        check("undirected single edge (parent edge is not a cycle)", !CycleDetection.hasCycle(single));
        check("empty graph: no cycle", !CycleDetection.hasCycle(new Graph(0, true, false)));
        check("undirected forest of two paths: no cycle",
                !CycleDetection.hasCycle(forestOfPaths()));
    }

    private static Graph forestOfPaths() {
        Graph g = new Graph(5, false, false);
        g.addEdge(0, 1); g.addEdge(1, 2); g.addEdge(3, 4);
        return g;
    }

    private static void mst() {
        section("MST: Kruskal (disjoint set) vs Prim (min-heap)");
        Graph g = weightedUndirected();
        List<Edge> kruskal = MST.kruskal(g);
        List<Edge> prim = MST.prim(g);
        MST.printMST("Kruskal MST", kruskal);
        MST.printMST("Prim MST", prim);
        check("Kruskal total weight == 14", MST.totalWeight(kruskal) == 14);
        check("Prim total weight == 14", MST.totalWeight(prim) == 14);
        check("Kruskal weight == Prim weight and both have V-1 = 5 edges",
                MST.totalWeight(kruskal) == MST.totalWeight(prim) && kruskal.size() == 5 && prim.size() == 5);
        check("MST result contains no cycle", !CycleDetection.hasCycle(asGraph(6, kruskal)) && !CycleDetection.hasCycle(asGraph(6, prim)));

        Graph forest = new Graph(5, false, true);
        forest.addEdge(0, 1, 2); forest.addEdge(1, 2, 3); forest.addEdge(0, 2, 9); forest.addEdge(3, 4, 1);
        check("disconnected graph gives a spanning forest (V - components = 3 edges), Kruskal == Prim",
                MST.kruskal(forest).size() == 3 && MST.prim(forest).size() == 3
                        && MST.totalWeight(MST.kruskal(forest)) == 6 && MST.totalWeight(MST.prim(forest)) == 6);

        Graph unweighted = new Graph(4, false, false);
        unweighted.addEdge(0, 1); unweighted.addEdge(1, 2); unweighted.addEdge(2, 3); unweighted.addEdge(3, 0);
        check("unweighted undirected cycle of 4 -> MST weight 3",
                MST.totalWeight(MST.kruskal(unweighted)) == 3 && MST.totalWeight(MST.prim(unweighted)) == 3);
        check("MST on a directed graph throws IllegalArgumentException",
                throwsEx(IllegalArgumentException.class, () -> MST.kruskal(new Graph(2, true, true))));
    }

    private static Graph asGraph(int n, List<Edge> edges) {
        Graph g = new Graph(n, false, true);
        for (Edge e : edges) g.addEdge(e.getFrom(), e.getTo(), e.getWeight());
        return g;
    }

    private static void dijkstra() {
        section("Dijkstra: distances, path reconstruction, stale entries, negative-weight guard");
        Graph g = weightedUndirected();
        Dijkstra.Result r = Dijkstra.shortestPaths(g, 0);
        r.print();
        check("distances from 0: [0, 4, 3, 6, 8, 14]",
                Arrays.equals(new long[] {r.getDistance(0), r.getDistance(1), r.getDistance(2), r.getDistance(3),
                        r.getDistance(4), r.getDistance(5)}, new long[] {0, 4, 3, 6, 8, 14}));
        check("path 0 -> 5 is [0, 2, 1, 3, 4, 5]", r.getPath(5).equals(Arrays.asList(0, 2, 1, 3, 4, 5)));
        check("path to the source is [0]", r.getPath(0).equals(Arrays.asList(0)));

        Graph stale = new Graph(3, true, true);
        stale.addEdge(0, 1, 10); stale.addEdge(0, 2, 1); stale.addEdge(2, 1, 1);
        Dijkstra.Result s = Dijkstra.shortestPaths(stale, 0);
        check("stale PQ entry (0->1 cost 10) is skipped: dist(1) == 2 via 0,2,1",
                s.getDistance(1) == 2 && s.getPath(1).equals(Arrays.asList(0, 2, 1)));

        Graph directed = new Graph(4, true, true);
        directed.addEdge(0, 1, 2); directed.addEdge(1, 2, 2);
        Dijkstra.Result d = Dijkstra.shortestPaths(directed, 0);
        check("directed edges are not traversed backwards / isolated vertex unreachable",
                d.getDistance(2) == 4 && !d.isReachable(3) && d.getPath(3).isEmpty()
                        && !Dijkstra.shortestPaths(directed, 2).isReachable(0));

        Graph unweighted = new Graph(4, false, false);
        unweighted.addEdge(0, 1); unweighted.addEdge(1, 2); unweighted.addEdge(0, 3); unweighted.addEdge(3, 2);
        check("unweighted graph: every edge costs 1 (dist 0 -> 2 == 2)",
                Dijkstra.shortestPaths(unweighted, 0).getDistance(2) == 2);

        Graph negative = new Graph(2, true, true);
        negative.addEdge(0, 1, -4);
        check("negative weight throws IllegalArgumentException",
                throwsEx(IllegalArgumentException.class, () -> Dijkstra.shortestPaths(negative, 0)));
        check("invalid source throws IllegalArgumentException",
                throwsEx(IllegalArgumentException.class, () -> Dijkstra.shortestPaths(g, 99)));
        Graph zero = new Graph(3, false, true);
        zero.addEdge(0, 1, 0); zero.addEdge(1, 2, 0);
        check("zero-weight edges are allowed", Dijkstra.shortestPaths(zero, 0).getDistance(2) == 0);
    }
}

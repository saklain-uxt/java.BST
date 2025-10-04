import java.util.ArrayList;
import java.util.List;

public class Main {

    static class Edge {
        int src;
        int dest;
        int wt;

        public Edge(int s, int d, int w) {
            this.src = s;
            this.dest = d;
            this.wt = w;
        }
    }

    public static void createGraph(ArrayList<Edge>[] graph) {
        for (int i = 0; i < graph.length; i++) {
            graph[i] = new ArrayList<>();
        }

        // Example graph (you can modify for testing)
        graph[0].add(new Edge(0, 1, 2));
        graph[0].add(new Edge(0, 2, 4));

        graph[1].add(new Edge(1, 2, -4)); // negative edge
        graph[2].add(new Edge(2, 3, 2));

        graph[3].add(new Edge(3, 4, 4));
        graph[4].add(new Edge(4, 1, -1));
    }

    public static void bellmanFord(ArrayList<Edge>[] graph, int src) {
        int V = graph.length;
        int[] dist = new int[V];
        int[] parent = new int[V];

        // Step 1: Initialize
        for (int i = 0; i < V; i++) {
            dist[i] = (i == src) ? 0 : Integer.MAX_VALUE;
            parent[i] = -1;
        }

        // Step 2: Relax edges V-1 times
        for (int i = 0; i < V - 1; i++) {
            for (int u = 0; u < V; u++) {
                for (Edge e : graph[u]) {
                    if (dist[u] != Integer.MAX_VALUE && dist[u] + e.wt < dist[e.dest]) {
                        dist[e.dest] = dist[u] + e.wt;
                        parent[e.dest] = u;
                    }
                }
            }
        }

        // Step 3: Check for negative cycle
        int cycleStart = -1;
        for (int u = 0; u < V; u++) {
            for (Edge e : graph[u]) {
                if (dist[u] != Integer.MAX_VALUE && dist[u] + e.wt < dist[e.dest]) {
                    cycleStart = e.dest;
                    parent[e.dest] = u;
                    break;
                }
            }
            if (cycleStart != -1) break;
        }

        if (cycleStart == -1) {
            // No negative cycle
            for (int i = 0; i < V; i++) {
                System.out.println("Distance from " + src + " to " + i + " = " + dist[i]);
            }
        } else {
            // Step 4: Extract cycle
            // Go back V times to ensure we are inside the cycle
            for (int i = 0; i < V; i++) {
                cycleStart = parent[cycleStart];
            }

            List<Integer> cycle = new ArrayList<>();
            int cur = cycleStart;
            do {
                cycle.add(cur);
                cur = parent[cur];
            } while (cur != cycleStart && cur != -1);
            cycle.add(cycleStart);

            System.out.println("Negative weight cycle detected:");
            for (int i = cycle.size() - 1; i >= 0; i--) {
                System.out.print(cycle.get(i) + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int V = 5;
        ArrayList<Edge>[] graph = new ArrayList[V];
        createGraph(graph);
        bellmanFord(graph, 0);
    }
}

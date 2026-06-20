import java.util.*;

public class DocuTrackCO4 {

    static final int V = 5;
    static final int INF = 9999;

    // Dijkstra Algorithm
    static void dijkstra(int graph[][], int src) {

        int dist[] = new int[V];
        boolean visited[] = new boolean[V];

        Arrays.fill(dist, INF);
        dist[src] = 0;

        for (int count = 0; count < V - 1; count++) {

            int u = -1;

            for (int i = 0; i < V; i++) {
                if (!visited[i] &&
                        (u == -1 || dist[i] < dist[u])) {
                    u = i;
                }
            }

            visited[u] = true;

            for (int v = 0; v < V; v++) {

                if (!visited[v]
                        && graph[u][v] != INF
                        && graph[u][v] != 0
                        && dist[u] + graph[u][v] < dist[v]) {

                    dist[v] = dist[u] + graph[u][v];
                }
            }
        }

        System.out.println("\nDocuTrack Document Retrieval Analysis (Dijkstra)");
        System.out.println("Shortest retrieval cost from DOC001 to all documents:");

        for (int i = 0; i < V; i++) {
            System.out.println("DOC00" + (i + 1) + " : " + dist[i]);
        }
    }

    // Bellman Ford Algorithm
    static void bellmanFord(int edges[][], int vertices) {

        int dist[] = new int[vertices];

        Arrays.fill(dist, INF);
        dist[0] = 0;

        for (int i = 1; i < vertices; i++) {

            for (int[] e : edges) {

                int u = e[0];
                int v = e[1];
                int w = e[2];

                if (dist[u] != INF &&
                        dist[u] + w < dist[v]) {

                    dist[v] = dist[u] + w;
                }
            }
        }

        System.out.println("\nWeighted Document Relationship Analysis (Bellman-Ford)");
        System.out.println("Minimum reference costs:");

        for (int i = 0; i < vertices; i++) {
            System.out.println("DOC00" + (i + 1) + " : " + dist[i]);
        }
    }

    // Floyd Warshall Algorithm
    static void floydWarshall(int graph[][]) {

        int dist[][] = new int[V][V];

        for (int i = 0; i < V; i++) {
            for (int j = 0; j < V; j++) {
                dist[i][j] = graph[i][j];
            }
        }

        for (int k = 0; k < V; k++) {

            for (int i = 0; i < V; i++) {

                for (int j = 0; j < V; j++) {

                    if (dist[i][k] != INF &&
                            dist[k][j] != INF &&
                            dist[i][k] + dist[k][j] < dist[i][j]) {

                        dist[i][j] =
                                dist[i][k] + dist[k][j];
                    }
                }
            }
        }

        System.out.println("\nAll Document Connectivity Analysis (Floyd-Warshall)");
        System.out.println("Shortest path matrix between all documents:");

        for (int i = 0; i < V; i++) {

            for (int j = 0; j < V; j++) {

                if (dist[i][j] == INF)
                    System.out.print("INF ");
                else
                    System.out.print(dist[i][j] + " ");
            }

            System.out.println();
        }
    }

    // Topological Sort
    static void topologicalSort() {

        int n = 6;

        ArrayList<Integer>[] adj =
                new ArrayList[n];

        for (int i = 0; i < n; i++) {
            adj[i] = new ArrayList<>();
        }

        // Workflow dependencies
        adj[5].add(2);
        adj[5].add(0);
        adj[4].add(0);
        adj[4].add(1);
        adj[2].add(3);
        adj[3].add(1);

        int indegree[] = new int[n];

        for (int i = 0; i < n; i++) {

            for (int x : adj[i]) {
                indegree[x]++;
            }
        }

        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i < n; i++) {

            if (indegree[i] == 0) {
                q.add(i);
            }
        }

        System.out.println("\nDocument Workflow Execution Order");
        System.out.print("Processing Sequence: ");

        while (!q.isEmpty()) {

            int u = q.poll();

            System.out.print("DOC00" + (u + 1) + " ");

            for (int x : adj[u]) {

                indegree[x]--;

                if (indegree[x] == 0) {
                    q.add(x);
                }
            }
        }

        System.out.println();
    }

    public static void main(String[] args) {

        int graph[][] = {
                {0, 4, 2, INF, INF},
                {4, 0, 1, 5, INF},
                {2, 1, 0, 8, 10},
                {INF, 5, 8, 0, 2},
                {INF, INF, 10, 2, 0}
        };

        int edges[][] = {
                {0, 1, 4},
                {0, 2, 2},
                {1, 2, 1},
                {1, 3, 5},
                {2, 3, 8},
                {3, 4, 2}
        };

        System.out.println("");
        System.out.println("DocuTrack : Shortest Path Optimization");
        System.out.println("");

        dijkstra(graph, 0);

        bellmanFord(edges, V);

        floydWarshall(graph);

        topologicalSort();
    }
}
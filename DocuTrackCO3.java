import java.util.*;

public class DocuTrackCO3 {

    private int V;
    private LinkedList<Integer>[] adj;

    DocuTrackCO3(int v) {
        V = v;
        adj = new LinkedList[V];

        for (int i = 0; i < V; i++)
            adj[i] = new LinkedList<>();
    }

    void addEdge(int v, int w) {
        adj[v].add(w);
    }

    void BFS(int start) {

        boolean visited[] = new boolean[V];

        Queue<Integer> queue =
                new LinkedList<>();

        visited[start] = true;
        queue.add(start);

        while (!queue.isEmpty()) {

            int node = queue.poll();

            System.out.print(
                    getDocName(node) + " ");

            for (int n : adj[node]) {

                if (!visited[n]) {

                    visited[n] = true;
                    queue.add(n);
                }
            }
        }
    }

    void DFSUtil(int v,
                 boolean visited[]) {

        visited[v] = true;

        System.out.print(
                getDocName(v) + " ");

        for (int n : adj[v]) {

            if (!visited[n])
                DFSUtil(n, visited);
        }
    }

    void DFS(int start) {

        boolean visited[] =
                new boolean[V];

        DFSUtil(start, visited);
    }

    boolean detectCycleUtil(int v,
                            boolean visited[],
                            boolean recStack[]) {

        visited[v] = true;
        recStack[v] = true;

        for (int n : adj[v]) {

            if (!visited[n] &&
                    detectCycleUtil(
                            n,
                            visited,
                            recStack))
                return true;

            else if (recStack[n]) {

                System.out.println(
                        "Cycle detected involving document: "
                                + getDocName(n));

                return true;
            }
        }

        recStack[v] = false;

        return false;
    }

    boolean detectCycle() {

        boolean visited[] =
                new boolean[V];

        boolean recStack[] =
                new boolean[V];

        for (int i = 0; i < V; i++) {

            if (detectCycleUtil(
                    i,
                    visited,
                    recStack))
                return true;
        }

        return false;
    }

    static String getDocName(int n) {

        String docs[] = {
                "DOC001",
                "DOC045",
                "DOC102",
                "DOC307",
                "DOC512",
                "DOC305"
        };

        return docs[n];
    }

    public static void main(String[] args) {

        DocuTrackCO3 graph =
                new DocuTrackCO3(6);

        graph.addEdge(0, 1);
        graph.addEdge(1, 2);
        graph.addEdge(2, 3);
        graph.addEdge(3, 4);

        // cycle
        graph.addEdge(5, 5);

        System.out.println(
                "BFS Traversal starting from DOC001:");

        graph.BFS(0);

        System.out.println();

        System.out.println(
                "DFS Traversal starting from DOC001:");

        graph.DFS(0);

        System.out.println();

        System.out.println(
                "\nChecking for cyclic references...\n");

        if (graph.detectCycle())
            System.out.println(
                    "Document reference cycle exists.");
        else
            System.out.println(
                    "No cycle found.");
    }
}
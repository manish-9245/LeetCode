
import java.util.*;

public class GraphAdjacencyList {

    // Adjacency List: Map<Node, List<Neighbors>>
    private Map<Integer, List<Integer>> adjList;
    private int V; // Number of vertices

    public GraphAdjacencyList(int V) {
        this.V = V;
        adjList = new HashMap<>();
        for (int i = 0; i < V; i++) {
            adjList.put(i, new ArrayList<>());
        }
    }

    // Add undirected edge
    public void addEdge(int src, int dest) {
        adjList.get(src).add(dest);
        adjList.get(dest).add(src); // For undirected
    }

    // Breadth First Search (Iterative using Queue)
    public void bfs(int startNode) {
        System.out.print("BFS starting from " + startNode + ": ");
        boolean[] visited = new boolean[V];
        Queue<Integer> queue = new LinkedList<>();

        visited[startNode] = true;
        queue.add(startNode);

        while (!queue.isEmpty()) {
            int node = queue.poll();
            System.out.print(node + " ");

            for (int neighbor : adjList.get(node)) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    queue.add(neighbor);
                }
            }
        }
        System.out.println();
    }

    // Depth First Search (Recursive)
    public void dfs(int startNode) {
        System.out.print("DFS starting from " + startNode + ": ");
        boolean[] visited = new boolean[V];
        dfsRecursive(startNode, visited);
        System.out.println();
    }

    private void dfsRecursive(int node, boolean[] visited) {
        visited[node] = true;
        System.out.print(node + " ");

        for (int neighbor : adjList.get(node)) {
            if (!visited[neighbor]) {
                dfsRecursive(neighbor, visited);
            }
        }
    }

    // Iterative DFS (Using Stack)
    public void dfsIterative(int startNode) {
        System.out.print("DFS Iterative starting from " + startNode + ": ");
        boolean[] visited = new boolean[V];
        Stack<Integer> stack = new Stack<>();

        stack.push(startNode);

        while (!stack.isEmpty()) {
            int node = stack.pop();

            if (!visited[node]) {
                visited[node] = true;
                System.out.print(node + " ");

                // Push neighbors in reverse order to visit them in correct order (if order matters)
                List<Integer> neighbors = adjList.get(node);
                for (int i = neighbors.size() - 1; i >= 0; i--) {
                    int neighbor = neighbors.get(i);
                    if (!visited[neighbor]) {
                        stack.push(neighbor);
                    }
                }
            }
        }
        System.out.println();
    }

    // Topological Sort (Kahn's Algorithm - BFS based)
    // Only for Directed Acyclic Graphs (DAG). Here we modify to create a directed graph on fly
    public void topologicalSort(int[][] edges, int numNodes) {
        int[] inDegree = new int[numNodes];
        Map<Integer, List<Integer>> directedAdj = new HashMap<>();
        for (int i = 0; i < numNodes; i++) {
            directedAdj.put(i, new ArrayList<>());
        }

        for (int[] edge : edges) {
            directedAdj.get(edge[0]).add(edge[1]);
            inDegree[edge[1]]++;
        }

        Queue<Integer> q = new LinkedList<>();
        for (int i = 0; i < numNodes; i++) {
            if (inDegree[i] == 0) {
                q.add(i);
            }
        }

        System.out.print("Topological Sort: ");
        while (!q.isEmpty()) {
            int node = q.poll();
            System.out.print(node + " ");

            for (int neighbor : directedAdj.get(node)) {
                inDegree[neighbor]--;
                if (inDegree[neighbor] == 0) {
                    q.add(neighbor);
                }
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int V = 5;
        GraphAdjacencyList graph = new GraphAdjacencyList(V);

        graph.addEdge(0, 1);
        graph.addEdge(0, 4);
        graph.addEdge(1, 2);
        graph.addEdge(1, 3);
        graph.addEdge(1, 4);
        graph.addEdge(2, 3);
        graph.addEdge(3, 4);

        /* 
           0 -- 1 -- 2
           |  / |  /
           | /  | /
           4 -- 3
         */
        graph.bfs(0);
        graph.dfs(0);
        graph.dfsIterative(0);

        System.out.println("\n-- Topological Sort Example (Directed) --");
        // Edges: 5 -> 0, 5 -> 2, 4 -> 0, 4 -> 1, 2 -> 3, 3 -> 1
        int[][] directedEdges = {{5, 0}, {5, 2}, {4, 0}, {4, 1}, {2, 3}, {3, 1}};
        graph.topologicalSort(directedEdges, 6);
    }
}

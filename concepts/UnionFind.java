
public class UnionFind {

    private int[] parent;
    private int[] rank;
    private int count; // Number of connected components

    // Initializes the Disjoint Set Union (DSU) structure.
    public UnionFind(int n) {
        parent = new int[n];
        rank = new int[n];
        count = n;
        for (int i = 0; i < n; i++) {
            parent[i] = i;
            rank[i] = 1;
        }
    }

    // Finds the representative (root) of the set containing element x with Path Compression.
    // Time Complexity: Nearly O(1) amortized, specifically O(α(N)).
    // where α is the inverse Ackermann function.
    public int find(int x) {
        if (parent[x] == x) {
            return x;
        }
        parent[x] = find(parent[x]); // Path compression
        return parent[x];
    }

    // Unites the sets containing elements x and y.
    // Time Complexity: Nearly O(1) amortized.
    public void union(int x, int y) {
        int rootX = find(x);
        int rootY = find(y);

        if (rootX != rootY) {
            if (rank[rootX] > rank[rootY]) {
                parent[rootY] = rootX;
            } else if (rank[rootX] < rank[rootY]) {
                parent[rootX] = rootY;
            } else {
                parent[rootY] = rootX;
                rank[rootX]++;
            }
            count--;
        }
    }

    // Returns the number of disconnected components.
    public int getCount() {
        return count;
    }

    // Returns if x and y are connected.
    public boolean connected(int x, int y) {
        return find(x) == find(y);
    }

    public static void main(String[] args) {
        UnionFind dsu = new UnionFind(5); // 5 elements: 0, 1, 2, 3, 4

        System.out.println("Initially 5 components: " + dsu.getCount());

        dsu.union(0, 1);
        System.out.println("Union(0, 1). Connected(0, 1)? " + dsu.connected(0, 1));
        System.out.println("Components: " + dsu.getCount());

        dsu.union(1, 2);
        // 0-1-2 are connected now
        System.out.println("Union(1, 2). Connected(0, 2)? " + dsu.connected(0, 2));

        dsu.union(3, 4);
        System.out.println("Union(3, 4). Connected(3, 4)? " + dsu.connected(3, 4));
        System.out.println("Connected(0, 3)? " + dsu.connected(0, 3));

        dsu.union(0, 4);
        System.out.println("Union(0, 4). Connected(0, 3)? " + dsu.connected(0, 3));
        System.out.println("Final components: " + dsu.getCount());
    }
}

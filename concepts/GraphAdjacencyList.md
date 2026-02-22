# Graph (Adjacency List)

A **Graph** consists of a set of vertices (nodes) and edges (connections).
We represent it mainly using:
1.  **Adjacency List** (Most Common in LeetCode) - Array of Lists or Map<Node, List<Node>>.
2.  **Adjacency Matrix** - 2D Grid (Good for dense graphs).

This implementation focuses on **Adjacency List**.

---

## 1. Visual Representation

```
      A(0)
     /   \
   B(1)--C(4)
   / \   /
 D(2)--E(3)
```

Adjacency List (Undirected):
```
0: [1, 4]
1: [0, 2, 3, 4]
2: [1, 3]
3: [1, 2, 4]
4: [0, 1, 3]
```

---

## 2. Core Traversals

### Breadth First Search (BFS) - Level Order
-   **Structure**: Uses a **Queue**.
-   **Algorithm**:
    1.  Push start node to Queue.
    2.  Mark start as visited.
    3.  While Queue not empty:
        -   Pop node.
        -   Visit all unvisited neighbors.
        -   Push neighbors to Queue & Mark visited.
-   **Usage**: Shortest Path in Unweighted Graph.

### Depth First Search (DFS) - Deep Dive
-   **Structure**: Uses **Recursion** or **Stack**.
-   **Algorithm**:
    1.  Visit current node.
    2.  Mark as visited.
    3.  Recursively enable DFS on all unvisited neighbors.
-   **Usage**: Detecting cycles, Path existence, Topological Sort.

---

## 3. Advanced Algorithms

### Topological Sort (Kahn's Algorithm)
Used for scheduling / dependency resolution (e.g., Build systems, Course Schedule).
-   **Step 1**: Calculate **Indegree** (incoming edges) for all nodes.
-   **Step 2**: Add all nodes with `Indegree == 0` to a Queue.
-   **Step 3**:
    -   Pop node from Queue.
    -   Add to result list.
    -   Reduce Indegree of all neighbors by 1.
    -   If neighbor's Indegree becomes 0, add to Queue.

---

## 4. Complexity Cheat Sheet

$V$ = Vertices, $E$ = Edges.

| Operation | Time Complexity | Space Complexity |
| :--- | :--- | :--- |
| **Add Edge** | $O(1)$ | $O(1)$ |
| **Remove Edge** | $O(E)$ (worst case list linear search) | $O(1)$ |
| **BFS** | $O(V + E)$ | $O(V)$ |
| **DFS** | $O(V + E)$ | $O(V)$ | (Recursion Stack) |
| **Space** | $O(V + E)$ | $O(V)$ | (Usually for Visited array + Stack/Queue) |

---

## 5. Common LeetCode Problems
-   **Number of Islands** (Grid DFS/BFS)
-   **Course Schedule** (Topological Sort / Cycle Detection)
-   **Word Ladder** (BFS Shortest Path)
-   **Clone Graph** (DFS + HashMap)

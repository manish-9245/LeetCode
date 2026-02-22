# Disjoint Set Union (Union-Find)

The **Disjoint Set Union (DSU)** or **Union-Find** data structure tracks a set of elements partitioned into a number of disjoint (non-overlapping) subsets.

It supports two useful operations:
1.  **Find:** Determine which subset a particular element is in. This can be used for determining if two elements are in the same subset.
2.  **Union:** Join two subsets into a single subset.

---

## 1. Visual Representation (Forest of Trees)

Each set in the DSU is represented by a tree where nodes point **up** to their parent. The root of each tree is the representative of the set.

**Initial State (5 elements)**
```
(0) (1) (2) (3) (4)
```

**Step 1: Union(0, 1)**
0 becomes child of 1 (or vice versa).
```
   1      (2) (3) (4)
   |
   0
```

**Step 2: Union(2, 3)**
2 becomes child of 3.
```
   1      3      (4)
   |      |
   0      2
```

**Step 3: Union(1, 4)**
Root of 1 (which is 1) becomes child of 4.
```
          4
         / \
        1   (3)
       /     |
      0      2
```
Now {0, 1, 4} are connected. {2, 3} are connected.

---

## 2. Optimizations: Path Compression & Union by Rank

To keep operations nearly constant time $O(1)$, we use two techniques:

### Path Compression (in `find`)
Make the found root the direct parent of the node, flattening the tree.

**Before Find(0):**
```
    4
    |
    1
    |
    0
```
**After Find(0):** (returns 4)
```
    4
   / \
  1   0
```

### Union by Rank (in `union`)
Always attach the smaller tree to the root of the larger tree. This keeps the tree height minimal ($\log N$).

---

## 3. Complexity Cheat Sheet

$N$ = number of elements.
$\alpha(N)$ = Inverse Ackermann function (nearly constant, $\le 4$ for all practical values).

| Operation | Time Complexity | Description |
| :--- | :--- | :--- |
| **Find** | $O(\alpha(N))$ | Practically $O(1)$ amortized |
| **Union** | $O(\alpha(N))$ | Practically $O(1)$ amortized |
| **Connected** | $O(\alpha(N))$ | Checks `find(x) == find(y)` |
| **Constructor**| $O(N)$ | Simple loop to init array |

---

## 4. Usage in LeetCode
Essential for:
-   **Graph Connectivity**: Finding connected components (e.g., Number of Islands II).
-   **Cycle Detection**: Checking if adding an edge creates a cycle in a graph (Redundant Connection).
-   **Minimum Spanning Tree**: Kruskal's Algorithm.
-   **Grouping**: Grouping synonymous sentences/emails.

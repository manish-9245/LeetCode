# Segment Tree

A **Segment Tree** is a tree data structure used for storing information about intervals or segments. It allows querying which of the stored segments contain a given point. It is naturally dynamic.

It is particularly powerful for problems involving:
1.  **Given an array `arr`**.
2.  **Range Queries**: Find Sum/Min/Max in range `[L, R]`.
3.  **Point Updates**: Change value at index `i`.

---

## 1. Visual Structure

Each node represents an interval `[Start, End]`.
-   **Leaf Node** = Single element `[i, i]`.
-   **Internal Node** = Merger of Left `[Start, Mid]` and Right `[Mid+1, End]` children.

**Example:** Array `[1, 3, 5, 7, 9, 11]` (Indices 0-5)

```
        [0-5] Sum=36
       /      \
   [0-2] 9    [3-5] 27
   /    \      /    \
 [0-1]  [2]  [3-4]  [5]
 /   \   5    /  \   11
[0] [1]     [3]  [4]
 1   3       7    9
```

---

## 2. Core Operations

### Build Tree
**Time Complexity:** $O(N)$
-   Recursively split array into halves until leaf nodes (single elements) are reached.
-   Merge results back up (e.g., Sum = Left.Sum + Right.Sum).

### Update Point (Change value at index `i`)
**Time Complexity:** $O(\log N)$
-   Find the leaf node corresponding to index `i`.
-   Update value.
-   Recalculate sums for all ancestors back up to the root.

### Range Query (Sum in `[i, j]`)
**Time Complexity:** $O(\log N)$
-   Start at Root covering `[0, N-1]`.
-   Check overlap with `[i, j]`:
    1.  **No Overlap**: Return 0 (Start > j or End < i).
    2.  **Total Overlap**: Node range is inside query range. Return Node Sum.
    3.  **Partial Overlap**: Return Query(Left) + Query(Right).

---

## 3. Complexity Cheat Sheet

$N$ = Size of array.

| Operation | Time Complexity | Space Complexity |
| :--- | :--- | :--- |
| **Build** | $O(N)$ | $O(N)$ (Tree Nodes ~ 4N) |
| **Update** | $O(\log N)$ | $O(\log N)$ (Recursion Stack) |
| **Query** | $O(\log N)$ | $O(\log N)$ (Recursion Stack) |

---

## 4. Usage in LeetCode
-   **Range Sum Query - Mutable** (Classic problem)
-   **Count of Range Sum** (Identify number of range sums in [lower, upper])
-   **The Skyline Problem** (Max in range, coordinate compression)

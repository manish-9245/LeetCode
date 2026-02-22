# Binary Search Tree (BST)

A **Binary Search Tree** is a binary tree with the property:
-   **Left Child** < **Parent**
-   **Right Child** > **Parent**
-   (Assuming distinct values, sometimes Left <= Parent, etc.)

---

## 1. Structure

```
       50
     /    \
   30     70
  /  \   /  \
 20  40 60  80
```

---

## 2. Core Operations

### Search / Insert
**Time Complexity:** $O(H)$ where $H$ is height.
-   **Balanced Tree:** $O(\log N)$
-   **Skewed Tree:** $O(N)$ (e.g., 1 -> 2 -> 3 -> 4)

Algorithm (Recursive):
1.  If node is null, not found (or insert here).
2.  If `target < node.val`, go Left.
3.  If `target > node.val`, go Right.
4.  Else found.

### Delete (Complex Case)
1.  **Leaf Node**: Just remove it.
2.  **One Child**: Replace node with its child.
3.  **Two Children**:
    -   Find **Inorder Successor** (Smallest node in Right Subtree).
    -   Copy successor's value to current node.
    -   Delete the successor node (which has 0 or 1 child).

---

## 3. Traversals (DFS & BFS)

### Depth First Search (DFS)
1.  **Inorder (Left -> Root -> Right)**:
    -   **Result:** `[20, 30, 40, 50, 60, 70, 80]`
    -   **Usage:** Returns values in sorted ascending order.
2.  **Preorder (Root -> Left -> Right)**:
    -   **Result:** `[50, 30, 20, 40, 70, 60, 80]`
    -   **Usage:** Copying a tree, serializing/flattening.
3.  **Postorder (Left -> Right -> Root)**:
    -   **Result:** `[20, 40, 30, 60, 80, 70, 50]`
    -   **Usage:** Deleting a tree (delete children first), evaluating expressions.

### Breadth First Search (BFS) / Level Order
1.  Use a **Queue**.
2.  Add Root.
3.  While Queue not empty:
    -   Pop node, print.
    -   Push Left Child.
    -   Push Right Child.
    -   **Result:** `[50, 30, 70, 20, 40, 60, 80]`

---

## 4. Complexity Cheat Sheet

| Operation | Average Case | Worst Case (Skewed) |
| :--- | :--- | :--- |
| **Search** | $O(\log N)$ | $O(N)$ |
| **Insert** | $O(\log N)$ | $O(N)$ |
| **Delete** | $O(\log N)$ | $O(N)$ |
| **Space**  | $O(N)$ | $O(N)$ |

*Note: Self-Balancing Trees (AVL, Red-Black) guarantee $O(\log N)$ worst case.*

---

## 5. Common LeetCode Problems
-   **Validate Binary Search Tree** (Check ranges)
-   **Lowest Common Ancestor of a BST** (Use BST property)
-   **Serialize and Deserialize BST** (Preorder usually best)
-   **Kth Smallest Element in a BST** (Inorder traversal)

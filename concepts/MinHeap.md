# Min Heap Data Structure

A **Min Heap** is a complete binary tree where the value of every node is less than or equal to the values of its children. This means the **minimum element is always at the root**.

---

## 1. Array Representation

A binary heap is typically implemented as an array. We use **1-based indexing** to make the math simpler.

**Tree Structure:**
```
      3
    /   \
   5     9
  / \   /
 12 15 10
```

**Array Storage:**
```
Index: [0,  1,  2,  3,  4,  5,  6 ]
Value: [-,  3,  5,  9, 12, 15, 10 ]
```

**Formulas for Index `i`:**
- **Parent**: `i / 2`
- **Left Child**: `2 * i`
- **Right Child**: `2 * i + 1`

---

## 2. Step-by-Step Operations

### Operation: Insert (Offer)
**Goal:** Add number `2` to the heap.

**Step 1: Add to end**  
First, we place the new element at the next available spot in the array (keeping the tree complete).
```
      3
    /   \
   5     9
  / \   / \
 12 15 10  2  <-- Inserted here (Index 7)
```
*Violation!* `2` is smaller than its parent `9`.

**Step 2: Bubble Up (Swap with Parent)**  
Compare `2` with parent `9`. Since `2 < 9`, swap them.
```
      3
    /   \
   5     2  <-- 2 Moved up (Index 3)
  / \   / \
 12 15 10  9
```
*Violation!* `2` is smaller than its parent `3`.

**Step 3: Bubble Up Again**  
Compare `2` with parent `3`. Since `2 < 3`, swap them.
```
      2  <-- 2 is now Root (Index 1)
    /   \
   5     3
  / \   / \
 12 15 10  9
```
*Property Retained.* `2` is less than `5` and `3`. Done.

---

### Operation: Extract Min (Poll)
**Goal:** Remove the minimum element (Root `2`).

**Step 1: Remove Root & Replace with Last**  
Take out `2`. Move the very last element of the heap (`9`) to the root position.
```
      9  <-- Moved from end to Root
    /   \
   5     3
  / \   / 
 12 15 10  
```
*Violation!* `9` is larger than its children `5` and `3`.

**Step 2: Heapify Down (Swap with Smallest Child)**  
Compare `9` with children `5` and `3`. The smallest child is `3`. Swap `9` and `3`.
```
      3
    /   \
   5     9  <-- Moved down
  / \   / 
 12 15 10
```
*Violation!* `9` is smaller than `10` (valid), but we need to check if it has children. Here `9` has child `10`. `9 < 10`, so no swap needed. Is it valid everywhere?
Wait, looking at previous step: `9` was swapped with `3`. Let's check `3`'s position.
Root is `3`. Left: `5`, Right: `9`. Correct.
Let's check `9` (at index 3). Left: `10`. `9 < 10`. Correct.

*Correction for clarity using a deeper example:*
Let's say we had `9` at root, children `5` and `4`. We swap `9` with `4`.
Now `9` is at child position. Checks continue until it's smaller than children or becomes a leaf.

---

## 3. Complexity Cheat Sheet

| Operation | Time | Description |
| :--- | :--- | :--- |
| **Peek** | $O(1)$ | Just read `arr[1]` |
| **Insert** | $O(\log N)$ | May traverse from leaf to root (Height) |
| **Poll** | $O(\log N)$ | May traverse from root to leaf (Height) |
| **Search** | $O(N)$ | Array is not sorted, must scan all |

## 4. Java Implementation Details

In `MinHeap.java`, we ignore index 0 to simplify calculations.

- `minHeapify(pos)`: The core logic for "Sinking Down" an element.
- `insert`: Appends to end, then loops to "Swim Up".
- `remove`: Special case. Replaces target with last, then might need to swim **UP** or sink **DOWN** depending on the value replaced.
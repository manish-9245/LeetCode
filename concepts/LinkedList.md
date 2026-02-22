# Linked List Data Structure

A **Linked List** is a linear data structure where elements are not stored at contiguous memory locations. The elements are linked using pointers.

---

## 1. Visual Representation

Each node contains:
1.  **Data** (val)
2.  **Pointer** (next) to the next node.

**Singly Linked List**:
```
  [1|*] -> [2|*] -> [3|*] -> [4|null]
   Head                       Tail
```

**Doubly Linked List**:
```
  [null|1|*] <-> [*|2|*] <-> [*|3|*] <-> [*|4|null]
```

---

## 2. Java Core Implementation

In LeetCode, `ListNode` is usually predefined:

```java
public class ListNode {
    int val;
    ListNode next;
    ListNode() {}
    ListNode(int val) { this.val = val; }
    ListNode(int val, ListNode next) { this.val = val; this.next = next; }
}
```

---

## 3. Operations & Patterns

### 1. Reversing a Linked List (Iteratively)
**Goal:** Reverse 1 -> 2 -> 3 -> null.

**Variables:**
- `prev` (starts null)
- `current` (starts head)
- `next` (temp)

**Step 1:**
- Save `next` = `current.next` (2).
- Reverse: `current.next` = `prev` (null).
- Advance: `prev` = `current` (1), `current` = `next` (2).

**Step 2:**
- Save `next` = `current.next` (3).
- Reverse: `current.next` = `prev` (1).
- Advance: `prev` = `current` (2), `current` = `next` (3).

**Result:** `3 -> 2 -> 1 -> null`.

### 2. Detecting a Cycle (Floyd's Cycle-Finding Algorithm)
**Goal:** Check if list has a loop.

Use two pointers:
- **Slow**: Moves 1 step.
- **Fast**: Moves 2 steps.

If there is a cycle, **Fast** will eventually catch up to **Slow** (they will meet). If **Fast** reaches `null`, there is no cycle.

---

## 4. Complexity Cheat Sheet

| Operation | Time Complexity | Space Complexity |
| :--- | :--- | :--- |
| **Access (Index)** | $O(N)$ | $O(1)$ |
| **Insert (Head)** | $O(1)$ | $O(1)$ |
| **Insert (Tail)** | $O(N)$ | $O(1)$ |
| **Delete (Value)** | $O(N)$ | $O(1)$ |
| **Delete (Known Node)**| $O(1)$ | $O(1)$ |
| **Search** | $O(N)$ | $O(1)$ |

---

## 5. Common Problems
-   **Reverse Linked List** (Iterative & Recursive)
-   **Merge Two Sorted Lists** (Two Pointers)
-   **Reorder List** (Find Middle + Reverse Second Half + Merge)
-   **Remove Nth Node From End of List** (Two Pointers)
-   **Linked List Cycle** (Floyd's Algorithm)
-   **Intersection of Two Linked Lists** (Difference in Length)

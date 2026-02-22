# Trie (Prefix Tree)

A **Trie** (pronounced "try" or "tree") is a tree-based data structure used for efficiently storing and retrieving keys in a dataset of strings. It is widely used for autocomplete and spellchecker systems.

---

## 1. Visual Representation

Each node represents a character. The root is empty. Paths from root to nodes represent prefixes or words.

**Example:** Storing "cat", "car", "dog"

```
      (root)
      /    \
     c      d
    / \      \
   a   (o)    o
  / \          \
 t*  r*         g*
```
- `*` marks the end of a word.
- To handle "cat", we traverse `root -> c -> a -> t`.
- To handle "car", we traverse `root -> c -> a -> r`.
- To handle "dog", we traverse `root -> d -> o -> g`.

---

## 2. Core Structure

```java
class TrieNode {
    TrieNode[] children = new TrieNode[26]; // for 'a'-'z'
    boolean isEnd = false; // true if this node marks end of a word
}
```

---

## 3. Step-by-Step Operations

### Operation: Insert ("apple")
**Goal:** Add "apple" to an empty Trie.

1.  **Start at Root**.
2.  **Char 'a'**: Root has no child for 'a'? Create it. Move to 'a'.
3.  **Char 'p'**: 'a' has no child for 'p'? Create it. Move to 'p'.
4.  **Char 'p'**: 'p' has no child for 'p'? Create it. Move to 'p'.
5.  **Char 'l'**: 'p' has no child for 'l'? Create it. Move to 'l'.
6.  **Char 'e'**: 'l' has no child for 'e'? Create it. Move to 'e'.
7.  **Mark End**: Set `isEnd = true` at the node for 'e'.

### Operation: Search ("app") -> Returns `false`
**Goal:** Check if "app" exists as a full word.

1.  **Start at Root**.
2.  **Char 'a'**: Exists? Yes. Move.
3.  **Char 'p'**: Exists? Yes. Move.
4.  **Char 'p'**: Exists? Yes. Move.
5.  **End of String**: Check current node's `isEnd`.
    - Is it `true`? No. (We only marked 'e' as end in "apple").
    - **Result:** `false`.

### Operation: StartsWith ("app") -> Returns `true`
**Goal:** Check if any word starts with "app".

1.  **Start at Root**.
2.  **Char 'a'**: Exists? Yes. Move.
3.  **Char 'p'**: Exists? Yes. Move.
4.  **Char 'p'**: Exists? Yes. Move.
5.  **End of String**: We successfully traversed "app".
    - **Result:** `true`.

---

## 4. Complexity Cheat Sheet

$m$ = length of the word/prefix being inserted or searched.

| Operation | Time Complexity | Space Complexity |
| :--- | :--- | :--- |
| **Insert** | $O(m)$ | $O(m)$ (worst case, new node for every char) |
| **Search** | $O(m)$ | $O(1)$ |
| **StartsWith**| $O(m)$ | $O(1)$ |

---

## 5. Usage in LeetCode
Common problems solved with Trie:
-   **Autocomplete / Search Suggestions**
-   **Word Search II** (Grid + Trie)
-   **Replace Words** (finding shortest prefix root)
-   **Maximum XOR of Two Numbers in an Array** (using Binary Trie)

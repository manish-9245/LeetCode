
import java.util.Arrays;

public class MinHeap {

    private int[] heap;
    private int size;
    private int capacity;

    private static final int FRONT = 1;

    public MinHeap(int capacity) {
        this.capacity = capacity;
        this.size = 0;
        this.heap = new int[this.capacity + 1];
        this.heap[0] = Integer.MIN_VALUE; // Sentinel value typically not used in calculation
    }

    // Returns the position of the parent of the node at pos
    private int parent(int pos) {
        return pos / 2;
    }

    // Returns the position of the left child of the node at pos
    private int leftChild(int pos) {
        return (2 * pos);
    }

    // Returns the position of the right child of the node at pos
    private int rightChild(int pos) {
        return (2 * pos) + 1;
    }

    // Returns true if the node is a leaf node
    private boolean isLeaf(int pos) {
        return pos > (size / 2) && pos <= size;
    }

    // Swaps two nodes of the heap
    private void swap(int fpos, int spos) {
        int tmp;
        tmp = heap[fpos];
        heap[fpos] = heap[spos];
        heap[spos] = tmp;
    }

    // Heapify function to maintain the heap property
    // Time Complexity: O(log N)
    private void minHeapify(int pos) {
        // If the node is a non-leaf node and greater than any of its children
        if (!isLeaf(pos)) {
            int left = leftChild(pos);
            int right = rightChild(pos);
            int smallest = pos;

            // Check if left child exists and is smaller than current
            if (left <= size && heap[left] < heap[smallest]) {
                smallest = left;
            }

            // Check if right child exists and is smaller than the current smallest
            if (right <= size && heap[right] < heap[smallest]) {
                smallest = right;
            }

            // If the smallest is not the current node, swap and recurse
            if (smallest != pos) {
                swap(pos, smallest);
                minHeapify(smallest);
            }
        }
    }

    // Inserts a new element into the heap
    // Time Complexity: O(log N)
    public void insert(int element) {
        if (size >= capacity) {
            System.out.println("Heap is full. Resizing...");
            heap = Arrays.copyOf(heap, capacity * 2 + 1);
            capacity = capacity * 2;
        }

        heap[++size] = element;
        int current = size;

        // Traverse up and fix violated property
        while (heap[current] < heap[parent(current)]) {
            swap(current, parent(current));
            current = parent(current);
        }
    }

    // Function to print the contents of the heap
    public void print() {
        for (int i = 1; i <= size / 2; i++) {
            System.out.print(" PARENT : " + heap[i] + " LEFT CHILD : " + heap[2 * i]
                    + " RIGHT CHILD :" + ((2 * i + 1 <= size) ? heap[2 * i + 1] : "null"));
            System.out.println();
        }
    }

    // Builds the min heap from an arbitrary array
    // Time Complexity: O(N)
    public void minHeap() {
        for (int pos = (size / 2); pos >= 1; pos--) {
            minHeapify(pos);
        }
    }

    // Removes and returns the minimum element from the heap
    // Time Complexity: O(log N)
    public int extractMin() {
        if (size == 0) {
            throw new IllegalStateException("Heap is empty");
        }

        int popped = heap[FRONT];
        heap[FRONT] = heap[size--];
        minHeapify(FRONT);
        return popped;
    }

    // Returns the minimum element without removing it
    // Time Complexity: O(1)
    public int peek() {
        if (size == 0) {
            throw new IllegalStateException("Heap is empty");
        }
        return heap[FRONT];
    }

    // Returns the current number of elements
    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void clear() {
        size = 0;
        // Optional: clear array to help GC if this were an object heap.
        // For int array, setting size to 0 and maybe filling with 0/default is enough,
        // but since we track size, just resetting size is effectively clearing it.
    }

    public boolean contains(int element) {
        for (int i = 1; i <= size; i++) {
            if (heap[i] == element) {
                return true;
            }
        }
        return false;
    }

    // Inserts the specified element into this priority queue.
    public boolean add(int element) {
        return offer(element);
    }

    // Removes a single instance of the specified element from this queue, if it is present.
    public boolean remove(int element) {
        for (int i = 1; i <= size; i++) {
            if (heap[i] == element) {
                // Replace with last element
                heap[i] = heap[size];
                size--;
                // Restore heap property
                minHeapify(i); // Sift down
                // We might also need to sift up if the swapped element is smaller than its new parent
                // However, standard remove often just re-heapifies.
                // A complete fix requires checking both directions or just rebuilding.
                // For simplicity/correctness in all cases:
                int current = i;
                // Sift up
                while (current > 1 && heap[current] < heap[parent(current)]) {
                    swap(current, parent(current));
                    current = parent(current);
                }
                // Sift down (minHeapify does this)
                minHeapify(current);
                return true;
            }
        }
        return false;
    }

    public int[] toArray() {
        // Return a copy of the valid elements (indices 1 to size)
        return Arrays.copyOfRange(heap, 1, size + 1);
    }

    // Inserts the specified element into this queue if it is possible to do so immediately
    // without violating capacity restrictions.
    public boolean offer(int element) {
        try {
            insert(element);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    // Retrieves and removes the head of this queue, or returns null if this queue is empty.
    public Integer poll() {
        if (size == 0) {
            return null;
        }
        return extractMin();
    }

    public static void main(String[] arg) {
        System.out.println("The Min Heap is ");
        MinHeap minHeap = new MinHeap(15);

        // existing insert usage
        minHeap.insert(5);
        minHeap.insert(3);
        minHeap.insert(17);
        minHeap.insert(10);
        minHeap.insert(84);
        minHeap.insert(19);
        minHeap.insert(6);
        minHeap.insert(22);
        minHeap.insert(9);

        minHeap.print();

        System.out.println("The Min val is " + minHeap.extractMin());

        // Demonstrating offer
        System.out.println("Offering 1: " + minHeap.offer(1));
        System.out.println("Peek min after offer(1): " + minHeap.peek());

        // Demonstrating poll
        System.out.println("Poll min: " + minHeap.poll());
        System.out.println("Peek min after poll: " + minHeap.peek());

        // Demonstrating add
        System.out.println("Adding 2: " + minHeap.add(2));

        // Demonstrating contains
        System.out.println("Contains 10? " + minHeap.contains(10));
        System.out.println("Contains 100? " + minHeap.contains(100));

        // Demonstrating remove
        System.out.println("Removing 10: " + minHeap.remove(10));
        System.out.println("Contains 10 after remove? " + minHeap.contains(10));

        // Demonstrating size and isEmpty
        System.out.println("Size: " + minHeap.size());
        System.out.println("Is Empty? " + minHeap.isEmpty());

        // Demonstrating toArray
        System.out.println("Array representation: " + Arrays.toString(minHeap.toArray()));

        // Demonstrating clear
        minHeap.clear();
        System.out.println("Cleared heap. Is Empty? " + minHeap.isEmpty());
        System.out.println("Poll from empty heap: " + minHeap.poll());
    }
}


public class SegmentTree {

    // A segment tree node
    // Represents an interval [start, end] from input array.
    class Node {

        int start, end;
        Node left, right;
        int sum;

        public Node(int start, int end) {
            this.start = start;
            this.end = end;
            this.left = null;
            this.right = null;
            this.sum = 0;
        }
    }

    private Node root;

    // Build the segment tree from an array
    public SegmentTree(int[] nums) {
        if (nums.length > 0) {
            this.root = buildTree(nums, 0, nums.length - 1);
        }
    }

    private Node buildTree(int[] nums, int start, int end) {
        Node node = new Node(start, end);
        if (start == end) {
            node.sum = nums[start];
        } else {
            int mid = start + (end - start) / 2;
            node.left = buildTree(nums, start, mid);
            node.right = buildTree(nums, mid + 1, end);
            node.sum = node.left.sum + node.right.sum;
        }
        return node;
    }

    // Update the value at index `i` to `val`
    public void update(int i, int val) {
        update(root, i, val);
    }

    private void update(Node node, int i, int val) {
        if (node.start == node.end) {
            node.sum = val;
            return;
        }

        int mid = node.start + (node.end - node.start) / 2;
        if (i <= mid) {
            update(node.left, i, val);
        } else {
            update(node.right, i, val);
        }
        node.sum = node.left.sum + node.right.sum;
    }

    // Return the sum of range [i, j]
    public int sumRange(int i, int j) {
        return sumRange(root, i, j);
    }

    private int sumRange(Node node, int start, int end) {
        // If range matches exactly
        if (node.start == start && node.end == end) {
            return node.sum;
        }

        int mid = node.start + (node.end - node.start) / 2;
        if (end <= mid) {
            // Entire query is in left child
            return sumRange(node.left, start, end);
        } else if (start > mid) {
            // Entire query is in right child
            return sumRange(node.right, start, end);
        } else {
            // Query spans both children
            return sumRange(node.left, start, mid) + sumRange(node.right, mid + 1, end);
        }
    }

    public static void main(String[] args) {
        int[] nums = {1, 3, 5, 7, 9, 11};
        // Index:      0, 1, 2, 3, 4, 5
        // Sums: 
        // [0-5]: 36
        // [0-2]: 9
        // [3-5]: 27

        SegmentTree st = new SegmentTree(nums);
        System.out.println("Sum of range [0, 2]: " + st.sumRange(0, 2)); // 9
        System.out.println("Sum of range [2, 5]: " + st.sumRange(2, 5)); // 32 (5+7+9+11)

        st.update(1, 10); // change 3 to 10
        System.out.println("After update(1, 10), Sum of range [0, 2]: " + st.sumRange(0, 2)); // 1 + 10 + 5 = 16
    }
}

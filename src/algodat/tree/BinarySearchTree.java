package algodat.tree;

import java.util.Comparator;
import java.util.NoSuchElementException;

/**
 * Generic binary search tree of distinct values (a value that compares equal to an existing one is ignored).
 * Left subtree &lt; node &lt; right subtree. Operations are O(h): O(log n) when balanced, O(n) when degenerate.
 *
 * <p>Use {@link #BinarySearchTree()} for {@link Comparable} elements (Integer, String, your own class that
 * implements {@code Comparable}) or {@link #BinarySearchTree(Comparator)} for any other ordering.</p>
 *
 * @param <T> element type
 */
public class BinarySearchTree<T> extends BinaryTree<T> {
    private final Comparator<? super T> cmp;
    private boolean removed;

    /** Natural ordering; elements must implement {@link Comparable} (otherwise {@code ClassCastException}). */
    @SuppressWarnings("unchecked")
    public BinarySearchTree() {
        this((a, b) -> ((Comparable<Object>) a).compareTo(b));
    }

    /** Custom ordering. */
    public BinarySearchTree(Comparator<? super T> comparator) {
        if (comparator == null) throw new IllegalArgumentException("comparator must not be null");
        this.cmp = comparator;
    }

    /** Inserts {@code value}; a duplicate (compare == 0) is ignored. */
    @Override
    public void insert(T value) {
        if (root == null) {
            cmp.compare(value, value);   // fail fast on null / non-comparable values
            root = new TreeNode<>(value);
            size++;
            return;
        }
        TreeNode<T> cur = root;
        while (true) {
            int c = cmp.compare(value, cur.getData());
            if (c == 0) return;
            if (c < 0) {
                if (cur.getLeft() == null) { cur.setLeft(new TreeNode<>(value)); size++; return; }
                cur = cur.getLeft();
            } else {
                if (cur.getRight() == null) { cur.setRight(new TreeNode<>(value)); size++; return; }
                cur = cur.getRight();
            }
        }
    }

    public boolean search(T value) {
        TreeNode<T> cur = root;
        while (cur != null) {
            int c = cmp.compare(value, cur.getData());
            if (c == 0) return true;
            cur = c < 0 ? cur.getLeft() : cur.getRight();
        }
        return false;
    }

    public T findMin() {
        if (root == null) throw new NoSuchElementException("Tree is empty");
        return min(root).getData();
    }

    public T findMax() {
        if (root == null) throw new NoSuchElementException("Tree is empty");
        TreeNode<T> cur = root;
        while (cur.getRight() != null) cur = cur.getRight();
        return cur.getData();
    }

    private static <E> TreeNode<E> min(TreeNode<E> n) {
        while (n.getLeft() != null) n = n.getLeft();
        return n;
    }

    /**
     * Deletes {@code value}: a leaf is unlinked, a node with one child is replaced by that child, and a node with
     * two children takes the value of its in-order successor (minimum of the right subtree).
     *
     * @return {@code true} if the value was present
     */
    public boolean delete(T value) {
        removed = false;
        root = delete(root, value);
        if (removed) size--;
        return removed;
    }

    private TreeNode<T> delete(TreeNode<T> node, T value) {
        if (node == null) return null;
        int c = cmp.compare(value, node.getData());
        if (c < 0) {
            node.setLeft(delete(node.getLeft(), value));
        } else if (c > 0) {
            node.setRight(delete(node.getRight(), value));
        } else {
            removed = true;
            if (node.getLeft() == null) return node.getRight();   // leaf or only right child
            if (node.getRight() == null) return node.getLeft();   // only left child
            TreeNode<T> successor = min(node.getRight());         // two children
            node.setData(successor.getData());
            removed = false;
            node.setRight(delete(node.getRight(), successor.getData()));
            removed = true;
        }
        return node;
    }
}

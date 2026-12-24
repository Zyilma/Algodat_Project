package algodat.tree;

import algodat.queue.LinkedQueue;
import java.util.ArrayList;
import java.util.List;

public class BinaryTree<T> {
    protected TreeNode<T> root;
    protected int size;

    public TreeNode<T> getRoot() { return root; }
    public int size() { return size; }
    public boolean isEmpty() { return size == 0; }

    public void insert(T value) {
        TreeNode<T> node = new TreeNode<>(value);
        size++;
        if (root == null) {
            root = node;
            return;
        }
        LinkedQueue<TreeNode<T>> queue = new LinkedQueue<>();
        queue.enqueue(root);
        while (true) {
            TreeNode<T> cur = queue.dequeue();
            if (cur.getLeft() == null) { cur.setLeft(node); return; }
            queue.enqueue(cur.getLeft());
            if (cur.getRight() == null) { cur.setRight(node); return; }
            queue.enqueue(cur.getRight());
        }
    }

    public int height() {
        return height(root);
    }

    private static int height(TreeNode<?> n) {
        return n == null ? -1 : 1 + Math.max(height(n.getLeft()), height(n.getRight()));
    }

    public List<T> preorder() {
        List<T> out = new ArrayList<>();
        pre(root, out);
        return out;
    }

    private static <E> void pre(TreeNode<E> n, List<E> out) {
        if (n == null) return;
        out.add(n.getData());
        pre(n.getLeft(), out);
        pre(n.getRight(), out);
    }

    public List<T> inorder() {
        List<T> out = new ArrayList<>();
        in(root, out);
        return out;
    }

    private static <E> void in(TreeNode<E> n, List<E> out) {
        if (n == null) return;
        in(n.getLeft(), out);
        out.add(n.getData());
        in(n.getRight(), out);
    }

    public List<T> postorder() {
        List<T> out = new ArrayList<>();
        post(root, out);
        return out;
    }

    private static <E> void post(TreeNode<E> n, List<E> out) {
        if (n == null) return;
        post(n.getLeft(), out);
        post(n.getRight(), out);
        out.add(n.getData());
    }

    public List<T> levelOrder() {
        List<T> out = new ArrayList<>();
        if (root == null) return out;
        LinkedQueue<TreeNode<T>> queue = new LinkedQueue<>();
        queue.enqueue(root);
        while (!queue.isEmpty()) {
            TreeNode<T> cur = queue.dequeue();
            out.add(cur.getData());
            if (cur.getLeft() != null) queue.enqueue(cur.getLeft());
            if (cur.getRight() != null) queue.enqueue(cur.getRight());
        }
        return out;
    }
}

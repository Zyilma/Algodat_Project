package algodat.tree;

/** Node of a binary tree holding a value of any type {@code T}. */
public class TreeNode<T> {
    private T data;
    private TreeNode<T> left;
    private TreeNode<T> right;

    public TreeNode(T data) {
        this.data = data;
    }

    public T getData() { return data; }
    public void setData(T data) { this.data = data; }
    public TreeNode<T> getLeft() { return left; }
    public void setLeft(TreeNode<T> left) { this.left = left; }
    public TreeNode<T> getRight() { return right; }
    public void setRight(TreeNode<T> right) { this.right = right; }

    public boolean isLeaf() { return left == null && right == null; }

    @Override
    public String toString() { return String.valueOf(data); }
}

package algodat.tree;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.NoSuchElementException;

/**
 * Generic binary heap stored in a dynamic array (children of {@code i} are {@code 2i+1} and {@code 2i+2}).
 * Configurable as a min-heap or a max-heap, with natural ordering or a custom {@link Comparator}.
 * {@code insert}/{@code extractRoot} are O(log n), {@code peek} is O(1) and {@link #buildHeap(Collection)} is O(n).
 *
 * @param <T> element type
 */
public class HeapTree<T> {
    /** Heap ordering. */
    public enum Type { MIN, MAX }

    private static final int INITIAL_CAPACITY = 8;

    private final Type type;
    private final Comparator<? super T> cmp;
    private Object[] data = new Object[INITIAL_CAPACITY];
    private int size;

    /** Natural ordering; elements must implement {@link Comparable}. */
    @SuppressWarnings("unchecked")
    public HeapTree(Type type) {
        this(type, (a, b) -> ((Comparable<Object>) a).compareTo(b));
    }

    /** Custom ordering: with {@link Type#MIN} the smallest per {@code comparator} is the root, with MAX the largest. */
    public HeapTree(Type type, Comparator<? super T> comparator) {
        if (type == null || comparator == null) throw new IllegalArgumentException("type and comparator must not be null");
        this.type = type;
        this.cmp = comparator;
    }

    public Type getType() { return type; }
    public int size() { return size; }
    public boolean isEmpty() { return size == 0; }

    @SuppressWarnings("unchecked")
    private T at(int i) { return (T) data[i]; }

    /** @return {@code true} if {@code a} must sit above {@code b} */
    private boolean above(T a, T b) {
        int c = cmp.compare(a, b);
        return type == Type.MIN ? c < 0 : c > 0;
    }

    public void insert(T value) {
        if (size == 0) cmp.compare(value, value);   // fail fast on null / non-comparable values
        if (size == data.length) data = Arrays.copyOf(data, data.length * 2);
        data[size] = value;
        siftUp(size);
        size++;
    }

    public T peek() {
        if (size == 0) throw new NoSuchElementException("Heap is empty");
        return at(0);
    }

    /** Removes and returns the min (MIN heap) or max (MAX heap). */
    public T extractRoot() {
        if (size == 0) throw new NoSuchElementException("Heap is empty");
        T root = at(0);
        data[0] = data[--size];
        data[size] = null;
        if (size > 0) siftDown(0);
        return root;
    }

    /** Replaces the contents with {@code values} using Floyd's bottom-up construction in O(n). */
    public void buildHeap(Collection<? extends T> values) {
        data = Arrays.copyOf(values.toArray(), Math.max(values.size(), INITIAL_CAPACITY));
        size = values.size();
        for (int i = size / 2 - 1; i >= 0; i--) siftDown(i);
    }

    /** Same as {@link #buildHeap(Collection)} for an array. */
    public void buildHeap(T[] values) {
        buildHeap(Arrays.asList(values));
    }

    private void siftUp(int i) {
        while (i > 0) {
            int parent = (i - 1) / 2;
            if (!above(at(i), at(parent))) break;
            swap(i, parent);
            i = parent;
        }
    }

    private void siftDown(int i) {
        while (true) {
            int left = 2 * i + 1;
            int right = left + 1;
            int best = i;
            if (left < size && above(at(left), at(best))) best = left;
            if (right < size && above(at(right), at(best))) best = right;
            if (best == i) return;
            swap(i, best);
            i = best;
        }
    }

    private void swap(int i, int j) {
        Object t = data[i];
        data[i] = data[j];
        data[j] = t;
    }

    /** Copy of the live part of the backing array, in array (level) order. */
    public List<T> toList() {
        return levelOrder();
    }

    public List<T> preorder() {
        List<T> out = new ArrayList<>();
        pre(0, out);
        return out;
    }

    private void pre(int i, List<T> out) {
        if (i >= size) return;
        out.add(at(i));
        pre(2 * i + 1, out);
        pre(2 * i + 2, out);
    }

    public List<T> inorder() {
        List<T> out = new ArrayList<>();
        in(0, out);
        return out;
    }

    private void in(int i, List<T> out) {
        if (i >= size) return;
        in(2 * i + 1, out);
        out.add(at(i));
        in(2 * i + 2, out);
    }

    public List<T> postorder() {
        List<T> out = new ArrayList<>();
        post(0, out);
        return out;
    }

    private void post(int i, List<T> out) {
        if (i >= size) return;
        post(2 * i + 1, out);
        post(2 * i + 2, out);
        out.add(at(i));
    }

    /** Level order is simply the array order. */
    public List<T> levelOrder() {
        List<T> out = new ArrayList<>(size);
        for (int i = 0; i < size; i++) out.add(at(i));
        return out;
    }
}

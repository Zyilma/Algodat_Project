package algodat.linkedlist;

import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * Abstract ADT for singly-linked lists ({@link SinglyLinkedList} and
 * {@link CircularSinglyLinkedList}).
 *
 * <p>Head, tail and length are exposed through getters/setters so that algorithms in other
 * packages (see {@code algodat.sorting}) can relink nodes without touching internals.
 * Callers that use {@link #setHead(Node)} / {@link #setTail(Node)} are responsible for keeping
 * the list consistent (including {@code tail.next == head} for circular lists).</p>
 */
public abstract class LinkedList<T> implements Iterable<T> {
    protected Node<T> head;
    protected Node<T> tail;
    protected int length;

    public Node<T> getHead() { return head; }
    public void setHead(Node<T> head) { this.head = head; }
    public Node<T> getTail() { return tail; }
    public void setTail(Node<T> tail) { this.tail = tail; }
    public int getLength() { return length; }
    public boolean isEmpty() { return length == 0; }

    /** @return {@code true} if {@code tail.next} points back to {@code head}. */
    public abstract boolean isCircular();

    public abstract void addFirst(T value);
    public abstract void addLast(T value);
    /** Inserts at {@code index} (0..length). */
    public abstract void insert(int index, T value);
    public abstract T get(int index);
    /** Replaces the value at {@code index} and returns the old one. */
    public abstract T set(int index, T value);
    /** Removes and returns the element at {@code index}. */
    public abstract T remove(int index);
    public abstract T removeFirst();
    public abstract T removeLast();
    /** @return index of the first element equal to {@code value}, or -1. */
    public abstract int indexOf(T value);
    public abstract void clear();
    public abstract void printList();

    public boolean contains(T value) {
        return indexOf(value) >= 0;
    }

    protected void checkIndex(int index) {
        if (index < 0 || index >= length) {
            throw new IndexOutOfBoundsException("Index " + index + ", length " + length);
        }
    }

    protected void checkInsertIndex(int index) {
        if (index < 0 || index > length) {
            throw new IndexOutOfBoundsException("Index " + index + ", length " + length);
        }
    }

    /** Iterates exactly {@code length} nodes, so it is safe for circular lists too. */
    @Override
    public Iterator<T> iterator() {
        return new Iterator<>() {
            private Node<T> cur = head;
            private int remaining = length;

            @Override
            public boolean hasNext() { return remaining > 0; }

            @Override
            public T next() {
                if (remaining == 0) throw new NoSuchElementException();
                T value = cur.getData();
                cur = cur.getNext();
                remaining--;
                return value;
            }
        };
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        boolean first = true;
        for (T value : this) {
            if (!first) sb.append(", ");
            sb.append(value);
            first = false;
        }
        return sb.append("]").toString();
    }
}

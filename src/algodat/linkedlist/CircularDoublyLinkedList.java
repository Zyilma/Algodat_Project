package algodat.linkedlist;

import java.util.NoSuchElementException;

/**
 * Circular doubly linked list. Invariants maintained by every constructor and operation
 * (when non-empty): {@code tail.next == head} and {@code head.prev == tail}.
 *
 * <p>Interior {@code insert}/{@code remove}/{@code get}/{@code set} are inherited: they only touch
 * non-end nodes (or delegate to the overridden head/tail operations).</p>
 */
public class CircularDoublyLinkedList<T> extends DoublyLinkedList<T> {

    public CircularDoublyLinkedList() {
        super();
    }

    public CircularDoublyLinkedList(Iterable<? extends T> items) {
        super();
        for (T item : items) append(item);
    }

    @Override
    public boolean isCircular() { return true; }

    @Override
    public void addFirst(T value) {
        DoubleNode<T> node = new DoubleNode<>(value);
        if (head == null) {
            head = tail = node;
        } else {
            node.setNext(head);
            node.setPrev(tail);
            head.setPrev(node);
            tail.setNext(node);
            head = node;
        }
        link();
        length++;
    }

    @Override
    public void addLast(T value) {
        append(value);
    }

    private void append(T value) {
        DoubleNode<T> node = new DoubleNode<>(value);
        if (head == null) {
            head = tail = node;
        } else {
            node.setPrev(tail);
            node.setNext(head);
            tail.setNext(node);
            head.setPrev(node);
            tail = node;
        }
        link();
        length++;
    }

    @Override
    public T removeFirst() {
        if (head == null) throw new NoSuchElementException("List is empty");
        T value = head.getData();
        if (length == 1) {
            head = tail = null;
        } else {
            head = head.getNext();
            link();
        }
        length--;
        return value;
    }

    @Override
    public T removeLast() {
        if (head == null) throw new NoSuchElementException("List is empty");
        T value = tail.getData();
        if (length == 1) {
            head = tail = null;
        } else {
            tail = tail.getPrev();
            link();
        }
        length--;
        return value;
    }

    /** Re-establishes {@code tail.next == head} and {@code head.prev == tail}. */
    private void link() {
        tail.setNext(head);
        head.setPrev(tail);
    }
}

package algodat.queue;

import algodat.linkedlist.DoublyLinkedList;
import java.util.NoSuchElementException;

/** Unbounded queue over a {@link DoublyLinkedList}; every operation is O(1). */
public class DoublyLinkedQueue<T> implements Queue<T> {
    private final DoublyLinkedList<T> list = new DoublyLinkedList<>();

    @Override
    public void enqueue(T value) { list.addLast(value); }

    @Override
    public T dequeue() {
        if (list.isEmpty()) throw new NoSuchElementException("Queue is empty");
        return list.removeFirst();
    }

    @Override
    public T peek() {
        if (list.isEmpty()) throw new NoSuchElementException("Queue is empty");
        return list.get(0);
    }

    @Override
    public boolean isEmpty() { return list.isEmpty(); }

    @Override
    public int size() { return list.getLength(); }
}

package algodat.queue;

import algodat.linkedlist.SinglyLinkedList;
import java.util.NoSuchElementException;

public class LinkedQueue<T> implements Queue<T> {
    private final SinglyLinkedList<T> list = new SinglyLinkedList<>();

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

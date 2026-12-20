package algodat.stack;

import algodat.linkedlist.SinglyLinkedList;
import java.util.EmptyStackException;

/** Unbounded stack composed over a {@link SinglyLinkedList}; the top is the list head, so every operation is O(1). */
public class LinkedStack<T> implements Stack<T> {
    private final SinglyLinkedList<T> list = new SinglyLinkedList<>();

    @Override
    public void push(T value) { list.addFirst(value); }

    @Override
    public T pop() {
        if (list.isEmpty()) throw new EmptyStackException();
        return list.removeFirst();
    }

    @Override
    public T peek() {
        if (list.isEmpty()) throw new EmptyStackException();
        return list.get(0);
    }

    @Override
    public boolean isEmpty() { return list.isEmpty(); }

    @Override
    public int size() { return list.getLength(); }
}

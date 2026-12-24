package algodat.stack;

import algodat.linkedlist.SinglyLinkedList;
import java.util.EmptyStackException;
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

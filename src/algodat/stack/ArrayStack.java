package algodat.stack;

import java.util.EmptyStackException;

public class ArrayStack<T> implements Stack<T> {
    private final Object[] data;
    private int top = -1;

    public ArrayStack(int capacity) {
        if (capacity <= 0) throw new IllegalArgumentException("capacity must be > 0");
        data = new Object[capacity];
    }

    @Override
    public void push(T value) {
        if (isFull()) throw new IllegalStateException("Stack penuh!");
        data[++top] = value;
    }

    @Override
    @SuppressWarnings("unchecked")
    public T pop() {
        if (isEmpty()) throw new EmptyStackException();
        T value = (T) data[top];
        data[top--] = null;
        return value;
    }

    @Override
    @SuppressWarnings("unchecked")
    public T peek() {
        if (isEmpty()) throw new EmptyStackException();
        return (T) data[top];
    }

    @Override
    public boolean isEmpty() { return top == -1; }

    public boolean isFull() { return top == data.length - 1; }

    @Override
    public int size() { return top + 1; }
}

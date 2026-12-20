package algodat.queue;

import java.util.NoSuchElementException;

/** Fixed-capacity circular array queue (the repository's original design, now generic). All operations O(1). */
public class CircularArrayQueue<T> implements Queue<T> {
    private final Object[] data;
    private int front = 0;
    private int rear = -1;
    private int count = 0;

    public CircularArrayQueue(int capacity) {
        if (capacity <= 0) throw new IllegalArgumentException("capacity must be > 0");
        data = new Object[capacity];
    }

    /** @throws IllegalStateException when the queue is full */
    @Override
    public void enqueue(T value) {
        if (isFull()) throw new IllegalStateException("Queue full! Can't enqueue " + value);
        rear = (rear + 1) % data.length;
        data[rear] = value;
        count++;
    }

    @Override
    @SuppressWarnings("unchecked")
    public T dequeue() {
        if (isEmpty()) throw new NoSuchElementException("Queue empty! Can't dequeue");
        T value = (T) data[front];
        data[front] = null;
        front = (front + 1) % data.length;
        count--;
        return value;
    }

    @Override
    @SuppressWarnings("unchecked")
    public T peek() {
        if (isEmpty()) throw new NoSuchElementException("Queue empty!");
        return (T) data[front];
    }

    @Override
    public boolean isEmpty() { return count == 0; }

    public boolean isFull() { return count == data.length; }

    @Override
    public int size() { return count; }

    public int capacity() { return data.length; }

    /** Prints {@code Queue (front -> back): a b c (count/capacity)}. */
    public void print() {
        System.out.print("Queue (front -> back): ");
        if (isEmpty()) {
            System.out.println("empty");
            return;
        }
        for (int i = 0; i < count; i++) {
            System.out.print(data[(front + i) % data.length] + " ");
        }
        System.out.println("(" + count + "/" + data.length + ")");
    }
}

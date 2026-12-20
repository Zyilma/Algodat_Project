package algodat.queue;

import java.util.NoSuchElementException;

/**
 * Priority queue kept as a linked list sorted by priority (lower number = higher priority).
 * Equal priorities are served first-in first-out. {@code enqueue} is O(n), {@code dequeue}/{@code peek} O(1).
 */
public class PriorityQueue<T> implements Queue<T> {
    private PriorityNode<T> head;
    private int size;

    /** Enqueues with the default priority 0. */
    @Override
    public void enqueue(T value) {
        enqueue(value, 0);
    }

    public void enqueue(T value, int priority) {
        PriorityNode<T> node = new PriorityNode<>(value, priority);
        if (head == null || priority < head.getPriority()) {
            node.setNext(head);
            head = node;
        } else {
            PriorityNode<T> cur = head;
            while (cur.getNext() != null && cur.getNext().getPriority() <= priority) {
                cur = cur.getNext();
            }
            node.setNext(cur.getNext());
            cur.setNext(node);
        }
        size++;
    }

    @Override
    public T dequeue() {
        if (head == null) throw new NoSuchElementException("Queue is empty");
        T value = head.getData();
        head = head.getNext();
        size--;
        return value;
    }

    @Override
    public T peek() {
        if (head == null) throw new NoSuchElementException("Queue is empty");
        return head.getData();
    }

    @Override
    public boolean isEmpty() { return size == 0; }

    @Override
    public int size() { return size; }

    public void print() {
        StringBuilder sb = new StringBuilder("PriorityQueue (next -> last): ");
        if (head == null) sb.append("empty");
        for (PriorityNode<T> cur = head; cur != null; cur = cur.getNext()) {
            sb.append(cur).append(cur.getNext() != null ? ", " : "");
        }
        System.out.println(sb);
    }
}

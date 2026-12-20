package algodat.queue;

/** Node of a {@link PriorityQueue}: a value, its priority (lower number = served first) and a next link. */
public class PriorityNode<T> {
    private final T data;
    private final int priority;
    private PriorityNode<T> next;

    public PriorityNode(T data, int priority) {
        this.data = data;
        this.priority = priority;
    }

    public T getData() { return data; }
    public int getPriority() { return priority; }
    public PriorityNode<T> getNext() { return next; }
    public void setNext(PriorityNode<T> next) { this.next = next; }

    @Override
    public String toString() {
        return data + "(p" + priority + ")";
    }
}

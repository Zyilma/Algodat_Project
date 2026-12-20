package algodat.queue;

/** FIFO queue ADT. {@code dequeue}/{@code peek} throw {@link java.util.NoSuchElementException} when empty. */
public interface Queue<T> {
    void enqueue(T value);
    T dequeue();
    T peek();
    boolean isEmpty();
    int size();
}

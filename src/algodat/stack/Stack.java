package algodat.stack;

/** LIFO stack ADT. Implementations throw {@link java.util.EmptyStackException} on pop/peek when empty. */
public interface Stack<T> {
    void push(T value);
    T pop();
    T peek();
    boolean isEmpty();
    int size();
}

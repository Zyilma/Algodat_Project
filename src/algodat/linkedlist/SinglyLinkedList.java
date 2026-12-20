package algodat.linkedlist;

import java.util.NoSuchElementException;
import java.util.Objects;

/** Null-terminated singly linked list with head and tail pointers. */
public class SinglyLinkedList<T> extends LinkedList<T> {

    public SinglyLinkedList() {
    }

    public SinglyLinkedList(Iterable<? extends T> items) {
        for (T item : items) append(item);
    }

    @Override
    public boolean isCircular() { return false; }

    /** O(1). */
    @Override
    public void addFirst(T value) {
        Node<T> node = new Node<>(value, head);
        head = node;
        if (tail == null) tail = node;
        length++;
    }

    /** O(1) thanks to the tail pointer. */
    @Override
    public void addLast(T value) {
        append(value);
    }

    private void append(T value) {
        Node<T> node = new Node<>(value);
        if (head == null) {
            head = tail = node;
        } else {
            tail.setNext(node);
            tail = node;
        }
        length++;
    }

    @Override
    public void insert(int index, T value) {
        checkInsertIndex(index);
        if (index == 0) { addFirst(value); return; }
        if (index == length) { addLast(value); return; }
        Node<T> prev = nodeAt(index - 1);
        prev.setNext(new Node<>(value, prev.getNext()));
        length++;
    }

    protected Node<T> nodeAt(int index) {
        Node<T> cur = head;
        for (int i = 0; i < index; i++) cur = cur.getNext();
        return cur;
    }

    @Override
    public T get(int index) {
        checkIndex(index);
        return nodeAt(index).getData();
    }

    @Override
    public T set(int index, T value) {
        checkIndex(index);
        Node<T> node = nodeAt(index);
        T old = node.getData();
        node.setData(value);
        return old;
    }

    @Override
    public T remove(int index) {
        checkIndex(index);
        if (index == 0) return removeFirst();
        Node<T> prev = nodeAt(index - 1);
        Node<T> target = prev.getNext();
        prev.setNext(target.getNext());
        if (target == tail) tail = prev;
        length--;
        return target.getData();
    }

    @Override
    public T removeFirst() {
        if (head == null) throw new NoSuchElementException("List is empty");
        Node<T> old = head;
        head = old.getNext();
        if (head == null) tail = null;
        old.setNext(null);
        length--;
        return old.getData();
    }

    /** O(n): a singly linked list must walk to the node before the tail. */
    @Override
    public T removeLast() {
        if (head == null) throw new NoSuchElementException("List is empty");
        if (length == 1) return removeFirst();
        Node<T> prev = nodeAt(length - 2);
        T value = tail.getData();
        prev.setNext(null);
        tail = prev;
        length--;
        return value;
    }

    @Override
    public int indexOf(T value) {
        int i = 0;
        for (Node<T> cur = head; cur != null; cur = cur.getNext(), i++) {
            if (Objects.equals(cur.getData(), value)) return i;
        }
        return -1;
    }

    @Override
    public void clear() {
        head = tail = null;
        length = 0;
    }

    @Override
    public void printList() {
        if (head == null) { System.out.println("(empty list)"); return; }
        StringBuilder sb = new StringBuilder();
        for (Node<T> cur = head; cur != null; cur = cur.getNext()) {
            sb.append(cur.getData()).append(" -> ");
        }
        System.out.println(sb.append("null"));
    }
}

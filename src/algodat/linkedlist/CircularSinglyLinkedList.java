package algodat.linkedlist;

import java.util.NoSuchElementException;
import java.util.Objects;

/**
 * Circular singly linked list. Invariant maintained by every constructor and operation:
 * {@code tail.next == head} whenever the list is non-empty.
 */
public class CircularSinglyLinkedList<T> extends LinkedList<T> {

    public CircularSinglyLinkedList() {
    }

    public CircularSinglyLinkedList(Iterable<? extends T> items) {
        for (T item : items) append(item);
    }

    @Override
    public boolean isCircular() { return true; }

    @Override
    public void addFirst(T value) {
        Node<T> node = new Node<>(value);
        if (head == null) {
            head = tail = node;
            node.setNext(node);
        } else {
            node.setNext(head);
            head = node;
            tail.setNext(head);
        }
        length++;
    }

    @Override
    public void addLast(T value) {
        append(value);
    }

    private void append(T value) {
        Node<T> node = new Node<>(value);
        if (head == null) {
            head = tail = node;
            node.setNext(node);
        } else {
            node.setNext(head);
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
        if (index == length - 1) return removeLast();
        Node<T> prev = nodeAt(index - 1);
        Node<T> target = prev.getNext();
        prev.setNext(target.getNext());
        length--;
        return target.getData();
    }

    @Override
    public T removeFirst() {
        if (head == null) throw new NoSuchElementException("List is empty");
        T value = head.getData();
        if (length == 1) {
            head = tail = null;
        } else {
            head = head.getNext();
            tail.setNext(head);
        }
        length--;
        return value;
    }

    @Override
    public T removeLast() {
        if (head == null) throw new NoSuchElementException("List is empty");
        T value = tail.getData();
        if (length == 1) {
            head = tail = null;
        } else {
            Node<T> prev = nodeAt(length - 2);
            prev.setNext(head);
            tail = prev;
        }
        length--;
        return value;
    }

    @Override
    public int indexOf(T value) {
        if (head == null) return -1;
        Node<T> cur = head;
        int i = 0;
        do {
            if (Objects.equals(cur.getData(), value)) return i;
            cur = cur.getNext();
            i++;
        } while (cur != head);
        return -1;
    }

    @Override
    public void clear() {
        head = tail = null;
        length = 0;
    }

    @Override
    public void printList() {
        if (head == null) { System.out.println("(empty circular list)"); return; }
        StringBuilder sb = new StringBuilder();
        Node<T> cur = head;
        do {
            sb.append(cur.getData()).append(" -> ");
            cur = cur.getNext();
        } while (cur != head);
        System.out.println(sb.append("(back to ").append(head.getData()).append(")"));
    }
}

package algodat.linkedlist;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

public class DoublyLinkedList<T> implements Iterable<T> {
    protected DoubleNode<T> head;
    protected DoubleNode<T> tail;
    protected int length;

    public DoublyLinkedList() {
    }

    public DoublyLinkedList(Iterable<? extends T> items) {
        for (T item : items) append(item);
    }

    public DoubleNode<T> getHead() { return head; }
    public void setHead(DoubleNode<T> head) { this.head = head; }
    public DoubleNode<T> getTail() { return tail; }
    public void setTail(DoubleNode<T> tail) { this.tail = tail; }
    public int getLength() { return length; }
    public boolean isEmpty() { return length == 0; }
    public boolean isCircular() { return false; }

    public void addFirst(T value) {
        DoubleNode<T> node = new DoubleNode<>(value);
        if (head == null) {
            head = tail = node;
        } else {
            node.setNext(head);
            head.setPrev(node);
            head = node;
        }
        length++;
    }

    public void addLast(T value) {
        append(value);
    }

    private void append(T value) {
        DoubleNode<T> node = new DoubleNode<>(value);
        if (head == null) {
            head = tail = node;
        } else {
            node.setPrev(tail);
            tail.setNext(node);
            tail = node;
        }
        length++;
    }

    public void insert(int index, T value) {
        if (index < 0 || index > length) {
            throw new IndexOutOfBoundsException("Index " + index + ", length " + length);
        }
        if (index == 0) { addFirst(value); return; }
        if (index == length) { addLast(value); return; }
        DoubleNode<T> next = nodeAt(index);
        DoubleNode<T> prev = next.getPrev();
        DoubleNode<T> node = new DoubleNode<>(value);
        node.setPrev(prev);
        node.setNext(next);
        prev.setNext(node);
        next.setPrev(node);
        length++;
    }

    protected DoubleNode<T> nodeAt(int index) {
        DoubleNode<T> cur;
        if (index < length / 2) {
            cur = head;
            for (int i = 0; i < index; i++) cur = cur.getNext();
        } else {
            cur = tail;
            for (int i = length - 1; i > index; i--) cur = cur.getPrev();
        }
        return cur;
    }

    protected void checkIndex(int index) {
        if (index < 0 || index >= length) {
            throw new IndexOutOfBoundsException("Index " + index + ", length " + length);
        }
    }

    public T get(int index) {
        checkIndex(index);
        return nodeAt(index).getData();
    }

    public T set(int index, T value) {
        checkIndex(index);
        DoubleNode<T> node = nodeAt(index);
        T old = node.getData();
        node.setData(value);
        return old;
    }

    public T remove(int index) {
        checkIndex(index);
        if (index == 0) return removeFirst();
        if (index == length - 1) return removeLast();
        DoubleNode<T> node = nodeAt(index);
        node.getPrev().setNext(node.getNext());
        node.getNext().setPrev(node.getPrev());
        length--;
        return node.getData();
    }

    public T removeFirst() {
        if (head == null) throw new NoSuchElementException("List is empty");
        T value = head.getData();
        if (length == 1) {
            head = tail = null;
        } else {
            head = head.getNext();
            head.setPrev(null);
        }
        length--;
        return value;
    }

    public T removeLast() {
        if (head == null) throw new NoSuchElementException("List is empty");
        T value = tail.getData();
        if (length == 1) {
            head = tail = null;
        } else {
            tail = tail.getPrev();
            tail.setNext(null);
        }
        length--;
        return value;
    }

    public int indexOf(T value) {
        DoubleNode<T> cur = head;
        for (int i = 0; i < length; i++, cur = cur.getNext()) {
            if (Objects.equals(cur.getData(), value)) return i;
        }
        return -1;
    }

    public boolean contains(T value) {
        return indexOf(value) >= 0;
    }

    public void clear() {
        head = tail = null;
        length = 0;
    }

    public void printList() {
        System.out.println(render(false));
    }

    public void printReverse() {
        System.out.println(render(true));
    }

    private String render(boolean reverse) {
        if (length == 0) return isCircular() ? "(empty circular list)" : "(empty list)";
        StringBuilder sb = new StringBuilder();
        if (!isCircular()) sb.append("null <-> ");
        DoubleNode<T> cur = reverse ? tail : head;
        for (int i = 0; i < length; i++) {
            sb.append(cur.getData()).append(" <-> ");
            cur = reverse ? cur.getPrev() : cur.getNext();
        }
        if (isCircular()) {
            sb.append("(back to ").append(reverse ? tail.getData() : head.getData()).append(")");
        } else {
            sb.append("null");
        }
        return sb.toString();
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<>() {
            private DoubleNode<T> cur = head;
            private int remaining = length;

            @Override
            public boolean hasNext() { return remaining > 0; }

            @Override
            public T next() {
                if (remaining == 0) throw new NoSuchElementException();
                T value = cur.getData();
                cur = cur.getNext();
                remaining--;
                return value;
            }
        };
    }

    @Override
    public String toString() {
        return collect(false);
    }

    public String toReverseString() {
        return collect(true);
    }

    private String collect(boolean reverse) {
        StringBuilder sb = new StringBuilder("[");
        DoubleNode<T> cur = reverse ? tail : head;
        for (int i = 0; i < length; i++) {
            if (i > 0) sb.append(", ");
            sb.append(cur.getData());
            cur = reverse ? cur.getPrev() : cur.getNext();
        }
        return sb.append("]").toString();
    }
}

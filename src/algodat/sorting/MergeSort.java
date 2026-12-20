package algodat.sorting;

import algodat.linkedlist.LinkedList;
import algodat.linkedlist.Node;
import java.util.Comparator;

/** Top-down merge sort on nodes (slow/fast split). Stable, O(n log n) time, O(log n) stack, no node copying. */
public final class MergeSort {
    private MergeSort() {
    }

    public static <T extends Comparable<? super T>> void sort(LinkedList<T> list) {
        sort(list, Comparator.naturalOrder());
    }

    public static <T> void sort(LinkedList<T> list, Comparator<? super T> cmp) {
        if (list.getLength() < 2) return;
        ListSupport.attach(list, mergeSort(ListSupport.detach(list), cmp));
    }

    private static <T> Node<T> mergeSort(Node<T> head, Comparator<? super T> cmp) {
        if (head == null || head.getNext() == null) return head;
        Node<T> slow = head;
        Node<T> fast = head.getNext();
        while (fast != null && fast.getNext() != null) {
            slow = slow.getNext();
            fast = fast.getNext().getNext();
        }
        Node<T> second = slow.getNext();
        slow.setNext(null);
        return merge(mergeSort(head, cmp), mergeSort(second, cmp), cmp);
    }

    private static <T> Node<T> merge(Node<T> a, Node<T> b, Comparator<? super T> cmp) {
        Node<T> dummy = new Node<>(null);
        Node<T> tail = dummy;
        while (a != null && b != null) {
            if (cmp.compare(a.getData(), b.getData()) <= 0) {
                tail.setNext(a);
                a = a.getNext();
            } else {
                tail.setNext(b);
                b = b.getNext();
            }
            tail = tail.getNext();
        }
        tail.setNext(a != null ? a : b);
        return dummy.getNext();
    }
}

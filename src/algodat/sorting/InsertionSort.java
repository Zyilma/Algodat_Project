package algodat.sorting;

import algodat.linkedlist.LinkedList;
import algodat.linkedlist.Node;
import java.util.Comparator;

/**
 * Insertion sort into a growing sorted chain. Stable, O(1) extra space. Each node is inserted by scanning from the
 * head of the sorted chain, so the best case O(n) occurs for input in <em>descending</em> order (every node becomes the
 * new head); ascending input is a worst case O(n^2) on a singly linked list.
 */
public final class InsertionSort {
    private InsertionSort() {
    }

    public static <T extends Comparable<? super T>> void sort(LinkedList<T> list) {
        sort(list, Comparator.naturalOrder());
    }

    public static <T> void sort(LinkedList<T> list, Comparator<? super T> cmp) {
        if (list.getLength() < 2) return;
        Node<T> remaining = ListSupport.detach(list);
        Node<T> sorted = null;
        while (remaining != null) {
            Node<T> node = remaining;
            remaining = remaining.getNext();
            node.setNext(null);
            if (sorted == null || cmp.compare(node.getData(), sorted.getData()) < 0) {
                node.setNext(sorted);
                sorted = node;
            } else {
                Node<T> cur = sorted;
                while (cur.getNext() != null
                        && cmp.compare(cur.getNext().getData(), node.getData()) <= 0) {
                    cur = cur.getNext();
                }
                node.setNext(cur.getNext());
                cur.setNext(node);
            }
        }
        ListSupport.attach(list, sorted);
    }
}

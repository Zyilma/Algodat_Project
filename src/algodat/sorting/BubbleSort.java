package algodat.sorting;

import algodat.linkedlist.LinkedList;
import algodat.linkedlist.Node;
import java.util.Comparator;

/** Bubble sort by relinking adjacent nodes. Stable, O(n^2) time, O(1) extra space. */
public final class BubbleSort {
    private BubbleSort() {
    }

    public static <T extends Comparable<? super T>> void sort(LinkedList<T> list) {
        sort(list, Comparator.naturalOrder());
    }

    public static <T> void sort(LinkedList<T> list, Comparator<? super T> cmp) {
        if (list.getLength() < 2) return;
        Node<T> dummy = new Node<>(null);
        dummy.setNext(ListSupport.detach(list));
        Node<T> lastSorted = null;
        boolean swapped;
        do {
            swapped = false;
            Node<T> prev = dummy;
            Node<T> cur = dummy.getNext();
            while (cur.getNext() != lastSorted) {
                Node<T> nxt = cur.getNext();
                if (cmp.compare(cur.getData(), nxt.getData()) > 0) {
                    cur.setNext(nxt.getNext());
                    nxt.setNext(cur);
                    prev.setNext(nxt);
                    prev = nxt;
                    swapped = true;
                } else {
                    prev = cur;
                    cur = nxt;
                }
            }
            lastSorted = cur;
        } while (swapped);
        ListSupport.attach(list, dummy.getNext());
    }
}

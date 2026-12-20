package algodat.sorting;

import algodat.linkedlist.LinkedList;
import algodat.linkedlist.Node;
import java.util.Comparator;

/** Selection sort: repeatedly unlinks the first minimum and appends it. Stable, O(n^2), O(1) space. */
public final class SelectionSort {
    private SelectionSort() {
    }

    public static <T extends Comparable<? super T>> void sort(LinkedList<T> list) {
        sort(list, Comparator.naturalOrder());
    }

    public static <T> void sort(LinkedList<T> list, Comparator<? super T> cmp) {
        if (list.getLength() < 2) return;
        Node<T> remaining = ListSupport.detach(list);
        Node<T> sortedHead = null;
        Node<T> sortedTail = null;
        while (remaining != null) {
            Node<T> minPrev = null;
            Node<T> min = remaining;
            Node<T> prev = remaining;
            for (Node<T> cur = remaining.getNext(); cur != null; prev = cur, cur = cur.getNext()) {
                if (cmp.compare(cur.getData(), min.getData()) < 0) {
                    min = cur;
                    minPrev = prev;
                }
            }
            if (minPrev == null) remaining = min.getNext();
            else minPrev.setNext(min.getNext());
            min.setNext(null);
            if (sortedHead == null) sortedHead = min;
            else sortedTail.setNext(min);
            sortedTail = min;
        }
        ListSupport.attach(list, sortedHead);
    }
}

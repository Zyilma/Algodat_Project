package algodat.sorting;

import algodat.linkedlist.LinkedList;
import algodat.linkedlist.Node;
import java.util.Comparator;

/**
 * Quick sort on nodes using a middle-node pivot and three-way partitioning (less / equal / greater),
 * so duplicates never cause endless recursion. Average O(n log n), worst case O(n^2); stable.
 */
public final class QuickSort {
    private QuickSort() {
    }

    public static <T extends Comparable<? super T>> void sort(LinkedList<T> list) {
        sort(list, Comparator.naturalOrder());
    }

    public static <T> void sort(LinkedList<T> list, Comparator<? super T> cmp) {
        if (list.getLength() < 2) return;
        ListSupport.attach(list, quick(ListSupport.detach(list), cmp));
    }

    private static <T> Node<T> quick(Node<T> head, Comparator<? super T> cmp) {
        if (head == null || head.getNext() == null) return head;
        T pivot = middle(head).getData();

        Node<T> lessHead = null, lessTail = null;
        Node<T> eqHead = null, eqTail = null;
        Node<T> grHead = null, grTail = null;

        for (Node<T> cur = head; cur != null; ) {
            Node<T> next = cur.getNext();
            cur.setNext(null);
            int c = cmp.compare(cur.getData(), pivot);
            if (c < 0) {
                if (lessHead == null) lessHead = cur; else lessTail.setNext(cur);
                lessTail = cur;
            } else if (c == 0) {
                if (eqHead == null) eqHead = cur; else eqTail.setNext(cur);
                eqTail = cur;
            } else {
                if (grHead == null) grHead = cur; else grTail.setNext(cur);
                grTail = cur;
            }
            cur = next;
        }
        lessHead = quick(lessHead, cmp);
        grHead = quick(grHead, cmp);
        return concat(concat(lessHead, eqHead), grHead);
    }

    private static <T> Node<T> middle(Node<T> head) {
        Node<T> slow = head;
        Node<T> fast = head.getNext();
        while (fast != null && fast.getNext() != null) {
            slow = slow.getNext();
            fast = fast.getNext().getNext();
        }
        return slow;
    }

    private static <T> Node<T> concat(Node<T> a, Node<T> b) {
        if (a == null) return b;
        Node<T> t = a;
        while (t.getNext() != null) t = t.getNext();
        t.setNext(b);
        return a;
    }
}

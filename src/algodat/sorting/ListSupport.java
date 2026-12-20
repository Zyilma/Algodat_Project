package algodat.sorting;

import algodat.linkedlist.LinkedList;
import algodat.linkedlist.Node;

/** Package-private helpers that let the sorts relink nodes of circular and non-circular lists alike. */
final class ListSupport {
    private ListSupport() {
    }

    /** Breaks the circle (if any) and returns a null-terminated chain starting at the head. */
    static <T> Node<T> detach(LinkedList<T> list) {
        if (list.getTail() != null) list.getTail().setNext(null);
        return list.getHead();
    }

    /** Installs {@code newHead} via setHead/setTail, recomputes the tail and restores circularity. */
    static <T> void attach(LinkedList<T> list, Node<T> newHead) {
        list.setHead(newHead);
        if (newHead == null) {
            list.setTail(null);
            return;
        }
        Node<T> last = newHead;
        while (last.getNext() != null) last = last.getNext();
        list.setTail(last);
        if (list.isCircular()) last.setNext(newHead);
    }
}

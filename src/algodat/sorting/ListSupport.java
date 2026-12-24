package algodat.sorting;

import algodat.linkedlist.LinkedList;
import algodat.linkedlist.Node;

final class ListSupport {
    private ListSupport() {
    }

    static <T> Node<T> detach(LinkedList<T> list) {
        if (list.getTail() != null) list.getTail().setNext(null);
        return list.getHead();
    }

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

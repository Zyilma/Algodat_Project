<table>
<tr>
<td><a href="../README.md">Overview</a></td>
<td><a href="LINKED_LIST.md">Linked Lists</a></td>
<td>[ Sorting ]</td>
<td><a href="STACK.md">Stack</a></td>
<td><a href="QUEUE.md">Queue</a></td>
<td><a href="TREE.md">Tree</a></td>
<td><a href="GRAPH.md">Graph</a></td>
<td><a href="TECHNICAL_REPORT.md">Report</a></td>
</tr>
</table>

---

# Sorting (`algodat.sorting`)

Package `algodat.sorting`: five sorting algorithms that reorder a linked list **by relinking nodes** (no values are copied), plus the two original array-based sorts for `Book` and `Parcel`.

## Overview

| Class | Role | Key Algorithm / Data Structure |
|---|---|---|
| `BubbleSort` | Stable list sort | Swap adjacent out-of-order nodes; stop after a pass with no swap |
| `SelectionSort` | Stable list sort | Unlink the first minimum, append it to the sorted chain |
| `InsertionSort` | Stable list sort | Insert each node into a growing sorted chain |
| `MergeSort` | Stable list sort | Split with slow/fast pointers, sort halves, merge |
| `QuickSort` | Stable list sort | Middle-node pivot, three-way partition (less / equal / greater) |
| `BookSorter` | Original `Book[]` sort | Array merge sort with a trace |
| `ParcelSorter` | Original `Parcel[]` sort | Array quick sort with a trace (not stable) |

All five list sorts take any `LinkedList<T>`. They detach the circle (if there is one), relink the nodes, then call `setHead`/`setTail` and restore `tail.next == head` for circular lists. The `length` never changes.

## API Reference

Every list sort class (`BubbleSort`, `SelectionSort`, `InsertionSort`, `MergeSort`, `QuickSort`) is final with a private constructor and exposes the same two static methods:

- `static <T extends Comparable<? super T>> void sort(LinkedList<T> list)` — Sort ascending by natural order
- `static <T> void sort(LinkedList<T> list, Comparator<? super T> cmp)` — Sort by a custom comparator, e.g. `Comparator.reverseOrder()`

Lists with fewer than two elements are returned unchanged.

- `BookSorter` — `void mergeSort(Book[] books, int left, int right)`; Sort a range by call number, printing each merge step
- `BookSorter` — `String callNumbers(Book[] books, int from, int to)`; Space-separated call numbers of a range
- `ParcelSorter` — `void quickSort(Parcel[] parcels, int low, int high)`; Sort a range by postal code, printing each pivot step
- `ParcelSorter` — `String postalCodes(Parcel[] parcels, int from, int to)`; Space-separated postal codes of a range

## Time & Space Complexity

| Algorithm | Best | Average | Worst | Extra space | Notes |
|---|---|---|---|---|---|
| `BubbleSort` | O(n) | O(n²) | O(n²) | O(1) | Best case: already sorted (one pass, no swap) |
| `SelectionSort` | O(n²) | O(n²) | O(n²) | O(1) | Always scans the remaining chain |
| `InsertionSort` | O(n) | O(n²) | O(n²) | O(1) | Best case is **descending** input (each node becomes the new head); ascending input is the worst case on a singly linked list |
| `MergeSort` | O(n log n) | O(n log n) | O(n log n) | O(log n) | Recursion depth only; no auxiliary array |
| `QuickSort` | O(n log n) | O(n log n) | O(n²) | O(log n) average, O(n) worst | Three-way partition makes all-equal input O(n) |

## Java Usage Example

```java
import algodat.linkedlist.CircularSinglyLinkedList;
import algodat.linkedlist.SinglyLinkedList;
import algodat.sorting.MergeSort;
import algodat.sorting.QuickSort;
import java.util.Comparator;
import java.util.List;

public class Example {
    public static void main(String[] args) {
        SinglyLinkedList<Integer> list = new SinglyLinkedList<>(List.of(5, 3, 8, 1, 9, 2));
        MergeSort.sort(list);
        System.out.println(list);                  // [1, 2, 3, 5, 8, 9]

        MergeSort.sort(list, Comparator.reverseOrder());
        System.out.println(list);                  // [9, 8, 5, 3, 2, 1]

        CircularSinglyLinkedList<String> ring = new CircularSinglyLinkedList<>(List.of("pear", "apple", "fig"));
        QuickSort.sort(ring);
        ring.printList();                          // apple -> fig -> pear -> (back to apple)
        System.out.println(ring.getTail().getNext() == ring.getHead());  // true
    }
}
```

## Run the Demo

```bash
java -cp out test.SortingDemo
```

---

[← Prev: Linked List](LINKED_LIST.md) | [Home](../README.md) | [Next: Stack →](STACK.md)

<table>
<tr>
<td><a href="../README.md">Overview</a></td>
<td>[ Linked Lists ]</td>
<td><a href="SORTING.md">Sorting</a></td>
<td><a href="STACK.md">Stack</a></td>
<td><a href="QUEUE.md">Queue</a></td>
<td><a href="TREE.md">Tree</a></td>
<td><a href="GRAPH.md">Graph</a></td>
<td><a href="TECHNICAL_REPORT.md">Report</a></td>
</tr>
</table>

---

# Linked Lists (`algodat.linkedlist`)

Package `algodat.linkedlist`: four generic linked lists plus the node classes and the abstract `LinkedList` ADT that the singly linked variants share.

## Overview

| Class | Role | Key Algorithm / Data Structure |
|---|---|---|
| `Node<T>` | Singly linked node | `data` + `next` |
| `DoubleNode<T>` | Doubly linked node | `data` + `next` + `prev` |
| `LinkedList<T>` (abstract) | ADT shared by the singly linked lists | `head`, `tail`, `length`; defines the CRUD contract; `Iterable<T>` |
| `SinglyLinkedList<T>` | Linear singly linked list | Tail pointer gives O(1) `addLast` |
| `CircularSinglyLinkedList<T>` | Circular singly linked list | Invariant `tail.next == head`; `do-while` traversal |
| `DoublyLinkedList<T>` | Linear doubly linked list | O(1) at both ends; indexed access from the nearer end, O(n/2) |
| `CircularDoublyLinkedList<T>` | Circular doubly linked list | Invariants `tail.next == head` and `head.prev == tail` |

`DoublyLinkedList` deliberately does not extend `LinkedList` because its nodes are a different type (`DoubleNode`). Because of that, the [sorting](SORTING.md) classes accept the two singly linked variants but not the doubly linked ones.

## API Reference

### `LinkedList<T>` (shared by `SinglyLinkedList` and `CircularSinglyLinkedList`)

- `Node<T> getHead()` / `void setHead(Node<T>)` — Read or replace the head pointer (used by the sorting classes to relink nodes)
- `Node<T> getTail()` / `void setTail(Node<T>)` — Read or replace the tail pointer
- `int getLength()` — Number of elements
- `boolean isEmpty()` — `true` when `length == 0`
- `boolean isCircular()` — `true` for the circular variant
- `void addFirst(T)` / `void addLast(T)` — Insert at head / tail
- `void insert(int index, T value)` — Insert so the value ends up at `index` (0..`length`); throws `IndexOutOfBoundsException` otherwise
- `T get(int index)` — Value at `index`; `IndexOutOfBoundsException` if out of range
- `T set(int index, T value)` — Replace the value and return the old one
- `T remove(int index)` — Remove and return the element at `index`
- `T removeFirst()` / `T removeLast()` — Remove and return an end element; `NoSuchElementException` if empty
- `int indexOf(T)` / `boolean contains(T)` — First index of an equal element, or -1 / membership test
- `void clear()` — Remove everything
- `void printList()` — Print the list, e.g. `10 -> 20 -> null` or `1 -> 2 -> (back to 1)`
- `Iterator<T> iterator()` — Visits exactly `length` nodes, so it is safe for circular lists
- `String toString()` — `[a, b, c]`
- Constructors — `()` and `(Iterable<? extends T>)`

### `DoublyLinkedList<T>` and `CircularDoublyLinkedList<T>`

Same members as above (including `getHead`/`setHead`/`getTail`/`setTail`, which use `DoubleNode<T>`), plus:

- `void printReverse()` — Print tail to head following `prev`, e.g. `null <-> C <-> B <-> A <-> null`
- `String toReverseString()` — Contents walked via `prev` pointers, e.g. `[C, B, A]`; handy for verifying the links

### `Node<T>` and `DoubleNode<T>`

- `T getData()` / `void setData(T)` — Stored value
- `Node<T> getNext()` / `setNext(Node<T>)` — Next pointer (`DoubleNode`: same with `DoubleNode<T>`)
- `DoubleNode<T> getPrev()` / `setPrev(DoubleNode<T>)` — Previous pointer (`DoubleNode` only)

### OOP domain examples (`algodat.oop`)

The original repository's playlist example is preserved and now sits on top of the library list.

- `MediaItem` — Title (`getJudul()`) and detail (`getDetail()`); `Comparable` by title, ignoring case
- `Playlist` (abstract) — Extends `SinglyLinkedList<MediaItem>`. `tambah(judul, detail)` appends, `tampilkanDaftar()` prints the numbered list, `putarSpesifik(judul)` is abstract, `putar(judul, jenis, label)` is the shared search helper
- `Lagu` / `Film` — Concrete playlists; `putarSpesifik` prints the matching item and the one after it
- `Book` — `getTitle()`, `getCallNumber()`; `Comparable` by call number
- `Parcel` — `getReceiver()`, `getCity()`, `getPostalCode()`; `Comparable` by postal code

## Time & Space Complexity

`n` is the length. "Interior" means an index that is neither the first nor the last position.

| Operation | `SinglyLinkedList` | `CircularSinglyLinkedList` | `DoublyLinkedList` | `CircularDoublyLinkedList` |
|---|---|---|---|---|
| `addFirst` | O(1) | O(1) | O(1) | O(1) |
| `addLast` | O(1) | O(1) | O(1) | O(1) |
| `removeFirst` | O(1) | O(1) | O(1) | O(1) |
| `removeLast` | O(n) | O(n) | O(1) | O(1) |
| `get` / `set` | O(n) | O(n) | O(n/2) | O(n/2) |
| `insert` (interior) | O(n) | O(n) | O(n/2) | O(n/2) |
| `remove(index)` (interior) | O(n) | O(n) | O(n/2) | O(n/2) |
| `indexOf` / `contains` | O(n) | O(n) | O(n) | O(n) |
| `printList` / `printReverse` | O(n) | O(n) | O(n) | O(n) |
| Space | O(n) | O(n) | O(n) | O(n) |

`removeLast` on the singly linked variants must walk to the node before the tail, which is why the doubly linked lists exist.

## Java Usage Example

```java
import algodat.linkedlist.CircularDoublyLinkedList;
import algodat.linkedlist.DoublyLinkedList;
import algodat.linkedlist.SinglyLinkedList;

public class Example {
    public static void main(String[] args) {
        SinglyLinkedList<String> singly = new SinglyLinkedList<>();
        singly.addLast("b");
        singly.addFirst("a");
        singly.insert(2, "c");
        singly.printList();                    // a -> b -> c -> null
        System.out.println(singly.get(1));     // b
        System.out.println(singly.removeLast());  // c

        DoublyLinkedList<Integer> doubly = new DoublyLinkedList<>();
        for (int i = 1; i <= 5; i++) doubly.addLast(i);
        doubly.printList();                    // null <-> 1 <-> 2 <-> 3 <-> 4 <-> 5 <-> null
        doubly.printReverse();                 // null <-> 5 <-> 4 <-> 3 <-> 2 <-> 1 <-> null
        System.out.println(doubly.get(4));     // 5 (reached from the tail)

        CircularDoublyLinkedList<String> ring = new CircularDoublyLinkedList<>();
        ring.addLast("x");
        ring.addLast("y");
        System.out.println(ring.getTail().getNext() == ring.getHead());  // true
        System.out.println(ring.getHead().getPrev() == ring.getTail());  // true
    }
}
```

## Run the Demo

```bash
java -cp out test.LinkedListDemo
java -cp out test.LinkedListDemo --interactive   # original song/film menu
```

---

[← Prev: Home](../README.md) | [Home](../README.md) | [Next: Sorting →](SORTING.md)

<table>
<tr>
<td><a href="../README.md">Overview</a></td>
<td><a href="LINKED_LIST.md">Linked Lists</a></td>
<td><a href="SORTING.md">Sorting</a></td>
<td><a href="STACK.md">Stack</a></td>
<td>[ Queue ]</td>
<td><a href="TREE.md">Tree</a></td>
<td><a href="GRAPH.md">Graph</a></td>
<td><a href="TECHNICAL_REPORT.md">Report</a></td>
</tr>
</table>

---

# Queue (`algodat.queue`)

Package `algodat.queue`: the `Queue` ADT and four implementations. The `QueueDemo` also contains a palindrome checker that combines a stack and a queue.

## Overview

| Class | Role | Key Algorithm / Data Structure |
|---|---|---|
| `Queue<T>` | FIFO ADT (interface) | `enqueue`, `dequeue`, `peek`, `isEmpty`, `size` |
| `LinkedQueue<T>` | Unbounded queue | Composes a `SinglyLinkedList`: enqueue at the tail, dequeue at the head |
| `DoublyLinkedQueue<T>` | Unbounded queue | Composes a `DoublyLinkedList` |
| `CircularArrayQueue<T>` | Bounded queue | Fixed-capacity array; indices wrap around (the original design, now generic) |
| `PriorityNode<T>` | Node of the priority queue | Value, `int` priority and `next` link |
| `PriorityQueue<T>` | Priority queue | Sorted `PriorityNode` chain; **lower number is served first**; ties are first-in first-out |

## API Reference

- `void enqueue(T value)` — Add at the back. `CircularArrayQueue` throws `IllegalStateException` when full
- `T dequeue()` — Remove and return the front; `NoSuchElementException` if empty
- `T peek()` — Return the front without removing it; `NoSuchElementException` if empty
- `boolean isEmpty()` / `int size()` — Emptiness and element count
- `new CircularArrayQueue<>(int capacity)` — Capacity must be greater than 0
- `CircularArrayQueue.isFull()` / `capacity()` — Fullness test and fixed capacity
- `CircularArrayQueue.print()` — Prints `Queue (front -> back): 300 400 500 (3/5)`
- `PriorityQueue.enqueue(T value, int priority)` — Insert with an explicit priority
- `PriorityQueue.enqueue(T value)` — Same as priority 0
- `PriorityQueue.print()` — Prints the queue in service order with each priority
- `PriorityNode` — `getData()`, `getPriority()`, `getNext()`, `setNext(PriorityNode<T>)`

## Time & Space Complexity

| Operation | `LinkedQueue` | `DoublyLinkedQueue` | `CircularArrayQueue` | `PriorityQueue` |
|---|---|---|---|---|
| `enqueue` | O(1) | O(1) | O(1) | O(n) |
| `dequeue` | O(1) | O(1) | O(1) | O(1) |
| `peek` | O(1) | O(1) | O(1) | O(1) |
| `isEmpty` / `size` | O(1) | O(1) | O(1) | O(1) |
| Space | O(n) | O(n) | O(capacity) | O(n) |

## Java Usage Example

```java
import algodat.queue.CircularArrayQueue;
import algodat.queue.LinkedQueue;
import algodat.queue.PriorityQueue;
import algodat.queue.Queue;

public class Example {
    public static void main(String[] args) {
        Queue<String> line = new LinkedQueue<>();
        line.enqueue("Ayu");
        line.enqueue("Budi");
        System.out.println(line.dequeue());        // Ayu

        CircularArrayQueue<Integer> ring = new CircularArrayQueue<>(3);
        ring.enqueue(1);
        ring.enqueue(2);
        ring.enqueue(3);
        ring.dequeue();
        ring.enqueue(4);                           // reuses the freed slot
        ring.print();                              // Queue (front -> back): 2 3 4 (3/3)

        PriorityQueue<String> triage = new PriorityQueue<>();
        triage.enqueue("sprain", 2);
        triage.enqueue("cardiac arrest", 1);
        System.out.println(triage.dequeue());      // cardiac arrest
    }
}
```

## Palindrome Checker

`QueueDemo.isPalindrome(String)` pushes every letter and digit (lower-cased) onto a `LinkedStack` and enqueues it in a `LinkedQueue`. The stack yields the characters in reverse order and the queue in original order, so the text is a palindrome when both sequences match all the way through. Punctuation and spaces are ignored: `"A man, a plan, a canal: Panama"` is a palindrome, `"Algoritma"` is not.

## Run the Demo

```bash
java -cp out test.QueueDemo
```

---

[← Prev: Stack](STACK.md) | [Home](../README.md) | [Next: Tree →](TREE.md)

<table>
<tr>
<td><a href="../README.md">Overview</a></td>
<td><a href="LINKED_LIST.md">Linked Lists</a></td>
<td><a href="SORTING.md">Sorting</a></td>
<td><a href="STACK.md">Stack</a></td>
<td><a href="QUEUE.md">Queue</a></td>
<td><a href="TREE.md">Tree</a></td>
<td><a href="GRAPH.md">Graph</a></td>
<td>[ Report ]</td>
</tr>
</table>

---

# Technical Report

## 1. ADT and Library Design

### Principles

- **Zero dependencies.** Only the JDK is used. Packaging produces a single JAR.
- **Build on your own structures.** `LinkedStack` and `LinkedQueue` compose `SinglyLinkedList`, `DoublyLinkedQueue` composes `DoublyLinkedList`, and `BinaryTree` uses `LinkedQueue` for level-order work.
- **ADTs as contracts.** `LinkedList` (abstract class), `Stack` and `Queue` (interfaces) define behaviour; implementations differ only in cost and bounds.
- **Generics.** Lists, stacks, queues and trees (`BinaryTree<T>`, `BinarySearchTree<T>`, `HeapTree<T>`) are generic. Sorting and the ordered trees work on any element type that is `Comparable`, or with a user-supplied `Comparator`. Graphs identify vertices by `int` index `0..n-1` (map your own labels to indices).
- **Fail loudly.** Misuse throws standard exceptions (`NoSuchElementException`, `EmptyStackException`, `IndexOutOfBoundsException`, `IllegalStateException`, `IllegalArgumentException`). The original code printed a message and returned `0`, which silently turned errors into valid-looking data.
- **Cross-package access through getters and setters.** The sorting package relinks nodes using `getHead`/`setHead`/`getTail`/`setTail` and the `Node` accessors; no field is package-private.

### ADT overview

| ADT | Contract | Implementations |
|---|---|---|
| `LinkedList<T>` | Ordered sequence with positional CRUD | `SinglyLinkedList`, `CircularSinglyLinkedList` |
| Doubly linked list | Same operations, bidirectional | `DoublyLinkedList`, `CircularDoublyLinkedList` (standalone, `DoubleNode`) |
| `Stack<T>` | LIFO | `ArrayStack` (bounded), `LinkedStack` |
| `Queue<T>` | FIFO | `LinkedQueue`, `DoublyLinkedQueue`, `CircularArrayQueue` (bounded), `PriorityQueue` |
| Binary tree | Hierarchical keys | `BinaryTree`, `BinarySearchTree`, `HeapTree` |
| `Graph` | Vertices and edges | One class covering all four kinds |

### Package dependency diagram

```mermaid
flowchart TD
    demo["test"] --> linkedlist["algodat.linkedlist"]
    demo --> oop["algodat.oop"]
    demo --> sorting["algodat.sorting"]
    demo --> stack["algodat.stack"]
    demo --> queue["algodat.queue"]
    demo --> tree["algodat.tree"]
    demo --> graph["algodat.graph"]
    oop --> linkedlist
    sorting --> linkedlist
    sorting --> oop
    stack --> linkedlist
    queue --> linkedlist
    tree --> queue
    graph --> jdk["java.util (JDK)"]
    linkedlist --> jdk
```

`algodat.graph` depends only on the JDK (`java.util.PriorityQueue` for Prim and Dijkstra). The dependency graph has no cycles: `linkedlist` is the foundation, `oop` and `stack` and `queue` sit on it, and `tree` uses `queue`. `sorting` depends on `oop` only for the original array sorts `BookSorter` and `ParcelSorter`.

## 2. Big-O Complexity Summary Matrix

`n` = elements, `h` = tree height, `V`/`E` = graph vertices/edges. Details and best/average/worst cases are on each module page.

| Structure / algorithm | Operation | Time | Space |
|---|---|---|---|
| `SinglyLinkedList`, `CircularSinglyLinkedList` | `addFirst`, `addLast`, `removeFirst` | O(1) | O(1) |
| | `removeLast`, `get`, `set`, `insert`, `remove(i)`, `indexOf` | O(n) | O(1) |
| `DoublyLinkedList`, `CircularDoublyLinkedList` | `addFirst`, `addLast`, `removeFirst`, `removeLast` | O(1) | O(1) |
| | `get`, `set`, `insert`, `remove(i)` | O(n/2) | O(1) |
| | `indexOf`, `printList`, `printReverse` | O(n) | O(1) |
| `BubbleSort` | sort | O(n) best, O(n²) avg/worst | O(1) |
| `SelectionSort` | sort | O(n²) | O(1) |
| `InsertionSort` | sort | O(n) best (descending input), O(n²) avg/worst | O(1) |
| `MergeSort` | sort | O(n log n) | O(log n) |
| `QuickSort` | sort | O(n log n) best/avg, O(n²) worst | O(log n) avg, O(n) worst |
| `ArrayStack`, `LinkedStack` | `push`, `pop`, `peek` | O(1) | O(capacity) / O(n) |
| `InfixToPostfix`, `ParenthesisChecker`, `PostfixEvaluator` | whole expression | O(n) | O(n) |
| `LinkedQueue`, `DoublyLinkedQueue`, `CircularArrayQueue` | `enqueue`, `dequeue`, `peek` | O(1) | O(n) / O(capacity) |
| `PriorityQueue` | `enqueue` | O(n) | O(n) |
| | `dequeue`, `peek` | O(1) | |
| `BinaryTree` | `insert` (level order) | O(n) | O(n) |
| | traversals | O(n) | O(h) / O(width) |
| `BinarySearchTree` | `insert`, `search`, `findMin`, `findMax`, `delete` | O(h): O(log n) balanced, O(n) worst | O(h) |
| `HeapTree` | `insert`, `extractRoot` | O(log n) | O(n) |
| | `peek` | O(1) | |
| | `buildHeap` | O(n) | |
| `Graph` | `addEdge` | O(1) amortized | O(V + E) |
| `CycleDetection` | `hasCycle` | O(V + E) | O(V) |
| `MST.kruskal` | spanning tree | O(E log E) | O(V + E) |
| `MST.prim` | spanning tree | O(E log V) | O(V + E) |
| `Dijkstra` | shortest paths | O((V + E) log V) | O(V + E) |

## 3. Testing and Evaluation

There is no external test framework. Each demo carries self-checks (`PASS`/`FAIL` lines) that assert exact outputs, edge cases and structural invariants, and `Main` finishes with a summary and exits with status 1 if any check fails.

### Self-check results (`java -cp out test.Main`)

| Module | Checks passed | What is verified |
|---|---|---|
| Linked list | 38 / 38 | CRUD results, bidirectional `get`, `printReverse` order via `prev` links, `tail.next == head` and `head.prev == tail` after every operation, empty and single-node cases, exception types |
| Sorting | 15 / 15 | All five sorts on singly and circular lists for 6 input shapes (random, empty, single, sorted, reversed, all equal); length, tail and circle intact; stability; custom comparator; original array sorts |
| Stack | 19 / 19 | LIFO order, full and empty errors, six original infix cases with expected postfix and values, multi-digit and modulo, malformed input |
| Queue | 18 / 18 | FIFO order, wrap-around, full and empty errors, 10,001-element queue, priority ordering with FIFO ties, palindromes |
| Tree | 33 / 33 | Four traversals on a known tree, level-order completeness, BST leaf / one-child / two-children / root deletions compared against `java.util.TreeSet`, heap ordering, growth past initial capacity, O(n) `buildHeap`, generic use with `String`, a user-defined record and custom `Comparator`s |
| Graph | 35 / 35 | All four graph kinds, strict `addEdge` overloads, directed and undirected cycles (including self-loops and parallel edges), Kruskal weight equals Prim weight (14), spanning forests, Dijkstra distances and paths, stale entries, negative-weight guard |
| **Total** | **158 / 158** | |

### Build and packaging verification

| Check | Result |
|---|---|
| `javac --release 17 -Xlint:all -d out` over every `src/**/*.java` and `test/*.java` | 0 errors, 0 warnings |
| `java -cp out test.Main` | exit status 0, 158 / 158 checks |
| `jar cf out/algodat.jar -C out algodat -C out test` then `java -cp out/algodat.jar test.Main` | runs from the JAR, same 158 / 158; no nested `.jar` inside it |
| Relative Markdown links in `README.md` and `docs/*.md` | 0 broken |
| `.class` files outside `out/` | 0 |

### Known limits

- Recursive algorithms (tree traversals, BST delete, DFS cycle detection, Kruskal's `find`) can overflow the stack on structures tens of thousands of levels deep. Kruskal's `find` is bounded by union by rank; a degenerate BST of that depth is the realistic risk.
- `QuickSort` uses a middle-node pivot, so adversarial inputs can still reach O(n²).
- `Dijkstra` uses `long` distances; a path whose total exceeds `Long.MAX_VALUE` is not handled.

## 4. Packaging Instructions

```bash
mkdir -p out
javac --release 17 -d out $(find src test -name "*.java")
rm -f out/algodat.jar
jar cf out/algodat.jar -C out algodat -C out test
java -cp out/algodat.jar test.Main
```

On Windows PowerShell, collect the sources with `$sources = Get-ChildItem -Recurse src,test -Filter *.java | ForEach-Object { $_.FullName }` and pass `$sources` to `javac`.

- `-C out algodat -C out test` packs only the compiled `algodat` package directory. Packing `-C out .` works on a first run, but a second run would put the previous `out/algodat.jar` inside the new one, so delete the old JAR first or use the form above.
- `--release 17` makes the class files runnable on any Java 17 or newer runtime even when compiled with a newer JDK.
- To use the library in another project, put `out/algodat.jar` on the class path: `javac -cp out/algodat.jar Main.java` and `java -cp out/algodat.jar:. Main` (`;` instead of `:` on Windows).
- The `.gitignore` excludes `*.class`, `out/`, `build/` and `*.jar`, so build artifacts never enter version control.

## 5. Migration Notes From the Original Repository

The original repository had no `package` declarations, one folder per topic and a few cross-topic mix-ups. Existing logic was kept and moved; the table shows where each original file went.

| Original file | New location | Change |
|---|---|---|
| `LinkedList/Node.java` | `algodat.linkedlist.Node` | Made generic (`Node<T>`); the title/detail pair moved into `algodat.oop.MediaItem` |
| `LinkedList/Playlist.java` | `algodat.oop.Playlist` | Now extends `SinglyLinkedList<MediaItem>` instead of owning raw `head`/`tail` fields |
| `LinkedList/Lagu.java`, `Film.java` | `algodat.oop.Lagu`, `Film` | The duplicated search loop moved into `Playlist.putar`; output text unchanged |
| `LinkedList/Main.java` | `LinkedListDemo --interactive` | Menu preserved; default run is non-interactive |
| `Queue/Queue.java` | `algodat.queue.CircularArrayQueue` | Generic; throws instead of printing and returning 0 |
| `Queue/QueueDemo.java`, `stack/Main.java` (queue half) | `QueueDemo` | Duplicate demo removed |
| `stack/Stack.java` | `algodat.stack.ArrayStack` | Generic and behind the new `Stack` interface |
| `stack/InfixToPostfix.java`, `ParenthesisChecker.java`, `PostfixEvaluator.java` | `algodat.stack` | Now use `LinkedStack`; malformed input throws `IllegalArgumentException` |
| `stack/Main.java` (infix half) | `StackDemo` | Same six expressions, now with expected-value checks |
| `stack/PerpustakaanHeapTree.java` | `algodat.tree.PerpustakaanHeapTree` | Moved out of the stack folder; `main` became `demo()` |
| `Sorting/Book.java`, `Parcel.java` | `algodat.oop.Book`, `Parcel` | Now `Comparable`; getters added |
| `Sorting/BookSorter.java`, `ParcelSorter.java` | `algodat.sorting` | Logic unchanged; traces kept |
| `Sorting/SortingDemo.java` | `SortingDemo` | Extended with the five list sorts |
| Empty `README.md` files in four folders | `README.md`, `docs/*.md` | Replaced by the documentation set |

**Added:** the `LinkedList` ADT, `DoubleNode`, the circular and doubly linked lists, `BubbleSort`, `SelectionSort`, `InsertionSort`, `QuickSort`/`MergeSort` for lists, `LinkedStack`, `DoublyLinkedQueue`, `PriorityQueue`/`PriorityNode`, `TreeNode`, `BinaryTree`, `BinarySearchTree`, `HeapTree`, the whole `algodat.graph` package, the demo set with `Main`, and `.gitignore`.

---

[← Prev: Graph](GRAPH.md) | [Home](../README.md) | [Next: Home →](../README.md)

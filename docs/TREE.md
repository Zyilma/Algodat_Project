<table>
<tr>
<td><a href="../README.md">Overview</a></td>
<td><a href="LINKED_LIST.md">Linked Lists</a></td>
<td><a href="SORTING.md">Sorting</a></td>
<td><a href="STACK.md">Stack</a></td>
<td><a href="QUEUE.md">Queue</a></td>
<td>[ Tree ]</td>
<td><a href="GRAPH.md">Graph</a></td>
<td><a href="TECHNICAL_REPORT.md">Report</a></td>
</tr>
</table>

---

# Tree (`algodat.tree`)

Package `algodat.tree`: a plain binary tree, a binary search tree and a binary heap. All three are generic (`<T>`): they work with `Integer`, `String` or your own classes, using natural ordering (`Comparable`) or a custom `Comparator`. Also includes the original library heap example.

## Overview

| Class | Role | Key Algorithm / Data Structure |
|---|---|---|
| `TreeNode<T>` | Tree node | Value of type `T` with `left` and `right` children |
| `BinaryTree<T>` | Plain binary tree | Level-order insert (stays complete) and the four traversals; no ordering needed |
| `BinarySearchTree<T>` | Ordered binary tree | Insert, search, min, max, delete (leaf / one child / two children); natural order or `Comparator` |
| `HeapTree<T>` | Binary heap | Dynamic array; `Type.MIN` or `Type.MAX`; O(n) `buildHeap` |
| `PerpustakaanHeapTree` | Original library heap | Min-heap of books ordered by publication year; `demo()` runs it |

## API Reference

### `BinaryTree<T>`

- `void insert(T value)` — Place the value at the first free slot in level order
- `TreeNode<T> getRoot()` / `int size()` / `boolean isEmpty()` — Basic state
- `int height()` — Height in edges; -1 for an empty tree
- `List<T> preorder()` — Root, left, right
- `List<T> inorder()` — Left, root, right
- `List<T> postorder()` — Left, right, root
- `List<T> levelOrder()` — Breadth first, using a `LinkedQueue`

### `BinarySearchTree<T>` (adds or overrides)

- `new BinarySearchTree<>()` / `new BinarySearchTree<>(Comparator)` — Natural ordering (`ClassCastException` if elements are not `Comparable`) or custom ordering
- `void insert(T value)` — Ordered insert; a duplicate is ignored
- `boolean search(T value)` — Membership test
- `T findMin()` / `T findMax()` — Smallest / largest key; `NoSuchElementException` on an empty tree
- `boolean delete(T value)` — Removes the key and returns whether it was present. Leaf: unlinked. One child: replaced by that child. Two children: takes the in-order successor's key, then that successor is removed

### `HeapTree<T>`

- `new HeapTree<>(Type)` / `new HeapTree<>(Type, Comparator)` — `Type.MIN` or `Type.MAX`; natural or custom ordering
- `void insert(T value)` — Add and sift up; the array doubles when full
- `T peek()` — Root without removing it; `NoSuchElementException` if empty
- `T extractRoot()` — Remove and return the min (MIN heap) or max (MAX heap)
- `void buildHeap(Collection<? extends T>)` / `buildHeap(T[])` — Replace the contents using bottom-up heapify in O(n)
- `List<T> toList()` — Copy of the live part of the array (level order)
- `int size()` / `boolean isEmpty()` / `Type getType()` — Basic state
- `preorder()`, `inorder()`, `postorder()`, `levelOrder()` — Traversals of the implicit tree (`levelOrder` is the array order)

## Time & Space Complexity

`h` is the tree height: about log n when balanced, up to n when the tree degenerates into a list.

| Operation | `BinaryTree` | `BinarySearchTree` | `HeapTree` |
|---|---|---|---|
| `insert` | O(n) | O(h) | O(log n), amortized for array growth |
| `search` | – | O(h) | – |
| `findMin` / `findMax` | – | O(h) | `peek` is O(1) |
| `delete` / `extractRoot` | – | O(h) | O(log n) |
| `buildHeap` | – | – | O(n) |
| Traversals | O(n) | O(n) | O(n) |
| Space | O(n) | O(n) | O(n) |

Recursive traversals use O(h) stack space; level order uses O(width) queue space.

## Java Usage Example

```java
import algodat.tree.BinarySearchTree;
import algodat.tree.BinaryTree;
import algodat.tree.HeapTree;
import java.util.Comparator;

public class Example {
    record Student(String name, int score) { }

    public static void main(String[] args) {
        BinaryTree<Integer> tree = new BinaryTree<>();
        for (int i = 1; i <= 7; i++) tree.insert(i);
        System.out.println(tree.preorder());       // [1, 2, 4, 5, 3, 6, 7]

        BinarySearchTree<Integer> bst = new BinarySearchTree<>();
        for (int v : new int[] {50, 30, 70, 20, 40}) bst.insert(v);
        bst.delete(30);                            // node with two children
        System.out.println(bst.inorder());         // [20, 40, 50, 70]

        BinarySearchTree<String> words = new BinarySearchTree<>();   // any Comparable
        words.insert("pear"); words.insert("apple");
        System.out.println(words.findMin());       // apple

        // Your own type + custom ordering
        HeapTree<Student> top = new HeapTree<>(HeapTree.Type.MAX, Comparator.comparingInt(Student::score));
        top.insert(new Student("Ani", 80));
        top.insert(new Student("Budi", 95));
        System.out.println(top.extractRoot());     // Student[name=Budi, score=95]
    }
}
```

## Run the Demo

```bash
java -cp out test.TreeDemo
```

---

[← Prev: Queue](QUEUE.md) | [Home](../README.md) | [Next: Graph →](GRAPH.md)

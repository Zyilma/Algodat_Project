# Algodat_Project_Library

Library struktur data dan algoritma berbasis Java tanpa dependensi
eksternal, dibuat untuk mata kuliah Algoritma dan Struktur Data.
Membutuhkan Java 17 atau lebih baru.
<table>
<tr>
<td>[ Overview ]</td>
<td><a href="docs/LINKED_LIST.md">Linked Lists</a></td>
<td><a href="docs/SORTING.md">Sorting</a></td>
<td><a href="docs/STACK.md">Stack</a></td>
<td><a href="docs/QUEUE.md">Queue</a></td>
<td><a href="docs/TREE.md">Tree</a></td>
<td><a href="docs/GRAPH.md">Graph</a></td>
<td><a href="docs/TECHNICAL_REPORT.md">Report</a></td>
</tr>
</table>

## Isi Library

| Package | Isi |
|---|---|
| `algodat.linkedlist` | Singly, Doubly, Circular Singly, dan Circular Doubly Linked List |
| `algodat.sorting` | Bubble, Selection, Insertion, Merge, dan Quick Sort |
| `algodat.stack` | Array dan Linked Stack, konversi infix ke postfix, evaluasi postfix, pengecek tanda kurung |
| `algodat.queue` | Circular Array Queue, Linked Queue, Doubly Linked Queue, Priority Queue |
| `algodat.tree` | Binary Tree, Binary Search Tree, Heap Tree |
| `algodat.graph` | Graph berarah/tak berarah dan berbobot/tak berbobot, deteksi siklus, Dijkstra, MST (Kruskal dan Prim) |
| `algodat.oop` | Class contoh seperti Book, Parcel, dan Playlist |
| `algodat.demo` | Program demo untuk tiap materi |

## Cara Menjalankan

```bash
javac -d out src/algodat/*/*.java
java -cp out algodat.demo.AllDemos
```

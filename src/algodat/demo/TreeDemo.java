package algodat.demo;

import static algodat.demo.Checks.check;
import static algodat.demo.Checks.section;
import static algodat.demo.Checks.throwsEx;

import algodat.tree.BinarySearchTree;
import algodat.tree.BinaryTree;
import algodat.tree.HeapTree;
import algodat.tree.PerpustakaanHeapTree;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.TreeSet;

/** Demonstrates BinaryTree, BinarySearchTree (all three delete cases), HeapTree and the original library heap. */
public class TreeDemo {

    public static void main(String[] args) {
        run();
        Checks.finish();
    }

    private static List<Integer> list(Integer... values) {
        return Arrays.asList(values);
    }

    public static void run() {
        Checks.module("Tree");
        System.out.println("################ TREE DEMO ################");
        binaryTree();
        bst();
        heap();
        generic();
        section("Original library min-heap (books ordered by publication year)");
        PerpustakaanHeapTree.demo();
        check("PerpustakaanHeapTree.demo() ran", true);
    }

    private static void binaryTree() {
        section("BinaryTree: level-order insert 1..7 and four traversals");
        BinaryTree<Integer> t = new BinaryTree<>();
        check("empty tree: height -1, no traversal output", t.height() == -1 && t.preorder().isEmpty());
        for (int i = 1; i <= 7; i++) t.insert(i);
        System.out.println("  preorder  : " + t.preorder());
        System.out.println("  inorder   : " + t.inorder());
        System.out.println("  postorder : " + t.postorder());
        System.out.println("  levelorder: " + t.levelOrder());
        check("preorder  [1, 2, 4, 5, 3, 6, 7]", t.preorder().equals(list(1, 2, 4, 5, 3, 6, 7)));
        check("inorder   [4, 2, 5, 1, 6, 3, 7]", t.inorder().equals(list(4, 2, 5, 1, 6, 3, 7)));
        check("postorder [4, 5, 2, 6, 7, 3, 1]", t.postorder().equals(list(4, 5, 2, 6, 7, 3, 1)));
        check("levelorder [1..7], size 7, height 2",
                t.levelOrder().equals(list(1, 2, 3, 4, 5, 6, 7)) && t.size() == 7 && t.height() == 2);
        t.insert(8);
        check("8th insert becomes left child of 4 (stays complete)", t.getRoot().getLeft().getLeft().getLeft().getData() == 8);
    }

    private static void bst() {
        section("BinarySearchTree: insert, search, min/max, delete (leaf, one child, two children)");
        BinarySearchTree<Integer> b = new BinarySearchTree<>();
        TreeSet<Integer> reference = new TreeSet<>();
        for (int v : new int[] {50, 30, 70, 20, 40, 60, 80, 35, 45}) {
            b.insert(v);
            reference.add(v);
        }
        b.insert(50);   // duplicate is ignored
        System.out.println("  inorder   : " + b.inorder());
        System.out.println("  preorder  : " + b.preorder());
        System.out.println("  postorder : " + b.postorder());
        System.out.println("  levelorder: " + b.levelOrder());
        check("inorder is sorted and duplicate 50 ignored", b.inorder().equals(new ArrayList<>(reference)) && b.size() == 9);
        check("search(45) true, search(99) false", b.search(45) && !b.search(99));
        check("findMin == 20, findMax == 80", b.findMin() == 20 && b.findMax() == 80);

        check("delete leaf 20", b.delete(20) && reference.remove(20) && b.inorder().equals(new ArrayList<>(reference)));
        b.insert(65);
        reference.add(65);
        check("delete node with ONE child (60, child 65)",
                b.delete(60) && reference.remove(60) && b.inorder().equals(new ArrayList<>(reference))
                        && b.search(65) && !b.search(60));
        check("delete node with TWO children (40, children 35 and 45)",
                b.delete(40) && reference.remove(40) && b.inorder().equals(new ArrayList<>(reference)));
        check("delete ROOT with two children (50)",
                b.delete(50) && reference.remove(50) && b.inorder().equals(new ArrayList<>(reference))
                        && b.getRoot().getData() == 65);
        System.out.println("  after deletions, inorder: " + b.inorder() + ", root = " + b.getRoot());
        check("delete missing key returns false, size unchanged", !b.delete(1234) && b.size() == reference.size());

        for (int v : new ArrayList<>(reference)) b.delete(v);
        check("deleting every key leaves an empty tree", b.isEmpty() && b.getRoot() == null);
        check("findMin on empty tree throws NoSuchElementException", throwsEx(NoSuchElementException.class, b::findMin));
        check("delete on empty tree returns false", !b.delete(5));
    }

    private static boolean heapProperty(HeapTree<Integer> h) {
        List<Integer> a = h.toList();
        for (int i = 1; i < a.size(); i++) {
            int parent = a.get((i - 1) / 2);
            if (h.getType() == HeapTree.Type.MIN ? parent > a.get(i) : parent < a.get(i)) return false;
        }
        return true;
    }

    /** A user-defined type, plus Strings: proves the trees work for any element type. */
    private record Student(String name, int score) { }

    private static void generic() {
        section("Generic use: BinarySearchTree<String>, BST/Heap with a Comparator, BinaryTree of non-comparable type");
        BinarySearchTree<String> words = new BinarySearchTree<>();
        for (String w : new String[] {"mango", "apple", "pear", "banana", "cherry", "apple"}) words.insert(w);
        check("BST<String> inorder is alphabetical, duplicate ignored",
                words.inorder().equals(Arrays.asList("apple", "banana", "cherry", "mango", "pear")));
        check("BST<String> search/min/max/delete",
                words.search("pear") && !words.search("kiwi") && words.findMin().equals("apple")
                        && words.findMax().equals("pear") && words.delete("mango") && !words.search("mango"));

        BinarySearchTree<Student> byScore = new BinarySearchTree<>(Comparator.comparingInt(Student::score));
        byScore.insert(new Student("Ani", 80));
        byScore.insert(new Student("Budi", 95));
        byScore.insert(new Student("Citra", 70));
        check("BST<Student> with Comparator: findMin = Citra, findMax = Budi",
                byScore.findMin().name().equals("Citra") && byScore.findMax().name().equals("Budi"));

        HeapTree<Student> top = new HeapTree<>(HeapTree.Type.MAX, Comparator.comparingInt(Student::score));
        top.insert(new Student("Ani", 80));
        top.insert(new Student("Budi", 95));
        top.insert(new Student("Citra", 70));
        check("HeapTree<Student> MAX heap by score pops Budi, Ani, Citra",
                top.extractRoot().name().equals("Budi") && top.extractRoot().name().equals("Ani")
                        && top.extractRoot().name().equals("Citra"));

        HeapTree<String> names = new HeapTree<>(HeapTree.Type.MIN);
        names.buildHeap(Arrays.asList("delta", "alpha", "charlie", "bravo"));
        check("HeapTree<String> buildHeap(Collection): peek == alpha", names.peek().equals("alpha"));

        BinaryTree<Student> plain = new BinaryTree<>();   // no ordering needed
        plain.insert(new Student("Ani", 80));
        plain.insert(new Student("Budi", 95));
        check("BinaryTree<Student> needs no Comparable", plain.size() == 2 && plain.height() == 1);

        check("BST without Comparator rejects non-comparable elements",
                throwsEx(ClassCastException.class, () -> new BinarySearchTree<Object>().insert(new Object())));
    }

    private static void heap() {
        section("HeapTree: min-heap, max-heap, buildHeap and traversals");
        HeapTree<Integer> min = new HeapTree<>(HeapTree.Type.MIN);
        HeapTree<Integer> max = new HeapTree<>(HeapTree.Type.MAX);
        for (int v : new int[] {5, 3, 8, 1, 9, 2}) {
            min.insert(v);
            max.insert(v);
        }
        System.out.println("  min-heap array: " + min.toList());
        System.out.println("  max-heap array: " + max.toList());
        check("peek: min == 1, max == 9", min.peek() == 1 && max.peek() == 9);
        check("heap property holds for both", heapProperty(min) && heapProperty(max));
        List<Integer> asc = new ArrayList<>();
        List<Integer> desc = new ArrayList<>();
        while (!min.isEmpty()) asc.add(min.extractRoot());
        while (!max.isEmpty()) desc.add(max.extractRoot());
        check("extractRoot yields ascending / descending order",
                asc.equals(list(1, 2, 3, 5, 8, 9)) && desc.equals(list(9, 8, 5, 3, 2, 1)));
        check("extractRoot on empty heap throws NoSuchElementException", throwsEx(NoSuchElementException.class, min::extractRoot));

        HeapTree<Integer> grow = new HeapTree<>(HeapTree.Type.MIN);
        for (int i = 100; i >= 1; i--) grow.insert(i);
        boolean ordered = true;
        for (int i = 1; i <= 100; i++) ordered &= grow.extractRoot() == i;
        check("dynamic array grows past initial capacity (100 inserts) and still sorts", ordered && grow.isEmpty());

        HeapTree<Integer> built = new HeapTree<>(HeapTree.Type.MIN);
        built.buildHeap(new Integer[] {9, 4, 7, 1, 3, 8, 2});
        System.out.println("  buildHeap([9, 4, 7, 1, 3, 8, 2]) as MIN: " + built.toList());
        System.out.println("  preorder  : " + built.preorder());
        System.out.println("  inorder   : " + built.inorder());
        System.out.println("  postorder : " + built.postorder());
        System.out.println("  levelorder: " + built.levelOrder());
        check("buildHeap (Floyd, O(n)) produces a valid min-heap with peek == 1",
                heapProperty(built) && built.peek() == 1 && built.size() == 7);
        check("levelOrder equals the backing array order",
                built.levelOrder().equals(list(1, 3, 2, 4, 9, 8, 7)));
        built.buildHeap(new Integer[] {});
        check("buildHeap on empty input gives an empty heap", built.isEmpty());
    }
}

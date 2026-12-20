package algodat.demo;

import static algodat.demo.Checks.check;
import static algodat.demo.Checks.section;

import algodat.linkedlist.CircularSinglyLinkedList;
import algodat.linkedlist.LinkedList;
import algodat.linkedlist.Node;
import algodat.linkedlist.SinglyLinkedList;
import algodat.oop.Book;
import algodat.oop.Lagu;
import algodat.oop.Parcel;
import algodat.oop.Playlist;
import algodat.sorting.BookSorter;
import algodat.sorting.BubbleSort;
import algodat.sorting.InsertionSort;
import algodat.sorting.MergeSort;
import algodat.sorting.ParcelSorter;
import algodat.sorting.QuickSort;
import algodat.sorting.SelectionSort;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Consumer;

/** Demonstrates the five linked-list sorts, their stability and the original array-based Book/Parcel sorts. */
public class SortingDemo {

    public static void main(String[] args) {
        run();
        Checks.finish();
    }

    private static LinkedList<Integer> build(boolean circular, int... values) {
        LinkedList<Integer> l = circular ? new CircularSinglyLinkedList<>() : new SinglyLinkedList<>();
        for (int v : values) l.addLast(v);
        return l;
    }

    private static <T extends Comparable<? super T>> boolean isSorted(LinkedList<T> l) {
        T prev = null;
        for (T v : l) {
            if (prev != null && prev.compareTo(v) > 0) return false;
            prev = v;
        }
        return true;
    }

    /** Verifies length, tail and (non-)circular link after a sort. */
    private static <T> boolean structureOk(LinkedList<T> l) {
        if (l.getHead() == null) return l.getTail() == null && l.getLength() == 0;
        Node<T> cur = l.getHead();
        Node<T> last = null;
        for (int i = 0; i < l.getLength(); i++) {
            last = cur;
            cur = cur.getNext();
        }
        return last == l.getTail() && (l.isCircular() ? cur == l.getHead() : cur == null);
    }

    public static void run() {
        Checks.module("Sorting");
        System.out.println("################ SORTING DEMO ################");

        Map<String, Consumer<LinkedList<Integer>>> sorters = new LinkedHashMap<>();
        sorters.put("BubbleSort", l -> BubbleSort.sort(l));
        sorters.put("SelectionSort", l -> SelectionSort.sort(l));
        sorters.put("InsertionSort", l -> InsertionSort.sort(l));
        sorters.put("MergeSort", l -> MergeSort.sort(l));
        sorters.put("QuickSort", l -> QuickSort.sort(l));

        int[] data = {5, 3, 8, 1, 9, 2, 7, 3, 6};
        int[][] cases = {data, {}, {42}, {1, 2, 3, 4, 5}, {5, 4, 3, 2, 1}, {4, 4, 4, 4}};

        for (Map.Entry<String, Consumer<LinkedList<Integer>>> entry : sorters.entrySet()) {
            section(entry.getKey() + " on SinglyLinkedList and CircularSinglyLinkedList");
            boolean allOk = true;
            for (boolean circular : new boolean[] {false, true}) {
                for (int[] values : cases) {
                    LinkedList<Integer> l = build(circular, values);
                    entry.getValue().accept(l);
                    allOk &= isSorted(l) && structureOk(l) && l.getLength() == values.length;
                }
            }
            LinkedList<Integer> shown = build(false, data);
            System.out.println("  before: " + shown);
            entry.getValue().accept(shown);
            System.out.println("  after : " + shown);
            LinkedList<Integer> shownCircular = build(true, data);
            entry.getValue().accept(shownCircular);
            System.out.print("  circular result: ");
            shownCircular.printList();
            check("sorted, same length, tail correct, circle intact (12 cases: empty, 1, sorted, reversed, duplicates)", allOk);
            check("[1, 2, 3, 3, 5, 6, 7, 8, 9]", shown.toString().equals("[1, 2, 3, 3, 5, 6, 7, 8, 9]"));
        }

        section("Stability on Book lists (equal call numbers keep their original order)");
        String[][] books = {
            {"Algoritma dan Pemrograman", "005"}, {"Kalkulus", "510"}, {"Basis Data", "005"},
            {"Fisika Dasar", "530"}, {"Sejarah Indonesia", "959"}, {"Kimia Organik", "540"},
            {"Laskar Pelangi", "899"}, {"Ensiklopedia Umum", "030"}
        };
        Map<String, Consumer<LinkedList<Book>>> bookSorters = new LinkedHashMap<>();
        bookSorters.put("BubbleSort", l -> BubbleSort.sort(l));
        bookSorters.put("SelectionSort", l -> SelectionSort.sort(l));
        bookSorters.put("InsertionSort", l -> InsertionSort.sort(l));
        bookSorters.put("MergeSort", l -> MergeSort.sort(l));
        bookSorters.put("QuickSort", l -> QuickSort.sort(l));
        boolean stable = true;
        for (Map.Entry<String, Consumer<LinkedList<Book>>> entry : bookSorters.entrySet()) {
            SinglyLinkedList<Book> list = new SinglyLinkedList<>();
            for (String[] b : books) list.addLast(new Book(b[0], b[1]));
            entry.getValue().accept(list);
            stable &= isSorted(list) && list.get(0).getTitle().equals("Algoritma dan Pemrograman")
                    && list.get(1).getTitle().equals("Basis Data");
        }
        SinglyLinkedList<Book> merged = new SinglyLinkedList<>();
        for (String[] b : books) merged.addLast(new Book(b[0], b[1]));
        MergeSort.sort(merged);
        int n = 1;
        for (Book b : merged) System.out.println("  " + n++ + ". " + b);
        check("all five sorts are stable on duplicate call number 005", stable);

        section("Custom Comparator and Comparable domain objects");
        SinglyLinkedList<Integer> desc = new SinglyLinkedList<>(java.util.List.of(4, 9, 1, 7));
        MergeSort.sort(desc, Comparator.reverseOrder());
        System.out.println("  MergeSort with reverseOrder(): " + desc);
        check("descending order [9, 7, 4, 1]", desc.toString().equals("[9, 7, 4, 1]"));
        Playlist playlist = new Lagu();
        playlist.tambah("Komang", "Raim Laode");
        playlist.tambah("Levitating", "Dua Lipa");
        playlist.tambah("Bernaung", "Feby Putri");
        QuickSort.sort(playlist);
        System.out.println("  Playlist sorted by title:");
        playlist.tampilkanDaftar();
        check("playlist sorted by title: Bernaung, Komang, Levitating",
                playlist.get(0).getJudul().equals("Bernaung") && playlist.get(2).getJudul().equals("Levitating")
                        && structureOk(playlist));

        section("Original array-based Merge Sort (library books, with merge trace)");
        Book[] returned = new Book[books.length];
        for (int i = 0; i < books.length; i++) returned[i] = new Book(books[i][0], books[i][1]);
        BookSorter bookSorter = new BookSorter();
        System.out.println("start : " + bookSorter.callNumbers(returned, 0, returned.length - 1));
        bookSorter.mergeSort(returned, 0, returned.length - 1);
        boolean booksSorted = true;
        for (int i = 1; i < returned.length; i++) {
            booksSorted &= returned[i - 1].getCallNumber().compareTo(returned[i].getCallNumber()) <= 0;
        }
        check("BookSorter.mergeSort orders by call number", booksSorted
                && returned[0].getTitle().equals("Algoritma dan Pemrograman"));

        section("Original array-based Quick Sort (expedition parcels, with pivot trace)");
        Parcel[] parcels = {
            new Parcel("Sari", "Surabaya", 60111), new Parcel("Budi", "Mataram", 83111),
            new Parcel("Dewi", "Jakarta", 10110), new Parcel("Andi", "Makassar", 90111),
            new Parcel("Rina", "Mataram", 83111), new Parcel("Joko", "Bandung", 40111),
            new Parcel("Tono", "Denpasar", 80111), new Parcel("Lina", "Medan", 20111)
        };
        ParcelSorter parcelSorter = new ParcelSorter();
        System.out.println("start : " + parcelSorter.postalCodes(parcels, 0, parcels.length - 1));
        parcelSorter.quickSort(parcels, 0, parcels.length - 1);
        boolean parcelsSorted = true;
        for (int i = 1; i < parcels.length; i++) {
            parcelsSorted &= parcels[i - 1].getPostalCode() <= parcels[i].getPostalCode();
        }
        for (int i = 0; i < parcels.length; i++) System.out.println("  " + (i + 1) + ". " + parcels[i]);
        check("ParcelSorter.quickSort orders by postal code", parcelsSorted);
    }
}

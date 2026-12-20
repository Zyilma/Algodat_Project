package algodat.demo;

import static algodat.demo.Checks.check;
import static algodat.demo.Checks.section;
import static algodat.demo.Checks.throwsEx;

import algodat.linkedlist.CircularDoublyLinkedList;
import algodat.linkedlist.CircularSinglyLinkedList;
import algodat.linkedlist.DoubleNode;
import algodat.linkedlist.DoublyLinkedList;
import algodat.linkedlist.Node;
import algodat.linkedlist.SinglyLinkedList;
import algodat.oop.Film;
import algodat.oop.Lagu;
import algodat.oop.Playlist;
import java.util.NoSuchElementException;
import java.util.Scanner;

/** Demonstrates the four linked lists plus the original Lagu/Film playlist example. Run with {@code --interactive} for the original menu. */
public class LinkedListDemo {

    public static void main(String[] args) {
        if (args.length > 0 && args[0].equals("--interactive")) {
            interactive();
            return;
        }
        run();
        Checks.finish();
    }

    public static void run() {
        Checks.module("LinkedList");
        System.out.println("################ LINKED LIST DEMO ################");
        playlists();
        singly();
        circularSingly();
        doubly();
        circularDoubly();
    }

    // ---------- original Lagu / Film example (polymorphism over a linked list) ----------

    private static void playlists() {
        section("OOP: Lagu & Film playlists (originally LinkedList/Main.java)");
        Playlist lagu = new Lagu();
        lagu.tambah("Komang", "Raim Laode");
        lagu.tambah("Levitating", "Dua Lipa");
        lagu.tambah("Bernaung", "Feby Putri");
        System.out.println("=== DAFTAR PLAYLIST LAGU ===");
        lagu.tampilkanDaftar();
        lagu.putarSpesifik("levitating");      // case-insensitive, has a next song
        lagu.putarSpesifik("Bernaung");        // last item
        lagu.putarSpesifik("Tidak Ada");       // not found

        Playlist film = new Film();
        film.tambah("The Chronicles of Narnia: Prince Caspian", "High / Epic Fantasy");
        film.tambah("Tangled", "Disney / Princess / Kingdom");
        film.tambah("Train to Busan", "Horror / Action");
        System.out.println("\n=== DAFTAR WATCHLIST FILM ===");
        film.tampilkanDaftar();
        film.putarSpesifik("Tangled");
        film.putarSpesifik("Train to Busan");

        System.out.println("\nEmpty playlist:");
        new Lagu().tampilkanDaftar();
        new Film().putarSpesifik("Apa saja");

        check("Playlist keeps insertion order", lagu.get(0).getJudul().equals("Komang")
                && lagu.get(2).getJudul().equals("Bernaung") && lagu.getLength() == 3);
        check("Playlist is a non-circular SinglyLinkedList (tail.next == null)",
                lagu.getTail().getNext() == null && !lagu.isCircular());
    }

    // ---------- SinglyLinkedList ----------

    private static void singly() {
        section("SinglyLinkedList");
        SinglyLinkedList<Integer> l = new SinglyLinkedList<>();
        l.addLast(20);
        l.addLast(30);
        l.addFirst(10);
        l.insert(3, 40);
        l.insert(2, 25);
        l.printList();
        check("addFirst/addLast/insert give [10, 20, 25, 30, 40]", l.toString().equals("[10, 20, 25, 30, 40]"));
        check("get(2) == 25 and indexOf(40) == 4", l.get(2) == 25 && l.indexOf(40) == 4);
        check("set(1, 99) returns old value 20", l.set(1, 99) == 20 && l.get(1) == 99);
        check("remove(2) returns 25", l.remove(2) == 25);
        check("removeFirst() == 10, removeLast() == 40", l.removeFirst() == 10 && l.removeLast() == 40);
        l.printList();
        check("tail tracks last node after removals", l.getTail().getData() == 30
                && l.getTail().getNext() == null && l.getLength() == 2);
        check("get(5) throws IndexOutOfBoundsException", throwsEx(IndexOutOfBoundsException.class, () -> l.get(5)));
        check("insert(-1, x) throws IndexOutOfBoundsException",
                throwsEx(IndexOutOfBoundsException.class, () -> l.insert(-1, 1)));
        l.clear();
        l.printList();
        check("removeFirst on empty throws NoSuchElementException",
                throwsEx(NoSuchElementException.class, l::removeFirst));
        l.addLast(7);
        check("single element: head == tail", l.getHead() == l.getTail() && l.removeLast() == 7 && l.getHead() == null);
    }

    // ---------- CircularSinglyLinkedList ----------

    private static boolean circularOk(CircularSinglyLinkedList<Integer> l) {
        if (l.isEmpty()) return l.getHead() == null && l.getTail() == null;
        Node<Integer> cur = l.getHead();
        for (int i = 0; i < l.getLength(); i++) cur = cur.getNext();
        return l.getTail().getNext() == l.getHead() && cur == l.getHead();
    }

    private static void circularSingly() {
        section("CircularSinglyLinkedList (invariant: tail.next == head)");
        CircularSinglyLinkedList<Integer> l = new CircularSinglyLinkedList<>();
        boolean ok = circularOk(l);
        l.addFirst(2); ok &= circularOk(l);
        l.addLast(3); ok &= circularOk(l);
        l.addFirst(1); ok &= circularOk(l);
        l.insert(3, 4); ok &= circularOk(l);
        l.insert(1, 15); ok &= circularOk(l);
        l.printList();
        check("addFirst/addLast/insert give [1, 15, 2, 3, 4]", l.toString().equals("[1, 15, 2, 3, 4]"));
        l.set(1, 5); ok &= circularOk(l);
        check("remove(1) == 5, removeFirst() == 1, removeLast() == 4",
                l.remove(1) == 5 && l.removeFirst() == 1 && l.removeLast() == 4);
        ok &= circularOk(l);
        l.printList();
        check("tail.next == head after every operation", ok);
        check("indexOf(3) == 1 via do-while traversal", l.indexOf(3) == 1 && l.indexOf(42) == -1);
        l.removeFirst(); l.removeFirst();
        check("emptied list has null head/tail", circularOk(l) && l.isEmpty());
        l.addLast(9);
        check("single node points to itself", l.getHead().getNext() == l.getHead() && circularOk(l));
        check("copy constructor keeps the circle",
                circularOk(new CircularSinglyLinkedList<>(java.util.List.of(1, 2, 3))));
        check("removeLast on empty throws NoSuchElementException",
                throwsEx(NoSuchElementException.class, () -> new CircularSinglyLinkedList<Integer>().removeLast()));
    }

    // ---------- DoublyLinkedList ----------

    private static String reversed(String forward) {
        String[] parts = forward.substring(1, forward.length() - 1).split(", ");
        StringBuilder sb = new StringBuilder("[");
        for (int i = parts.length - 1; i >= 0; i--) {
            sb.append(parts[i]);
            if (i > 0) sb.append(", ");
        }
        return sb.append("]").toString();
    }

    private static void doubly() {
        section("DoublyLinkedList");
        DoublyLinkedList<String> l = new DoublyLinkedList<>();
        l.addLast("B");
        l.addLast("C");
        l.addFirst("A");
        l.insert(3, "E");
        l.insert(3, "D");
        l.printList();
        l.printReverse();
        check("forward order is [A, B, C, D, E]", l.toString().equals("[A, B, C, D, E]"));
        check("prev links give the exact reverse", l.toReverseString().equals(reversed(l.toString())));
        check("get(1) walks from head, get(4) from tail", l.get(1).equals("B") && l.get(4).equals("E"));
        check("set(2, \"c\") returns \"C\"", l.set(2, "c").equals("C") && l.get(2).equals("c"));
        check("remove(2) == \"c\"", l.remove(2).equals("c"));
        check("removeFirst == \"A\", removeLast == \"E\"", l.removeFirst().equals("A") && l.removeLast().equals("E"));
        l.printList();
        DoubleNode<String> h = l.getHead();
        DoubleNode<String> t = l.getTail();
        check("head.prev == null, tail.next == null", h.getPrev() == null && t.getNext() == null);
        check("[B, D] after removals", l.toString().equals("[B, D]") && l.toReverseString().equals("[D, B]"));
        check("get(2) throws IndexOutOfBoundsException", throwsEx(IndexOutOfBoundsException.class, () -> l.get(2)));
        l.clear();
        l.printList();
        l.printReverse();
        check("removeLast on empty throws NoSuchElementException",
                throwsEx(NoSuchElementException.class, l::removeLast));
    }

    // ---------- CircularDoublyLinkedList ----------

    private static boolean cdllOk(CircularDoublyLinkedList<Integer> l) {
        if (l.isEmpty()) return l.getHead() == null && l.getTail() == null;
        DoubleNode<Integer> fwd = l.getHead();
        DoubleNode<Integer> back = l.getHead();
        for (int i = 0; i < l.getLength(); i++) {
            fwd = fwd.getNext();
            back = back.getPrev();
        }
        return l.getTail().getNext() == l.getHead() && l.getHead().getPrev() == l.getTail()
                && fwd == l.getHead() && back == l.getHead();
    }

    private static void circularDoubly() {
        section("CircularDoublyLinkedList (invariants: tail.next == head and head.prev == tail)");
        CircularDoublyLinkedList<Integer> l = new CircularDoublyLinkedList<>();
        boolean ok = cdllOk(l);
        l.addLast(2); ok &= cdllOk(l);
        l.addFirst(1); ok &= cdllOk(l);
        l.addLast(4); ok &= cdllOk(l);
        l.insert(2, 3); ok &= cdllOk(l);
        l.insert(0, 0); ok &= cdllOk(l);
        l.insert(5, 5); ok &= cdllOk(l);
        l.printList();
        l.printReverse();
        check("order is [0, 1, 2, 3, 4, 5]", l.toString().equals("[0, 1, 2, 3, 4, 5]"));
        check("reverse walk via prev is [5, 4, 3, 2, 1, 0]", l.toReverseString().equals("[5, 4, 3, 2, 1, 0]"));
        check("get(1) from head and get(4) from tail", l.get(1) == 1 && l.get(4) == 4);
        l.set(3, 33); ok &= cdllOk(l);
        check("remove(3) == 33, removeFirst() == 0, removeLast() == 5",
                l.remove(3) == 33 && l.removeFirst() == 0 && l.removeLast() == 5);
        ok &= cdllOk(l);
        l.printList();
        check("both circular invariants hold after every operation", ok);
        l.removeFirst(); l.removeFirst(); l.removeFirst();
        check("emptied list has null head/tail", cdllOk(l) && l.isEmpty());
        l.addFirst(8);
        check("single node: next == prev == itself",
                l.getHead().getNext() == l.getHead() && l.getHead().getPrev() == l.getHead() && cdllOk(l));
        check("copy constructor keeps both links",
                cdllOk(new CircularDoublyLinkedList<>(java.util.List.of(1, 2, 3, 4))));
    }

    // ---------- original interactive menu ----------

    private static void interactive() {
        try (Scanner input = new Scanner(System.in)) {
            System.out.println("=== PILIH APLIKASI PEMUTAR ===");
            System.out.println("1. Pemutar Lagu");
            System.out.println("2. Pemutar Film");
            System.out.print("Pilih menu (1/2): ");
            int pilihan = input.nextInt();
            input.nextLine();
            Playlist playlist;
            String prompt;
            if (pilihan == 1) {
                playlist = new Lagu();
                playlist.tambah("Komang", "Raim Laode");
                playlist.tambah("Levitating", "Dua Lipa");
                playlist.tambah("Bernaung", "Feby Putri");
                prompt = "\nMasukkan judul lagu yang ingin diputar: ";
            } else if (pilihan == 2) {
                playlist = new Film();
                playlist.tambah("The Chronicles of Narnia: Prince Caspian", "High / Epic Fantasy");
                playlist.tambah("Tangled", "Disney / Princess / Kingdom");
                playlist.tambah("Train to Busan", "Horror / Action");
                prompt = "\nMasukkan judul film yang ingin diputar: ";
            } else {
                System.out.println("Pilihan tidak valid!");
                return;
            }
            playlist.tampilkanDaftar();
            System.out.print(prompt);
            playlist.putarSpesifik(input.nextLine());
        }
    }
}

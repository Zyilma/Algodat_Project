package algodat.oop;

import algodat.linkedlist.Node;
import algodat.linkedlist.SinglyLinkedList;

/**
 * Abstract playlist built on {@link SinglyLinkedList}: demonstrates inheritance, abstraction and
 * polymorphism. Subclasses decide how {@link #putarSpesifik(String)} reports the "next" item.
 */
public abstract class Playlist extends SinglyLinkedList<MediaItem> {

    /** Appends an item at the end of the list (O(1)). */
    public void tambah(String judul, String detail) {
        addLast(new MediaItem(judul, detail));
    }

    /** Prints every item with a running number. */
    public void tampilkanDaftar() {
        if (isEmpty()) {
            System.out.println("Playlist masih kosong.");
            return;
        }
        int no = 1;
        for (MediaItem item : this) {
            System.out.println(no + ". " + item);
            no++;
        }
    }

    /** Subclasses implement this, usually by delegating to {@link #putar(String, String, String)}. */
    public abstract void putarSpesifik(String judulCari);

    /**
     * Case-insensitive search for {@code judulCari}; prints it and the item that follows it.
     *
     * @param jenis  noun used in the "not found" message ("Lagu", "Film")
     * @param label  caption of the next-item line ("LAGU BERIKUTNYA", "FILM BERIKUTNYA")
     */
    protected void putar(String judulCari, String jenis, String label) {
        if (isEmpty()) {
            System.out.println("Playlist kosong!");
            return;
        }
        for (Node<MediaItem> cur = getHead(); cur != null; cur = cur.getNext()) {
            MediaItem item = cur.getData();
            if (item.getJudul().equalsIgnoreCase(judulCari)) {
                System.out.println("\n========================================");
                System.out.println("SEDANG DIPUTAR : " + item.getJudul() + " - " + item.getDetail());
                Node<MediaItem> next = cur.getNext();
                if (next != null) {
                    System.out.println(label + " : " + next.getData().getJudul()
                            + " - " + next.getData().getDetail());
                } else {
                    System.out.println(label + " : (Tidak ada, playlist habis)");
                }
                System.out.println("========================================");
                return;
            }
        }
        System.out.println(jenis + " dengan judul '" + judulCari + "' tidak ditemukan dalam playlist.");
    }
}

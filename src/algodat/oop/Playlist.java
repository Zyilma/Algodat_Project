package algodat.oop;

import algodat.linkedlist.Node;
import algodat.linkedlist.SinglyLinkedList;

public abstract class Playlist extends SinglyLinkedList<MediaItem> {

    public void tambah(String judul, String detail) {
        addLast(new MediaItem(judul, detail));
    }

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

    public abstract void putarSpesifik(String judulCari);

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

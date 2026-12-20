package algodat.tree;

import java.util.LinkedList;
import java.util.Queue;

public class PerpustakaanHeapTree {

    // ===================== Class Buku =====================
    static class Buku {
        String kode;
        String judul;
        String penulis;
        int tahun;

        Buku(String kode, String judul, String penulis, int tahun) {
            this.kode = kode;
            this.judul = judul;
            this.penulis = penulis;
            this.tahun = tahun;
        }

        @Override
        public String toString() {
            return "[" + kode + "] " + judul + " - " + penulis + " (" + tahun + ")";
        }
    }

    // ===================== Min Heap =====================
    static class MinHeap {
        private Buku[] data;
        private int size;

        MinHeap(int kapasitas) {
            data = new Buku[kapasitas];
            size = 0;
        }

        // Urutan prioritas: tahun terbit lebih kecil = lebih tinggi. Jika sama, urut judul.
        private int compare(Buku a, Buku b) {
            if (a.tahun != b.tahun) return Integer.compare(a.tahun, b.tahun);
            return a.judul.compareToIgnoreCase(b.judul);
        }

        private void swap(int i, int j) {
            Buku temp = data[i];
            data[i] = data[j];
            data[j] = temp;
        }

        // ---------- Insert (heapify up) ----------
        public void insert(Buku buku) {
            if (size == data.length) {
                System.out.println("Heap penuh!");
                return;
            }
            data[size] = buku;
            int i = size;
            size++;

            while (i > 0 && compare(data[i], data[(i - 1) / 2]) < 0) {
                swap(i, (i - 1) / 2);
                i = (i - 1) / 2;
            }
        }

        // ---------- Extract Min (heapify down) ----------
        public Buku extractMin() {
            if (size == 0) return null;
            Buku min = data[0];
            data[0] = data[size - 1];
            data[size - 1] = null;
            size--;

            int i = 0;
            while (true) {
                int kiri = 2 * i + 1;
                int kanan = 2 * i + 2;
                int terkecil = i;

                if (kiri < size && compare(data[kiri], data[terkecil]) < 0) terkecil = kiri;
                if (kanan < size && compare(data[kanan], data[terkecil]) < 0) terkecil = kanan;
                if (terkecil == i) break;

                swap(i, terkecil);
                i = terkecil;
            }
            return min;
        }

        // ===================== TRAVERSAL =====================

        // PreOrder: Root -> Kiri -> Kanan
        public void preOrder() {
            System.out.println("=== PreOrder (Root -> Kiri -> Kanan) ===");
            preOrder(0);
            System.out.println();
        }

        private void preOrder(int i) {
            if (i >= size) return;
            System.out.println(data[i]);
            preOrder(2 * i + 1);
            preOrder(2 * i + 2);
        }

        // InOrder: Kiri -> Root -> Kanan
        public void inOrder() {
            System.out.println("=== InOrder (Kiri -> Root -> Kanan) ===");
            inOrder(0);
            System.out.println();
        }

        private void inOrder(int i) {
            if (i >= size) return;
            inOrder(2 * i + 1);
            System.out.println(data[i]);
            inOrder(2 * i + 2);
        }

        // PostOrder: Kiri -> Kanan -> Root
        public void postOrder() {
            System.out.println("=== PostOrder (Kiri -> Kanan -> Root) ===");
            postOrder(0);
            System.out.println();
        }

        private void postOrder(int i) {
            if (i >= size) return;
            postOrder(2 * i + 1);
            postOrder(2 * i + 2);
            System.out.println(data[i]);
        }

        // Level Order: per level (Breadth First) menggunakan Queue
        public void levelOrder() {
            System.out.println("=== Level Order (per level) ===");
            if (size == 0) {
                System.out.println("Heap kosong.\n");
                return;
            }

            Queue<Integer> antrian = new LinkedList<>();
            antrian.add(0);
            int level = 0;

            while (!antrian.isEmpty()) {
                int jumlahNode = antrian.size();
                System.out.println("Level " + level + ":");

                for (int n = 0; n < jumlahNode; n++) {
                    int i = antrian.poll();
                    System.out.println("  " + data[i]);

                    int kiri = 2 * i + 1;
                    int kanan = 2 * i + 2;
                    if (kiri < size) antrian.add(kiri);
                    if (kanan < size) antrian.add(kanan);
                }
                level++;
            }
            System.out.println();
        }
        
        public void tampilArray() {
            System.out.println("=== Isi Array Heap ===");
            for (int i = 0; i < size; i++) {
                System.out.println("index " + i + " : " + data[i]);
            }
            System.out.println();
        }
    }

    // ===================== Main =====================
    /** Runs the original library min-heap demo (books ordered by publication year). */
    public static void demo() {
        MinHeap heap = new MinHeap(20);

        heap.insert(new Buku("B001", "Laskar Pelangi", "Andrea Hirata", 2005));
        heap.insert(new Buku("B002", "Bumi Manusia", "Pramoedya Ananta Toer", 1980));
        heap.insert(new Buku("B003", "Negeri 5 Menara", "Ahmad Fuadi", 2009));
        heap.insert(new Buku("B004", "Laut Bercerita", "Leila S. Chudori", 2017));
        heap.insert(new Buku("B005", "Siti Nurbaya", "Marah Rusli", 1922));
        heap.insert(new Buku("B006", "Cantik Itu Luka", "Eka Kurniawan", 2002));
        heap.insert(new Buku("B007", "Ronggeng Dukuh Paruk", "Ahmad Tohari", 1982));
        heap.insert(new Buku("B008", "Pulang", "Tere Liye", 2015));

        heap.tampilArray();
        heap.preOrder();
        heap.inOrder();
        heap.postOrder();
        heap.levelOrder();
    }
}

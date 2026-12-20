package algodat.oop;

/** A song playlist. */
public class Lagu extends Playlist {
    @Override
    public void putarSpesifik(String judulCari) {
        putar(judulCari, "Lagu", "LAGU BERIKUTNYA   ");
    }
}

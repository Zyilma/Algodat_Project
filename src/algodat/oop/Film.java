package algodat.oop;

/** A film watchlist. */
public class Film extends Playlist {
    @Override
    public void putarSpesifik(String judulCari) {
        putar(judulCari, "Film", "FILM BERIKUTNYA   ");
    }
}

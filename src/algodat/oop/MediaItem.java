package algodat.oop;

/** One entry of a {@link Playlist}: a title plus a detail (artist, genre, ...). */
public class MediaItem implements Comparable<MediaItem> {
    private final String judul;
    private final String detail;

    public MediaItem(String judul, String detail) {
        this.judul = judul;
        this.detail = detail;
    }

    public String getJudul() { return judul; }
    public String getDetail() { return detail; }

    @Override
    public int compareTo(MediaItem other) {
        return judul.compareToIgnoreCase(other.judul);
    }

    @Override
    public String toString() {
        return judul + " (" + detail + ")";
    }
}

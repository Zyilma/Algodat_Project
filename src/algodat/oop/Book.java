package algodat.oop;

/** Library book, ordered by call number (Dewey-style string). */
public class Book implements Comparable<Book> {
    private final String title;
    private final String callNumber;

    public Book(String title, String callNumber) {
        this.title = title;
        this.callNumber = callNumber;
    }

    public String getTitle() { return title; }
    public String getCallNumber() { return callNumber; }

    @Override
    public int compareTo(Book other) {
        return callNumber.compareTo(other.callNumber);
    }

    @Override
    public String toString() {
        return callNumber + " - " + title;
    }
}

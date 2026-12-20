package algodat.oop;

/** Expedition parcel, ordered by postal code. */
public class Parcel implements Comparable<Parcel> {
    private final String receiver;
    private final String city;
    private final int postalCode;

    public Parcel(String receiver, String city, int postalCode) {
        this.receiver = receiver;
        this.city = city;
        this.postalCode = postalCode;
    }

    public String getReceiver() { return receiver; }
    public String getCity() { return city; }
    public int getPostalCode() { return postalCode; }

    @Override
    public int compareTo(Parcel other) {
        return Integer.compare(postalCode, other.postalCode);
    }

    @Override
    public String toString() {
        return postalCode + " " + city + " - " + receiver;
    }
}

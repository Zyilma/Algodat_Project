package algodat.sorting;

import algodat.oop.Parcel;

/** Original array-based quick sort over {@link Parcel}s (by postal code), with a per-pivot trace. */
public class ParcelSorter {
    // ===== QUICK SORT =====
    public void quickSort(Parcel[] parcels, int low, int high) {
        if (low < high) {
            int p = partition(parcels, low, high);
            System.out.println("pivot " + parcels[p].getPostalCode() + " : "
                    + postalCodes(parcels, 0, parcels.length - 1));
            quickSort(parcels, low, p - 1);
            quickSort(parcels, p + 1, high);
        }
    }

    private int partition(Parcel[] parcels, int low, int high) {
        int pivot = parcels[low].getPostalCode();
        int i = low + 1;
        int j = high;
        while (i <= j) {
            while (i <= j && parcels[i].getPostalCode() <= pivot) i++;
            while (i <= j && parcels[j].getPostalCode() > pivot) j--;
            if (i < j) swap(parcels, i, j);
        }
        swap(parcels, low, j);
        return j;
    }

    private void swap(Parcel[] parcels, int x, int y) {
        Parcel temp = parcels[x];
        parcels[x] = parcels[y];
        parcels[y] = temp;
    }

    public String postalCodes(Parcel[] parcels, int from, int to) {
        StringBuilder text = new StringBuilder();
        for (int i = from; i <= to; i++) {
            text.append(parcels[i].getPostalCode()).append(' ');
        }
        return text.toString().trim();
    }
}

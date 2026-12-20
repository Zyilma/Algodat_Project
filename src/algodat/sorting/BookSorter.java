package algodat.sorting;

import algodat.oop.Book;

/** Original array-based merge sort over {@link Book}s (by call number), with a per-merge trace. */
public class BookSorter {
    // ===== MERGE SORT =====
    public void mergeSort(Book[] books, int left, int right) {
        if (left < right) {
            int middle = (left + right) / 2;
            mergeSort(books, left, middle);
            mergeSort(books, middle + 1, right);
            merge(books, left, middle, right);
            System.out.println("merge [" + left + ".." + right + "] : "
                    + callNumbers(books, left, right));
        }
    }

    private void merge(Book[] books, int left, int middle, int right) {
        Book[] temp = new Book[right - left + 1];
        int i = left;
        int j = middle + 1;
        int k = 0;
        while (i <= middle && j <= right) {
            if (books[i].getCallNumber().compareTo(books[j].getCallNumber()) <= 0) {
                temp[k] = books[i];
                i++;
            } else {
                temp[k] = books[j];
                j++;
            }
            k++;
        }
        while (i <= middle) { temp[k] = books[i]; i++; k++; }
        while (j <= right) { temp[k] = books[j]; j++; k++; }
        for (k = 0; k < temp.length; k++) {
            books[left + k] = temp[k];
        }
    }

    public String callNumbers(Book[] books, int from, int to) {
        StringBuilder text = new StringBuilder();
        for (int i = from; i <= to; i++) {
            text.append(books[i].getCallNumber()).append(' ');
        }
        return text.toString().trim();
    }
}

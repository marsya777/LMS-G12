package lms.sorting;

import lms.model.Book;
import java.util.List;

/**
 * OWNER: Member 3.
 * Sort key: title (ascending, case-insensitive). Both methods must return a NEW sorted
 * array/list and leave the input untouched, so you can demo both on the same data.
 * Suggested: Insertion Sort (simple, O(n^2)) and Merge Sort (O(n log n)).
 * TODO: write your own algorithms - do NOT use Collections.sort / Arrays.sort.
 */
public class BookSorter {

    private static int compareTitles(Book a, Book b) {
        String titleA = (a == null || a.getTitle() == null) ? "" : a.getTitle().trim();
        String titleB = (b == null || b.getTitle() == null) ? "" : b.getTitle().trim();
        return titleA.compareToIgnoreCase(titleB);
    }

    private static Book[] copyListToArray(List<Book> books) {
        if (books == null || books.isEmpty()) {
            return new Book[0];
        }
        Book[] copy = new Book[books.size()];
        for (int i = 0; i < books.size(); i++) {
            copy[i] = books.get(i);
        }
        return copy;
    }

    public static Book[] insertionSortByTitle(List<Book> books) {
        Book[] arr = copyListToArray(books);
        for (int i = 1; i < arr.length; i++) {
            Book key = arr[i];
            int j = i-1;
            while (j >= 0 && compareTitles(arr[j], key) > 0) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
        return arr;
    }

    public static Book[] quickSortByTitle(List<Book> books) {
        Book[] arr = copyListToArray(books);
        if (arr.length <= 1) {
            return arr;
        }
        quickSort(arr, 0, arr.length - 1);
        return arr;
    }

    private static void quickSort(Book[] arr, int low, int high) {
        if (low >= high) {
            return;
        }
        int pivotIndex = partition(arr, low, high);
        quickSort(arr, low, pivotIndex - 1);
        quickSort(arr, pivotIndex + 1, high);
    }

    private static int partition(Book[] arr, int low, int high) {
        Book pivot = arr[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (compareTitles(arr[j], pivot) <= 0) {
                i++;
                Book temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        Book temp = arr[i + 1];
        arr[i+ 1] = arr[high];
        arr[high] = temp;
        return i + 1;
    }
}

package lms.sorting;

import lms.model.Book;

/**
 * OWNER: Member 3.
 * Binary Search by title. PRECONDITION: array is sorted by title (ascending, same
 * comparison rule as BookSorter). Returns index, or -1 if not found.
 */
public class BookSearcher {
    public static int binarySearchByTitle(Book[] sortedBooks, String title) {
        if (sortedBooks == null || sortedBooks.length == 0 || title == null) {
            return -1;
        }

        String target = title.trim();
        if (target.isEmpty()) {
            return -1;
        }

        int low = 0;
        int high = sortedBooks.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            Book midBook = sortedBooks[mid];
            String midTitle = (midBook == null || midBook.getTitle() == null) ? "" : midBook.getTitle().trim();

            int cmp = midTitle.compareToIgnoreCase(target);
            if (cmp == 0) {
                return mid;
            }
            else if (cmp < 0) {
                low = mid + 1;
            }
            else {
                high = mid - 1;
            }
        }
        return -1;
    }
}

package library;

/**
 * Custom checked exception: thrown when an item is already on loan
 * or is reference-only and cannot leave the library.
 */
public class ItemNotAvailableException extends Exception {

    public ItemNotAvailableException(String message) {
        super(message);
    }
}

package library;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Encapsulation: fields are private and only change through methods
 * that keep the record valid.
 */
public class Member {

    public static final int MAX_ITEMS = 3;

    private final int memberId;
    private final String name;
    private final List<LibraryItem> borrowedItems = new ArrayList<>();
    private double totalFinesPaid;

    public Member(int memberId, String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Member name is required");
        }
        this.memberId = memberId;
        this.name = name;
    }

    public boolean canBorrow() {
        return borrowedItems.size() < MAX_ITEMS;
    }

    void addItem(LibraryItem item) {
        borrowedItems.add(item);
    }

    void removeItem(LibraryItem item) {
        borrowedItems.remove(item);
    }

    void addFine(double fine) {
        if (fine < 0) {
            throw new IllegalArgumentException("Fine cannot be negative");
        }
        totalFinesPaid += fine;
    }

    public int getMemberId() {
        return memberId;
    }

    public String getName() {
        return name;
    }

    /** Read-only view so callers cannot change the list directly. */
    public List<LibraryItem> getBorrowedItems() {
        return Collections.unmodifiableList(borrowedItems);
    }

    public double getTotalFinesPaid() {
        return totalFinesPaid;
    }

    @Override
    public String toString() {
        return String.format("Member %d: %s (items: %d, fines paid: Rs %.2f)",
                memberId, name, borrowedItems.size(), totalFinesPaid);
    }
}

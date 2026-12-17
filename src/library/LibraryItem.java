package library;

/**
 * Abstraction: the common base for everything the library holds.
 * Subclasses decide their own loan period and fine rules (polymorphism).
 */
public abstract class LibraryItem {

    private final int id;
    private final String title;
    private final int year;
    private boolean available = true;

    protected LibraryItem(int id, String title, int year) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title is required");
        }
        this.id = id;
        this.title = title;
        this.year = year;
    }

    /** Number of days the item may be kept before a fine starts. */
    public abstract int getLoanDays();

    /** Fine charged per late day, in rupees. */
    public abstract double getFinePerDay();

    /** Short label used when printing the catalogue. */
    public abstract String getType();

    /** Default fine rule; subclasses may override it (e.g. to add a cap). */
    public double calculateFine(int daysKept) {
        int lateDays = daysKept - getLoanDays();
        return lateDays > 0 ? lateDays * getFinePerDay() : 0.0;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public int getYear() {
        return year;
    }

    public boolean isAvailable() {
        return available;
    }

    protected void setAvailable(boolean available) {
        this.available = available;
    }

    @Override
    public String toString() {
        return String.format("[%d] %-9s %-40s %d  %s",
                id, getType(), title, year, available ? "available" : "on loan");
    }
}

package library;

/**
 * Inheritance + interface: a Book is a LibraryItem that can be borrowed,
 * unless it is marked reference-only.
 */
public class Book extends LibraryItem implements Borrowable {

    private final String author;
    private final boolean referenceOnly;
    private Member borrower;

    public Book(int id, String title, String author, int year, boolean referenceOnly) {
        super(id, title, year);
        this.author = author;
        this.referenceOnly = referenceOnly;
    }

    public Book(int id, String title, String author, int year) {
        this(id, title, author, year, false);
    }

    @Override
    public int getLoanDays() {
        return 14;
    }

    @Override
    public double getFinePerDay() {
        return 2.0;
    }

    @Override
    public String getType() {
        return referenceOnly ? "Reference" : "Book";
    }

    @Override
    public void borrow(Member member) throws ItemNotAvailableException {
        if (referenceOnly) {
            throw new ItemNotAvailableException("'" + getTitle() + "' is reference-only and cannot be borrowed");
        }
        if (!isAvailable()) {
            throw new ItemNotAvailableException("'" + getTitle() + "' is already on loan to " + borrower.getName());
        }
        if (!member.canBorrow()) {
            throw new ItemNotAvailableException(member.getName() + " already has "
                    + Member.MAX_ITEMS + " items on loan");
        }
        borrower = member;
        member.addItem(this);
        setAvailable(false);
    }

    @Override
    public double returnItem(int daysKept) {
        if (borrower == null) {
            throw new IllegalStateException("'" + getTitle() + "' is not on loan");
        }
        double fine = calculateFine(daysKept);
        borrower.addFine(fine);
        borrower.removeItem(this);
        borrower = null;
        setAvailable(true);
        return fine;
    }

    @Override
    public Member getBorrower() {
        return borrower;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isReferenceOnly() {
        return referenceOnly;
    }

    @Override
    public String toString() {
        return super.toString() + "  by " + author;
    }
}

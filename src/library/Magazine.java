package library;

/**
 * A Magazine overrides the loan and fine rules of LibraryItem:
 * shorter loan, higher daily fine, but the fine is capped.
 */
public class Magazine extends LibraryItem implements Borrowable {

    private static final double MAX_FINE = 50.0;

    private final int issueNumber;
    private Member borrower;

    public Magazine(int id, String title, int issueNumber, int year) {
        super(id, title, year);
        this.issueNumber = issueNumber;
    }

    @Override
    public int getLoanDays() {
        return 7;
    }

    @Override
    public double getFinePerDay() {
        return 5.0;
    }

    @Override
    public String getType() {
        return "Magazine";
    }

    /** Overrides the default rule to cap the fine. */
    @Override
    public double calculateFine(int daysKept) {
        return Math.min(super.calculateFine(daysKept), MAX_FINE);
    }

    @Override
    public void borrow(Member member) throws ItemNotAvailableException {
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

    public int getIssueNumber() {
        return issueNumber;
    }

    @Override
    public String toString() {
        return super.toString() + "  issue #" + issueNumber;
    }
}

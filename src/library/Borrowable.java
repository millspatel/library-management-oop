package library;

/**
 * Interface: a contract for items that can be lent out.
 */
public interface Borrowable {

    void borrow(Member member) throws ItemNotAvailableException;

    /**
     * Returns the item and gives back the late fine.
     *
     * @param daysKept how many days the member kept the item
     * @return the fine in rupees (0 if returned on time)
     */
    double returnItem(int daysKept);

    Member getBorrower();
}

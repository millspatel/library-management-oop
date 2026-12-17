package library;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Holds the catalogue and members. search(...) is overloaded
 * (compile-time polymorphism).
 */
public class Library {

    private final Map<Integer, LibraryItem> items = new HashMap<>();
    private final Map<Integer, Member> members = new HashMap<>();

    public void addItem(LibraryItem item) {
        if (items.putIfAbsent(item.getId(), item) != null) {
            throw new IllegalArgumentException("Item id " + item.getId() + " already exists");
        }
    }

    public void addMember(Member member) {
        if (members.putIfAbsent(member.getMemberId(), member) != null) {
            throw new IllegalArgumentException("Member id " + member.getMemberId() + " already exists");
        }
    }

    /** Search by id. */
    public Optional<LibraryItem> search(int id) {
        return Optional.ofNullable(items.get(id));
    }

    /** Search by part of the title, ignoring case. */
    public List<LibraryItem> search(String titlePart) {
        String needle = titlePart.toLowerCase();
        List<LibraryItem> result = new ArrayList<>();
        for (LibraryItem item : items.values()) {
            if (item.getTitle().toLowerCase().contains(needle)) {
                result.add(item);
            }
        }
        return result;
    }

    /** Search books by author, optionally only the ones on the shelf. */
    public List<Book> search(String author, boolean onlyAvailable) {
        List<Book> result = new ArrayList<>();
        for (LibraryItem item : items.values()) {
            if (item instanceof Book) {
                Book book = (Book) item;
                if (book.getAuthor().equalsIgnoreCase(author)
                        && (!onlyAvailable || book.isAvailable())) {
                    result.add(book);
                }
            }
        }
        return result;
    }

    public void borrow(int itemId, int memberId) throws ItemNotAvailableException {
        LibraryItem item = requireItem(itemId);
        Member member = requireMember(memberId);
        if (!(item instanceof Borrowable)) {
            throw new ItemNotAvailableException("'" + item.getTitle() + "' cannot be borrowed");
        }
        ((Borrowable) item).borrow(member);
    }

    public double returnItem(int itemId, int daysKept) {
        LibraryItem item = requireItem(itemId);
        if (!(item instanceof Borrowable)) {
            throw new IllegalArgumentException("'" + item.getTitle() + "' cannot be returned");
        }
        return ((Borrowable) item).returnItem(daysKept);
    }

    public List<LibraryItem> getAllItems() {
        List<LibraryItem> list = new ArrayList<>(items.values());
        list.sort((a, b) -> Integer.compare(a.getId(), b.getId()));
        return list;
    }

    public Member getMember(int memberId) {
        return requireMember(memberId);
    }

    private LibraryItem requireItem(int id) {
        LibraryItem item = items.get(id);
        if (item == null) {
            throw new IllegalArgumentException("No item with id " + id);
        }
        return item;
    }

    private Member requireMember(int id) {
        Member member = members.get(id);
        if (member == null) {
            throw new IllegalArgumentException("No member with id " + id);
        }
        return member;
    }
}

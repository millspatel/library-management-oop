package library;

import java.util.List;
import java.util.Scanner;

/**
 * Console menu for the library. Run with "demo" as an argument to see
 * a scripted walk-through instead.
 */
public class Main {

    public static void main(String[] args) {
        Library library = seed();
        if (args.length > 0 && args[0].equalsIgnoreCase("demo")) {
            runDemo(library);
        } else {
            runMenu(library);
        }
    }

    private static Library seed() {
        Library library = new Library();
        library.addItem(new Book(1, "Effective Java", "Joshua Bloch", 2018));
        library.addItem(new Book(2, "Head First Java", "Kathy Sierra", 2005));
        library.addItem(new Book(3, "Introduction to Algorithms", "Thomas Cormen", 2009, true));
        library.addItem(new Book(4, "Database System Concepts", "Abraham Silberschatz", 2019));
        library.addItem(new Magazine(5, "Digit", 112, 2026));
        library.addItem(new Magazine(6, "Java Magazine", 48, 2026));

        library.addMember(new Member(101, "Aarav Shah"));
        library.addMember(new Member(102, "Diya Mehta"));
        return library;
    }

    private static void runDemo(Library library) {
        System.out.println("=== Catalogue ===");
        library.getAllItems().forEach(System.out::println);

        System.out.println("\n=== Borrowing ===");
        tryBorrow(library, 1, 101);   // ok
        tryBorrow(library, 5, 101);   // ok
        tryBorrow(library, 1, 102);   // already on loan
        tryBorrow(library, 3, 102);   // reference-only

        System.out.println("\n=== Returning ===");
        System.out.printf("Book returned after 20 days, fine: Rs %.2f%n", library.returnItem(1, 20));
        System.out.printf("Magazine returned after 30 days, fine: Rs %.2f (capped)%n", library.returnItem(5, 30));

        System.out.println("\n=== Search ===");
        System.out.println("By id 4:          " + library.search(4).map(LibraryItem::getTitle).orElse("not found"));
        System.out.println("Title has 'java': " + titles(library.search("java")));
        System.out.println("By Kathy Sierra:  " + titles(library.search("Kathy Sierra", true)));

        System.out.println("\n" + library.getMember(101));
    }

    private static void runMenu(Library library) {
        Scanner in = new Scanner(System.in);
        while (true) {
            System.out.println("\n1) List items  2) Borrow  3) Return  4) Search title  5) Member info  0) Exit");
            System.out.print("> ");
            String choice = in.nextLine().trim();
            try {
                switch (choice) {
                    case "1":
                        library.getAllItems().forEach(System.out::println);
                        break;
                    case "2":
                        tryBorrow(library, readInt(in, "Item id: "), readInt(in, "Member id: "));
                        break;
                    case "3":
                        double fine = library.returnItem(readInt(in, "Item id: "), readInt(in, "Days kept: "));
                        System.out.printf("Returned. Fine: Rs %.2f%n", fine);
                        break;
                    case "4":
                        System.out.print("Title contains: ");
                        library.search(in.nextLine()).forEach(System.out::println);
                        break;
                    case "5":
                        System.out.println(library.getMember(readInt(in, "Member id: ")));
                        break;
                    case "0":
                        return;
                    default:
                        System.out.println("Unknown option");
                }
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void tryBorrow(Library library, int itemId, int memberId) {
        try {
            library.borrow(itemId, memberId);
            System.out.println("Item " + itemId + " borrowed by member " + memberId);
        } catch (ItemNotAvailableException e) {
            System.out.println("Cannot borrow: " + e.getMessage());
        }
    }

    private static int readInt(Scanner in, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(in.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number");
            }
        }
    }

    private static String titles(List<? extends LibraryItem> items) {
        StringBuilder sb = new StringBuilder();
        for (LibraryItem item : items) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(item.getTitle());
        }
        return sb.toString();
    }
}

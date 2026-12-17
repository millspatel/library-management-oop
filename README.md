# Library Management System (Java, OOP)

A console library system in plain Java that uses all four OOP pillars.

## OOP concepts used

| Concept | Where |
|---|---|
| **Abstraction** | `LibraryItem` is an abstract class with abstract `getLoanDays()`, `getFinePerDay()`, `getType()` |
| **Interface** | `Borrowable` defines `borrow()`, `returnItem()`, `getBorrower()` |
| **Inheritance** | `Book` and `Magazine` extend `LibraryItem` and implement `Borrowable` |
| **Polymorphism (overriding)** | Each subclass has its own loan and fine rules; `Magazine` overrides `calculateFine()` to cap the fine at Rs 50 |
| **Polymorphism (overloading)** | `Library.search(int id)`, `search(String title)`, `search(String author, boolean onlyAvailable)` |
| **Encapsulation** | `Member` keeps its fields private and returns a read-only list of borrowed items |
| **Custom checked exception** | `ItemNotAvailableException` for items already on loan, reference-only books, or members at their limit |

## Rules

| Item | Loan period | Fine per late day | Notes |
|---|---|---|---|
| Book | 14 days | Rs 2 | Reference books cannot be borrowed |
| Magazine | 7 days | Rs 5 | Fine capped at Rs 50 |

A member can hold at most 3 items at a time.

## Run

Needs JDK 11 or newer.

```bash
javac -d out src/library/*.java
java -cp out library.Main demo   # scripted walk-through
java -cp out library.Main        # interactive menu
```

## Sample output (`demo`)

```
=== Borrowing ===
Item 1 borrowed by member 101
Item 5 borrowed by member 101
Cannot borrow: 'Effective Java' is already on loan to Aarav Shah
Cannot borrow: 'Introduction to Algorithms' is reference-only and cannot be borrowed

=== Returning ===
Book returned after 20 days, fine: Rs 12.00
Magazine returned after 30 days, fine: Rs 50.00 (capped)
```

## Structure

```
src/library/
├── LibraryItem.java              abstract base class
├── Borrowable.java               interface
├── Book.java                     LibraryItem + Borrowable
├── Magazine.java                 LibraryItem + Borrowable, capped fine
├── Member.java                   encapsulated member record
├── ItemNotAvailableException.java custom checked exception
├── Library.java                  catalogue, overloaded search
└── Main.java                     menu and demo
```

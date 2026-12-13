package unit03;

import java.util.ArrayList;
import java.util.List;

/**
 * P14 - Real world: library management system.
 * Combines classes, encapsulation, an abstract class, inheritance, an interface and polymorphism.
 *
 * Rules: students borrow up to 3 items for 14 days, faculty up to 10 items for 60 days.
 * Late fine: books Rs. 2/day, DVDs Rs. 10/day.
 *
 * @author sandeeprsuthar
 */
public class P14_LibraryManagement {

    interface Fineable { int finePerDay(); }

    static abstract class Item implements Fineable {
        final String code, title;
        private Member borrowedBy;
        Item(String code, String title) { this.code = code; this.title = title; }
        boolean isAvailable() { return borrowedBy == null; }
        void issueTo(Member m) { borrowedBy = m; }
        void giveBack() { borrowedBy = null; }
        abstract String kind();
        @Override public String toString() { return kind() + " " + code + " '" + title + "'" + (isAvailable() ? "" : " (with " + borrowedBy.name + ")"); }
    }

    static class Book extends Item {
        final String author;
        Book(String code, String title, String author) { super(code, title); this.author = author; }
        String kind() { return "Book"; }
        public int finePerDay() { return 2; }
    }

    static class Dvd extends Item {
        Dvd(String code, String title) { super(code, title); }
        String kind() { return "DVD"; }
        public int finePerDay() { return 10; }
    }

    static abstract class Member {
        final String name;
        final List<Item> borrowed = new ArrayList<>();
        Member(String name) { this.name = name; }
        abstract int maxItems();
        abstract int loanDays();
    }

    static class StudentMember extends Member {
        StudentMember(String name) { super(name); }
        int maxItems() { return 3; }
        int loanDays() { return 14; }
    }

    static class FacultyMember extends Member {
        FacultyMember(String name) { super(name); }
        int maxItems() { return 10; }
        int loanDays() { return 60; }
    }

    static class Library {
        private final List<Item> catalog = new ArrayList<>();
        void add(Item i) { catalog.add(i); }

        void issue(String code, Member m) {
            Item item = find(code);
            String result;
            if (item == null) result = "no such item";
            else if (!item.isAvailable()) result = "already issued";
            else if (m.borrowed.size() >= m.maxItems()) result = "limit of " + m.maxItems() + " reached";
            else { item.issueTo(m); m.borrowed.add(item); result = "issued for " + m.loanDays() + " days"; }
            System.out.println("  issue " + code + " to " + m.name + ": " + result);
        }

        void returnItem(String code, Member m, int daysKept) {
            Item item = find(code);
            int late = Math.max(0, daysKept - m.loanDays());
            int fine = late * item.finePerDay();                       // polymorphic fine rate
            item.giveBack();
            m.borrowed.remove(item);
            System.out.println("  return " + code + " by " + m.name + " after " + daysKept + " days: "
                    + (fine == 0 ? "no fine" : late + " days late, fine Rs. " + fine));
        }

        Item find(String code) {
            for (Item i : catalog) if (i.code.equals(code)) return i;
            return null;
        }

        void report() { for (Item i : catalog) System.out.println("  " + i); }
    }

    public static void main(String[] args) {
        Library lib = new Library();
        lib.add(new Book("B1", "Java: The Complete Reference", "Herbert Schildt"));
        lib.add(new Book("B2", "Introduction to Java Programming", "Y. Daniel Liang"));
        lib.add(new Book("B3", "Head First Java", "Kathy Sierra"));
        lib.add(new Book("B4", "Clean Code", "Robert C. Martin"));
        lib.add(new Dvd("D1", "Java Lab Video Lectures"));

        Member asha = new StudentMember("Asha");
        Member drShah = new FacultyMember("Dr. Shah");

        System.out.println("Transactions:");
        lib.issue("B1", asha);
        lib.issue("B2", asha);
        lib.issue("D1", asha);
        lib.issue("B3", asha);                  // 4th item for a student
        lib.issue("B1", drShah);                // already issued
        lib.issue("B3", drShah);
        lib.issue("X9", drShah);

        System.out.println("\nCatalog now:");
        lib.report();

        System.out.println("\nReturns:");
        lib.returnItem("B1", asha, 10);
        lib.returnItem("D1", asha, 20);
        lib.returnItem("B3", drShah, 75);
        System.out.println("\nAsha now has " + asha.borrowed.size() + " item(s): " + asha.borrowed);
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit03.P14_LibraryManagement
--------------------------------------------------------------------------------
Transactions:
  issue B1 to Asha: issued for 14 days
  issue B2 to Asha: issued for 14 days
  issue D1 to Asha: issued for 14 days
  issue B3 to Asha: limit of 3 reached
  issue B1 to Dr. Shah: already issued
  issue B3 to Dr. Shah: issued for 60 days
  issue X9 to Dr. Shah: no such item

Catalog now:
  Book B1 'Java: The Complete Reference' (with Asha)
  Book B2 'Introduction to Java Programming' (with Asha)
  Book B3 'Head First Java' (with Dr. Shah)
  Book B4 'Clean Code'
  DVD D1 'Java Lab Video Lectures' (with Asha)

Returns:
  return B1 by Asha after 10 days: no fine
  return D1 by Asha after 20 days: 6 days late, fine Rs. 60
  return B3 by Dr. Shah after 75 days: 15 days late, fine Rs. 30

Asha now has 1 item(s): [Book B2 'Introduction to Java Programming' (with Asha)]
*/

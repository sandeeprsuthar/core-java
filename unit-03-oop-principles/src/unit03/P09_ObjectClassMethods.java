package unit03;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/**
 * P09 - java.lang.Object: the parent of every class, and its important methods.
 *   toString()  - text form of the object (used by println and +)
 *   equals()    - "are these two objects equal in meaning?" (== only checks the same object)
 *   hashCode()  - must be equal for equal objects (needed by HashSet/HashMap)
 *   getClass()  - runtime class information
 *   clone()     - copy of the object (class must implement Cloneable)
 *
 * @author sandeeprsuthar
 */
public class P09_ObjectClassMethods {

    static class Book implements Cloneable {
        final String isbn;
        final String title;
        double price;

        Book(String isbn, String title, double price) { this.isbn = isbn; this.title = title; this.price = price; }

        @Override
        public String toString() { return "Book[" + isbn + ", " + title + ", Rs." + price + "]"; }

        @Override
        public boolean equals(Object o) {                // two books are equal if their ISBN is equal
            if (this == o) return true;
            if (!(o instanceof Book)) return false;
            return isbn.equals(((Book) o).isbn);
        }

        @Override
        public int hashCode() { return Objects.hash(isbn); }

        @Override
        public Book clone() {
            try { return (Book) super.clone(); }
            catch (CloneNotSupportedException e) { throw new AssertionError(e); }
        }
    }

    static class NoOverrides { int x = 5; }

    public static void main(String[] args) {
        NoOverrides plain = new NoOverrides();
        System.out.println("Default toString() = ClassName@hash: " + plain.toString().replaceAll("@.*", "@<hex hash>"));

        Book b1 = new Book("978-0134685991", "Effective Java", 650);
        Book b2 = new Book("978-0134685991", "Effective Java (copy 2)", 650);
        Book b3 = b1;
        System.out.println("toString(): " + b1);

        System.out.println("\nb1 == b2      : " + (b1 == b2) + "  (different objects)");
        System.out.println("b1.equals(b2) : " + b1.equals(b2) + "  (same ISBN)");
        System.out.println("b1 == b3      : " + (b1 == b3) + "  (same object)");
        System.out.println("hashCode equal for equal books: " + (b1.hashCode() == b2.hashCode()));

        Set<Book> library = new HashSet<>();
        library.add(b1);
        library.add(b2);                                    // duplicate by equals/hashCode -> not added
        System.out.println("HashSet size after adding b1 and b2: " + library.size());

        System.out.println("\ngetClass(): " + b1.getClass().getSimpleName() + ", superclass: " + b1.getClass().getSuperclass().getSimpleName());

        Book copy = b1.clone();
        copy.price = 499;
        System.out.println("clone(): original price " + b1.price + ", clone price " + copy.price + ", same object? " + (copy == b1));

        String s1 = new String("java"), s2 = new String("java");
        System.out.println("\nString overrides equals too: s1 == s2 " + (s1 == s2) + ", s1.equals(s2) " + s1.equals(s2));
        System.out.println("Other Object methods: wait(), notify(), notifyAll() (used in multithreading, unit 6)");
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit03.P09_ObjectClassMethods
--------------------------------------------------------------------------------
Default toString() = ClassName@hash: unit03.P09_ObjectClassMethods$NoOverrides@<hex hash>
toString(): Book[978-0134685991, Effective Java, Rs.650.0]

b1 == b2      : false  (different objects)
b1.equals(b2) : true  (same ISBN)
b1 == b3      : true  (same object)
hashCode equal for equal books: true
HashSet size after adding b1 and b2: 1

getClass(): Book, superclass: Object
clone(): original price 650.0, clone price 499.0, same object? false

String overrides equals too: s1 == s2 false, s1.equals(s2) true
Other Object methods: wait(), notify(), notifyAll() (used in multithreading, unit 6)
*/

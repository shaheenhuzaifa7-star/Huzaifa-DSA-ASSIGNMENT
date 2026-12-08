package v4;

import v1.Loan;

public class Demo {
    public static void main(String[] args) {
        Book[] books = {
            new Book("978-3", "Clean Code", "Martin"),
            new Book("978-1", "Algorithms", "Sedgewick"),
            new Book("978-5", "Effective Java", "Bloch"),
            new Book("978-2", "Intro to Algorithms", "Cormen"),
            new Book("978-4", "Refactoring", "Fowler")
        };

        System.out.println("=== (a) BST ===");
        BookCatalogueBST bst = new BookCatalogueBST();
        for (Book b : books) bst.insert(b);
        System.out.println("Search 978-5: " + bst.search("978-5"));
        System.out.println("Search 999-9 (expect null): " + bst.search("999-9"));
        System.out.println("In-order (sorted by ISBN):");
        for (Book b : bst.inOrder()) System.out.println("  " + b);

        System.out.println("\n=== (b) HashMap ===");
        BookCatalogueMap map = new BookCatalogueMap();
        for (Book b : books) map.insert(b);
        System.out.println("Search 978-5: " + map.search("978-5"));
        System.out.println("Search 999-9 (expect null): " + map.search("999-9"));

        System.out.println("\n=== (c) Most overdue heap ===");
        OverdueTracker t = new OverdueTracker();
        System.out.println("Peek on empty (expect null): " + t.peekMostOverdue());
        t.add(new Loan(1, "M1", "978-1", 15));
        t.add(new Loan(2, "M2", "978-2", 3));
        t.add(new Loan(3, "M3", "978-3", 9));
        System.out.println("Peek (expect loan 2, due 3): " + t.peekMostOverdue());
        t.removeMostOverdue();
        System.out.println("After removing it, peek (expect loan 3, due 9): " + t.peekMostOverdue());
    }
}

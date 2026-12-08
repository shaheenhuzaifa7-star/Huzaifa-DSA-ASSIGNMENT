package v4;

/** Common contract for catalogue lookups (BST and HashMap implementations). */
public interface Catalogue {
    void insert(Book b);
    Book search(String isbn);
}

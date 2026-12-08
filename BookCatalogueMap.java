package v4;

import java.util.HashMap;

/** HashMap-backed catalogue: average O(1) insert and search. */
public class BookCatalogueMap implements Catalogue {

    private final HashMap<String, Book> map = new HashMap<>();

    @Override
    public void insert(Book b) {
        map.put(b.getIsbn(), b);
    }

    @Override
    public Book search(String isbn) {
        return map.get(isbn);
    }

    public int size() { return map.size(); }
}

package v4;

import java.util.ArrayList;
import java.util.List;

/**
 * Binary Search Tree keyed on ISBN (own Node class).
 * Average O(log n) insert/search for random keys; worst case O(n) if keys arrive sorted (unbalanced).
 */
public class BookCatalogueBST implements Catalogue {

    private static class Node {
        Book book;
        Node left, right;
        Node(Book book) { this.book = book; }
    }

    private Node root;
    private int size;

    /** Inserts a book. A duplicate ISBN replaces the existing entry. Iterative to avoid deep recursion. */
    @Override
    public void insert(Book b) {
        if (root == null) {
            root = new Node(b);
            size++;
            return;
        }
        Node cur = root;
        while (true) {
            int cmp = b.getIsbn().compareTo(cur.book.getIsbn());
            if (cmp == 0) {
                cur.book = b;
                return;
            } else if (cmp < 0) {
                if (cur.left == null) { cur.left = new Node(b); size++; return; }
                cur = cur.left;
            } else {
                if (cur.right == null) { cur.right = new Node(b); size++; return; }
                cur = cur.right;
            }
        }
    }

    @Override
    public Book search(String isbn) {
        Node cur = root;
        while (cur != null) {
            int cmp = isbn.compareTo(cur.book.getIsbn());
            if (cmp == 0) return cur.book;
            cur = (cmp < 0) ? cur.left : cur.right;
        }
        return null;
    }

    /** In-order traversal: left, node, right -> catalogue sorted by ISBN. */
    public List<Book> inOrder() {
        List<Book> out = new ArrayList<>();
        inOrder(root, out);
        return out;
    }

    private void inOrder(Node n, List<Book> out) {
        if (n == null) return;
        inOrder(n.left, out);
        out.add(n.book);
        inOrder(n.right, out);
    }

    public int size() { return size; }
}

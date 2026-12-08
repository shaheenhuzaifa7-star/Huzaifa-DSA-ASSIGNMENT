package v2;

import v1.Loan;

/** Singly linked list of loans using our own Node class (no java.util collections). */
public class BookLoanLinkedList implements LoanStore {

    private static class Node {
        Loan loan;
        Node next;
        Node(Loan loan) { this.loan = loan; }
    }

    private Node head;
    private Node tail;
    private int count;

    /** Appends at the tail: O(1) because we keep a tail pointer. */
    @Override
    public void issueLoan(Loan l) {
        Node n = new Node(l);
        if (head == null) {
            head = tail = n;
        } else {
            tail.next = n;
            tail = n;
        }
        count++;
    }

    /** Unlinks the first node with the id: O(n) to find, O(1) to unlink. */
    @Override
    public boolean returnLoan(int loanId) {
        Node prev = null;
        Node cur = head;
        while (cur != null) {
            if (cur.loan.getLoanId() == loanId) {
                if (prev == null) head = cur.next; else prev.next = cur.next;
                if (cur == tail) tail = prev;
                count--;
                return true;
            }
            prev = cur;
            cur = cur.next;
        }
        return false;
    }

    /** Linear traversal returning all matches. O(n). */
    @Override
    public Loan[] findByMember(String memberId) {
        int matches = 0;
        for (Node c = head; c != null; c = c.next) {
            if (c.loan.getMemberId().equals(memberId)) matches++;
        }
        Loan[] result = new Loan[matches];
        int k = 0;
        for (Node c = head; c != null; c = c.next) {
            if (c.loan.getMemberId().equals(memberId)) result[k++] = c.loan;
        }
        return result;
    }

    @Override public int size() { return count; }
    @Override public boolean isEmpty() { return count == 0; }

    /** Used by Version 3 for the recursive overdue count. */
    public int countOverdueFrom(int today) {
        return countOverdueRec(head, today);
    }

    // Base case: node == null -> 0.
    // Recursive case: (this node overdue ? 1 : 0) + countOverdueRec(node.next).
    private int countOverdueRec(Node node, int today) {
        if (node == null) return 0;
        return (node.loan.getDueDate() < today ? 1 : 0) + countOverdueRec(node.next, today);
    }
}

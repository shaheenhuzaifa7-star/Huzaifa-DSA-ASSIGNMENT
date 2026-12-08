package v3;

import v1.Loan;
import v2.BookLoanCollectionImpl;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Stack;

/**
 * Version 3: extends the Version 2 ArrayList-based store with
 *  (a) undo via a Stack, (b) FIFO reservations via a Queue, (c) a recursive overdue count.
 */
public class LoanTrackService {

    private final BookLoanCollectionImpl active = new BookLoanCollectionImpl();
    private final Stack<Loan> returnedLoans = new Stack<>();
    private final Map<String, Queue<String>> reservations = new HashMap<>();

    // ---------- core operations (delegated) ----------
    public void issueLoan(Loan l) { active.issueLoan(l); }
    public Loan[] findByMember(String memberId) { return active.findByMember(memberId); }
    public int size() { return active.size(); }
    public boolean isEmpty() { return active.isEmpty(); }

    // ---------- (a) Undo ----------
    /** Returns a loan and pushes it onto the undo stack. */
    public boolean returnLoan(int loanId) {
        Loan target = null;
        for (Loan l : active.snapshot()) {
            if (l.getLoanId() == loanId) { target = l; break; }
        }
        if (target == null) return false;
        active.returnLoan(loanId);
        returnedLoans.push(target); // pushed on EVERY successful return
        return true;
    }

    /** Pops the most recently returned loan and restores it. Returns null if nothing to undo. */
    public Loan undoLastReturn() {
        if (returnedLoans.isEmpty()) {
            return null; // graceful handling of an empty stack
        }
        Loan restored = returnedLoans.pop();
        active.issueLoan(restored);
        return restored;
    }

    // ---------- (b) Reservations (FIFO Queue) ----------
    public void reserve(String isbn, String memberId) {
        reservations.computeIfAbsent(isbn, k -> new LinkedList<>()).offer(memberId); // enqueue at the back
    }

    /** When a book becomes available, serve the member who has waited longest. Null if nobody waits. */
    public String serveNextReservation(String isbn) {
        Queue<String> q = reservations.get(isbn);
        if (q == null || q.isEmpty()) return null;
        return q.poll(); // dequeue from the front
    }

    public int waitingCount(String isbn) {
        Queue<String> q = reservations.get(isbn);
        return q == null ? 0 : q.size();
    }

    // ---------- (c) Recursion ----------
    /** Counts active loans whose dueDate is before 'today'. */
    public int countOverdue(int today) {
        return countOverdue(active.snapshot(), 0, today);
    }

    // BASE CASE: index has reached the end of the list -> no more loans to check, return 0.
    // RECURSIVE CASE: count this loan (1 if dueDate < today, else 0) plus the
    //                 overdue count of the remaining loans (index + 1 onwards).
    private int countOverdue(List<Loan> loans, int index, int today) {
        if (index >= loans.size()) {
            return 0;
        }
        int thisOne = loans.get(index).getDueDate() < today ? 1 : 0;
        return thisOne + countOverdue(loans, index + 1, today);
    }
}

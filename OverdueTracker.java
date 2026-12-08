package v4;

import v1.Loan;

import java.util.Comparator;
import java.util.PriorityQueue;

/**
 * Min-heap on dueDate: the SMALLEST dueDate (the oldest, i.e. most overdue loan)
 * sits at the top, so peekMostOverdue() surfaces it in O(1).
 */
public class OverdueTracker {

    private final PriorityQueue<Loan> heap =
            new PriorityQueue<>(Comparator.comparingInt(Loan::getDueDate));

    public void add(Loan l) { heap.add(l); }          // O(log n)

    public Loan peekMostOverdue() { return heap.peek(); } // O(1), null if empty

    public Loan removeMostOverdue() { return heap.poll(); } // O(log n)

    public int size() { return heap.size(); }
}

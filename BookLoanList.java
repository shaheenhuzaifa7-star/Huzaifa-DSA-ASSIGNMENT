package v1;

/**
 * Array-backed loan list built from first principles (no java.util collections).
 * Capacity doubles when full.
 */
public class BookLoanList {
    private Loan[] data;
    private int count;

    public BookLoanList() {
        this(2);
    }

    public BookLoanList(int initialCapacity) {
        data = new Loan[Math.max(1, initialCapacity)];
        count = 0;
    }

    /** Adds a new active loan, doubling the array if it is full. O(1) amortised. */
    public void issueLoan(Loan l) {
        if (count == data.length) {
            grow();
        }
        data[count++] = l;
    }

    private void grow() {
        Loan[] bigger = new Loan[data.length * 2];
        for (int i = 0; i < count; i++) {
            bigger[i] = data[i];
        }
        data = bigger;
    }

    /** Removes the loan with the given id and shifts later elements left. O(n). */
    public boolean returnLoan(int loanId) {
        for (int i = 0; i < count; i++) {
            if (data[i].getLoanId() == loanId) {
                for (int j = i; j < count - 1; j++) {
                    data[j] = data[j + 1];
                }
                data[--count] = null; // avoid stale reference
                return true;
            }
        }
        return false;
    }

    /** Linear search returning ALL active loans for the member. O(n). */
    public Loan[] findByMember(String memberId) {
        int matches = 0;
        for (int i = 0; i < count; i++) {
            if (data[i].getMemberId().equals(memberId)) matches++;
        }
        Loan[] result = new Loan[matches];
        int k = 0;
        for (int i = 0; i < count; i++) {
            if (data[i].getMemberId().equals(memberId)) result[k++] = data[i];
        }
        return result;
    }

    public int size() { return count; }
    public boolean isEmpty() { return count == 0; }
    public int capacity() { return data.length; }
}

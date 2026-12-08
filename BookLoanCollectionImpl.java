package v2;

import v1.Loan;
import java.util.ArrayList;
import java.util.List;

/*
 * Collection choice: java.util.ArrayList<Loan>.
 *
 * Big-O comparison. ArrayList: get(i)/set(i) is O(1); add at the end is
 * amortised O(1); add or remove at the front or middle is O(n) because later
 * elements shift. LinkedList: add/remove at a node we already hold, or at either
 * end, is O(1), but reaching a node by index get(i) is O(n) since we must walk
 * the chain. Searching by memberId is O(n) for BOTH, as every loan may need
 * checking, but ArrayList scans contiguous memory so it is faster in practice.
 *
 * LoanTrack mostly appends new loans (O(1) for both) and removes by loanId,
 * which first needs an O(n) search either way, so LinkedList's O(1) unlink
 * saves nothing overall. ArrayList therefore wins on cache locality, lower
 * memory use (no node objects) and fast indexed access, so I chose ArrayList.
 */
public class BookLoanCollectionImpl implements LoanStore {

    private final List<Loan> loans = new ArrayList<>();

    @Override
    public void issueLoan(Loan l) {
        loans.add(l);
    }

    @Override
    public boolean returnLoan(int loanId) {
        for (int i = 0; i < loans.size(); i++) {
            if (loans.get(i).getLoanId() == loanId) {
                loans.remove(i);
                return true;
            }
        }
        return false;
    }

    @Override
    public Loan[] findByMember(String memberId) {
        List<Loan> found = new ArrayList<>();
        for (Loan l : loans) {
            if (l.getMemberId().equals(memberId)) found.add(l);
        }
        return found.toArray(new Loan[0]);
    }

    @Override public int size() { return loans.size(); }
    @Override public boolean isEmpty() { return loans.isEmpty(); }

    /** Read-only snapshot used by Version 3/4 features. */
    public List<Loan> snapshot() { return new ArrayList<>(loans); }
}

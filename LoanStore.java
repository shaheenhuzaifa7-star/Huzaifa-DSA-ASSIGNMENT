package v2;

import v1.Loan;

/** Common contract shared by all list-style loan stores from Version 2 onward. */
public interface LoanStore {
    void issueLoan(Loan l);
    boolean returnLoan(int loanId);
    Loan[] findByMember(String memberId);
    int size();
    boolean isEmpty();
}

package v3;

import v1.Loan;

public class Demo {
    public static void main(String[] args) {
        LoanTrackService svc = new LoanTrackService();
        svc.issueLoan(new Loan(1, "M1", "ISBN-A", 5));
        svc.issueLoan(new Loan(2, "M2", "ISBN-B", 8));
        svc.issueLoan(new Loan(3, "M3", "ISBN-C", 20));
        svc.issueLoan(new Loan(4, "M1", "ISBN-D", 12));
        System.out.println("Issued 4 loans, size=" + svc.size());

        System.out.println("\n--- (a) UNDO ---");
        System.out.println("Undo with nothing returned (expect null): " + svc.undoLastReturn());
        svc.returnLoan(1);
        svc.returnLoan(2);
        System.out.println("Returned loans 1 then 2, size=" + svc.size());
        System.out.println("Undo #1 (expect loan 2): " + svc.undoLastReturn() + " | size=" + svc.size());
        System.out.println("Undo #2 (expect loan 1): " + svc.undoLastReturn() + " | size=" + svc.size());
        System.out.println("Undo #3 (expect null): " + svc.undoLastReturn());
        System.out.println("M1 loans restored count (expect 2): " + svc.findByMember("M1").length);

        System.out.println("\n--- (b) RESERVATIONS (FIFO) ---");
        svc.reserve("ISBN-A", "Alice");
        svc.reserve("ISBN-A", "Bob");
        svc.reserve("ISBN-A", "Carol");
        svc.reserve("ISBN-A", "Dave");
        System.out.println("Waiting for ISBN-A: " + svc.waitingCount("ISBN-A"));
        for (int i = 1; i <= 5; i++) {
            System.out.println("Book available -> serve #" + i + ": " + svc.serveNextReservation("ISBN-A"));
        }
        System.out.println("(expected order: Alice, Bob, Carol, Dave, null)");

        System.out.println("\n--- (c) RECURSION ---");
        System.out.println("Loan due dates: 5, 8, 20, 12");
        System.out.println("Overdue on day 10 (expect 2): " + svc.countOverdue(10));
        System.out.println("Overdue on day 4 (expect 0): " + svc.countOverdue(4));
        System.out.println("Overdue on day 30 (expect 4): " + svc.countOverdue(30));
    }
}

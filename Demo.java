package v1;

public class Demo {
    public static void main(String[] args) {
        System.out.println("=== V1: BookLoanList demo ===");
        BookLoanList list = new BookLoanList(2);
        System.out.println("Empty at start? " + list.isEmpty() + ", capacity=" + list.capacity());

        // issueLoan + resize evidence
        int[] caps = new int[1];
        for (int i = 1; i <= 5; i++) {
            int before = list.capacity();
            String member = (i % 2 == 0) ? "M2" : "M1";
            list.issueLoan(new Loan(i, member, "ISBN-" + i, 10 + i));
            System.out.println("Issued loan " + i + " to " + member + " | size=" + list.size()
                    + " capacity " + before + " -> " + list.capacity()
                    + (list.capacity() != before ? "   <-- RESIZED" : ""));
        }

        // findByMember evidence
        printLoans("Loans for M1 (expect 1,3,5)", list.findByMember("M1"));
        printLoans("Loans for M2 (expect 2,4)", list.findByMember("M2"));
        printLoans("Loans for M9 (expect none)", list.findByMember("M9"));

        // returnLoan evidence
        System.out.println("Return loan 3 (middle): " + list.returnLoan(3) + " | size=" + list.size());
        printLoans("M1 after return (expect 1,5)", list.findByMember("M1"));
        System.out.println("Return loan 1 (first): " + list.returnLoan(1) + " | size=" + list.size());
        System.out.println("Return loan 99 (missing): " + list.returnLoan(99) + " | size=" + list.size());
        printLoans("M1 now (expect 5)", list.findByMember("M1"));
        printLoans("M2 now (expect 2,4)", list.findByMember("M2"));

        System.out.println("Empty now? " + list.isEmpty());
    }

    private static void printLoans(String label, Loan[] loans) {
        System.out.print(label + ": ");
        if (loans.length == 0) System.out.print("none");
        for (Loan l : loans) System.out.print(l + " ");
        System.out.println();
    }
}

package main.java.AccessModifiers.assignment_programs;
final class LoanReceipt {

    private final String memberId;
    private final String[] bookIds;

    public LoanReceipt(String memberId, String[] bookIds) {
        this.memberId = memberId;
        this.bookIds = bookIds;
    }

    public String[] getBookIds() {
        return bookIds;
    }

    public LoanReceipt withCorrectedBookId(int index,
                                           String newBookId) {

        String[] newBookIds = new String[bookIds.length];

        for (int i = 0; i < bookIds.length; i++) {
            newBookIds[i] = bookIds[i];
        }

        newBookIds[index] = newBookId;

        return new LoanReceipt(memberId, newBookIds);
    }
}
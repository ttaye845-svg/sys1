package org.example;

public class LoanRule {

    public boolean isIdAndIsbnOk(Loan loan) {
        return loan.loanId() != null && loan.memberId() != null && loan.isbn() != null;
    }

    public boolean isLoanDateOk(Loan loan) {
        return loan.loanDate() != null;
    }

    public boolean isDueDateAndReturnDateAfterLoanDate(Loan loan) {
        if (!(loan.returnDate() == null)) {
            return loan.loanDate().isBefore(loan.dueDate()) && loan.loanDate().isBefore(loan.returnDate());
        }
        return false;
    }

//    public boolean isExtended(Loan loan) {
//        if (loan.returnDate() == null) {
//            loan.extended() = true;
//        }
//    }

    public boolean isLoanOk(Loan loan) {
        return isIdAndIsbnOk(loan) && isDueDateAndReturnDateAfterLoanDate(loan) && isLoanDateOk(loan);
    }
}

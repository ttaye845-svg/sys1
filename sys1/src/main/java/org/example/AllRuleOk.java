package org.example;

import java.time.LocalDate;
import java.util.List;

public class AllRuleOk {

    public boolean AllRuleOk(Member member, Book book, List<Loan> loans, LocalDate localDate) {
        MemberRule memberRule = new MemberRule();
        BookRule bookRule = new BookRule();
        LoanRule loanRule = new LoanRule();
        LendingEligibilityCheck check = new LendingEligibilityCheck();
        int count = 0;
        for (Loan loan : loans) {
           if(loanRule.isLoanOk(loan)) {
               count++;
           };
        }

        return check.LendingEligibilityOk(member, book, loans, localDate) && count == loans.size() && memberRule.isMemberOk(member) && bookRule.isBookOk(book);
    }
}

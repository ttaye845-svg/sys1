package org.example;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LendingEligibilityCheck {

    public boolean isMaxBookLoanOk(Member member, List<Loan> loans) {
        return loans.size() < member.memberType().getBookingAmount();
    }

    public boolean isMaxLendingBookOk(Member member, Book book, List<Loan> loans) {
        int maxBook = 0;
        int doesntReturnedBook = 0;
        for (Loan loan : loans) {
            if (loan.isbn().equals(book.isbn()) && loan.memberId().equals(member.memberID())) {
                maxBook++;
                if (loan.returnDate() == null) {
                    doesntReturnedBook++;
                }
            }
        }
        return maxBook - doesntReturnedBook >= 1;
    }

    public boolean doesntReturnedBookNotExcist(Member member, List<Loan> loans) {

        for(Loan loan : loans) {
            return !(loan.memberId().equals(member.memberID()) && loan.extended());
        }
        return false;
    }

    public boolean doesntLendSameBookSameMember(Member member, Book book, List<Loan> loans) {
        List<Loan> sameMemberSameBookLoan = new ArrayList<>();
        for(Loan loan : loans) {
            if (member.memberID().equals(loan.memberId()) && book.isbn().equals(loan.isbn())) {
                sameMemberSameBookLoan.add(loan);
            }
        }

        Map<LocalDate, Boolean> map = new HashMap<>();

        for (Loan sameMemberSameBook : sameMemberSameBookLoan) {
            if (map.containsKey(sameMemberSameBook.loanDate())) return false;

            map.put(sameMemberSameBook.loanDate(), false);
        }
        return true;
    }

    public LocalDate calculateDueDate(Member member, LocalDate loanDate)  {
        return loanDate.plusDays(member.memberType().getLoanPeriod());
    }

    public boolean isExtendedLending(Member member, Book book, List<Loan> loans, LocalDate today) {
        for (Loan loan : loans) {
            if (loan.isbn().equals(book.isbn()) && loan.memberId().equals(member.memberID())) {
               return today.isAfter(loan.dueDate());
            }
        }
        return false;
    }

    public boolean LendingEligibilityOk(Member member, Book book, List<Loan> loans, LocalDate localDate) {
        return isExtendedLending(member, book, loans, localDate) && doesntLendSameBookSameMember(member, book, loans) && doesntReturnedBookNotExcist(member, loans) && isMaxBookLoanOk(member, loans) && isMaxLendingBookOk(member, book, loans);
    }





}

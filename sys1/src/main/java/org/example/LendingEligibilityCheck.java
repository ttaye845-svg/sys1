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

    public boolean isMaxLendingBookOk(Book book, List<Loan> loans) {
        int lendingBooks = 0;
        for (Loan loan : loans) {
            if (loan.isbn().equals(book.isbn())) {
                lendingBooks++;
            }
        }
        return book.totalCopies() - lendingBooks >= 1;
    }

    public boolean doesntReturnedBookNotExcist(Member member, List<Loan> loans) {
        int count = 0;

        for(Loan loan : loans) {
            if(loan.memberId().equals(member.memberID()) && loan.returnDate() == null) {
                count++;
            }
        }
        return count == 0;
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

    public boolean LendingEligibilityOk(Member member, Book book, List<Loan> loans) {
        return doesntLendSameBookSameMember(member, book, loans) && doesntReturnedBookNotExcist(member, loans) && isMaxBookLoanOk(member, loans) && isMaxLendingBookOk(book, loans);
    }





}

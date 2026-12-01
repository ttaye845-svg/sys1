import org.example.*;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class LendingEligibilityTest {

    @Test
    public void regularLend4BooksTest() {
        Member member = new Member("M0001", "takuya", MemberType.REGULAR);
        Book book1 = new Book("3434343434343", "hon1", "ore1", 12, BigDecimal.valueOf(500));
        Book book2 = new Book("3434343434344", "hon2", "ore1", 12, BigDecimal.valueOf(500));
        Book book3 = new Book("3434343434345", "hon3", "ore1", 12, BigDecimal.valueOf(500));
        Book book4 = new Book("3434343434346", "hon4", "ore1", 12, BigDecimal.valueOf(500));

        Book book5 = new Book("3434343434347", "hon5", "ore1", 12, BigDecimal.valueOf(500));

        List<Loan> loans = new ArrayList<>();

        LendingEligibilityCheck checks = new LendingEligibilityCheck();
        Loan loan1 = new Loan("M1234", "M0001", book1.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
        Loan loan2 = new Loan("M1235", "M0001", book2.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
        Loan loan3 = new Loan("M1236", "M0001", book3.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
        Loan loan4 = new Loan("M1237", "M0001", book4.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);

        loans.add(loan1);
        loans.add(loan2);
        loans.add(loan3);
        loans.add(loan4);

        //assertTrue(checks.isMaxBookLoanOk(member, loans));
        //assertTrue(checks.isMaxLendingBookOk(book5, loans));
        assertTrue(checks.doesntReturnedBookNotExcistAndExtended(member, loans, LocalDate.of(2020, 12, 23)));
        //assertTrue(checks.doesntLendSameBookSameMember(member, book5, loans));
        //assertTrue(checks.LendingEligibilityOk(member, book5, loans, LocalDate.now()));
    }

    @Test
    public void regularLend5BooksTest() {
        Member member = new Member("M0001", "takuya", MemberType.REGULAR);
        Book book1 = new Book("3434343434343", "hon1", "ore1", 12, BigDecimal.valueOf(500));
        Book book2 = new Book("3434343434344", "hon2", "ore1", 12, BigDecimal.valueOf(500));
        Book book3 = new Book("3434343434345", "hon3", "ore1", 12, BigDecimal.valueOf(500));
        Book book4 = new Book("3434343434346", "hon4", "ore1", 12, BigDecimal.valueOf(500));
        Book book5 = new Book("3434343434348", "hon6", "ore1", 12, BigDecimal.valueOf(500));

        Book book6 = new Book("3434343434347", "hon5", "ore1", 12, BigDecimal.valueOf(500));

        List<Loan> loans = new ArrayList<>();

        LendingEligibilityCheck checks = new LendingEligibilityCheck();
        Loan loan1 = new Loan("M1234", "M0001", book1.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
        Loan loan2 = new Loan("M1235", "M0001", book2.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
        Loan loan3 = new Loan("M1236", "M0001", book3.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
        Loan loan4 = new Loan("M1237", "M0001", book4.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
        Loan loan5 = new Loan("M1238", "M0001", book5.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);

        loans.add(loan1);
        loans.add(loan2);
        loans.add(loan3);
        loans.add(loan4);
        loans.add(loan5);

        //assertTrue(checks.isMaxBookLoanOk(member, loans));
        //assertTrue(checks.isMaxLendingBookOk(book5, loans));
        //assertTrue(checks.doesntReturnedBookNotExcistAndExtended(member, loans));
        //assertTrue(checks.doesntLendSameBookSameMember(member, book5, loans));
        assertFalse(checks.LendingEligibilityOk(member, book6, loans, LocalDate.of(2020, 12, 23)));
    }


}

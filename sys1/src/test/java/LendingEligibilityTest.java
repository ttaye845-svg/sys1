import org.example.*;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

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

        AllRuleOk allRuleOk = new AllRuleOk();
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
        assertTrue(allRuleOk.AllRuleOk(member, book5, loans, LocalDate.of(2020, 12, 23)));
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


    @Test
    public void studentLend9BooksTest() {
        Member member = new Member("M0001", "takuya", MemberType.STUDENT);
        Book book1 = new Book("3434343434343", "hon1", "ore1", 12, BigDecimal.valueOf(500));
        Book book2 = new Book("3434343434344", "hon2", "ore1", 12, BigDecimal.valueOf(500));
        Book book3 = new Book("3434343434345", "hon3", "ore1", 12, BigDecimal.valueOf(500));
        Book book4 = new Book("3434343434346", "hon4", "ore1", 12, BigDecimal.valueOf(500));
        Book book5 = new Book("3434343434348", "hon6", "ore1", 12, BigDecimal.valueOf(500));
        Book book6 = new Book("3434343434349", "hon6", "ore1", 12, BigDecimal.valueOf(500));
        Book book7 = new Book("3434343434350", "hon6", "ore1", 12, BigDecimal.valueOf(500));
        Book book8 = new Book("3434343434351", "hon6", "ore1", 12, BigDecimal.valueOf(500));
        Book book9 = new Book("3434343434352", "hon6", "ore1", 12, BigDecimal.valueOf(500));

        Book book10 = new Book("3434343434347", "hon5", "ore1", 12, BigDecimal.valueOf(500));

        List<Loan> loans = new ArrayList<>();

        LendingEligibilityCheck checks = new LendingEligibilityCheck();
        Loan loan1 = new Loan("M1234", "M0001", book1.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
        Loan loan2 = new Loan("M1235", "M0001", book2.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
        Loan loan3 = new Loan("M1236", "M0001", book3.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
        Loan loan4 = new Loan("M1237", "M0001", book4.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
        Loan loan5 = new Loan("M1238", "M0001", book5.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
        Loan loan6 = new Loan("M1239", "M0001", book6.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
        Loan loan7 = new Loan("M1240", "M0001", book7.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
        Loan loan8 = new Loan("M1241", "M0001", book8.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
        Loan loan9 = new Loan("M1242", "M0001", book9.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);

        loans.add(loan1);
        loans.add(loan2);
        loans.add(loan3);
        loans.add(loan4);
        loans.add(loan5);
        loans.add(loan6);
        loans.add(loan7);
        loans.add(loan8);
        loans.add(loan9);

        //assertTrue(checks.isMaxBookLoanOk(member, loans));
        //assertTrue(checks.isMaxLendingBookOk(book5, loans));
        //assertTrue(checks.doesntReturnedBookNotExcistAndExtended(member, loans));
        //assertTrue(checks.doesntLendSameBookSameMember(member, book5, loans));
        assertTrue(checks.LendingEligibilityOk(member, book10, loans, LocalDate.of(2020, 12, 23)));
    }

    @Test
    public void studentLend10BooksTest() {
        Member member = new Member("M0001", "takuya", MemberType.STUDENT);
        Book book1 = new Book("3434343434343", "hon1", "ore1", 12, BigDecimal.valueOf(500));
        Book book2 = new Book("3434343434344", "hon2", "ore1", 12, BigDecimal.valueOf(500));
        Book book3 = new Book("3434343434345", "hon3", "ore1", 12, BigDecimal.valueOf(500));
        Book book4 = new Book("3434343434346", "hon4", "ore1", 12, BigDecimal.valueOf(500));
        Book book5 = new Book("3434343434348", "hon6", "ore1", 12, BigDecimal.valueOf(500));
        Book book6 = new Book("3434343434349", "hon6", "ore1", 12, BigDecimal.valueOf(500));
        Book book7 = new Book("3434343434350", "hon6", "ore1", 12, BigDecimal.valueOf(500));
        Book book8 = new Book("3434343434351", "hon6", "ore1", 12, BigDecimal.valueOf(500));
        Book book9 = new Book("3434343434352", "hon6", "ore1", 12, BigDecimal.valueOf(500));
        Book book10 = new Book("3434343434353", "hon6", "ore1", 12, BigDecimal.valueOf(500));

        Book book11 = new Book("3434343434347", "hon5", "ore1", 12, BigDecimal.valueOf(500));

        List<Loan> loans = new ArrayList<>();

        LendingEligibilityCheck checks = new LendingEligibilityCheck();
        Loan loan1 = new Loan("M1234", "M0001", book1.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
        Loan loan2 = new Loan("M1235", "M0001", book2.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
        Loan loan3 = new Loan("M1236", "M0001", book3.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
        Loan loan4 = new Loan("M1237", "M0001", book4.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
        Loan loan5 = new Loan("M1238", "M0001", book5.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
        Loan loan6 = new Loan("M1239", "M0001", book6.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
        Loan loan7 = new Loan("M1240", "M0001", book7.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
        Loan loan8 = new Loan("M1241", "M0001", book8.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
        Loan loan9 = new Loan("M1242", "M0001", book9.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
        Loan loan10 = new Loan("M1243", "M0001", book10.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);

        loans.add(loan1);
        loans.add(loan2);
        loans.add(loan3);
        loans.add(loan4);
        loans.add(loan5);
        loans.add(loan6);
        loans.add(loan7);
        loans.add(loan8);
        loans.add(loan9);
        loans.add(loan10);

        //assertTrue(checks.isMaxBookLoanOk(member, loans));
        //assertTrue(checks.isMaxLendingBookOk(book5, loans));
        //assertTrue(checks.doesntReturnedBookNotExcistAndExtended(member, loans));
        //assertTrue(checks.doesntLendSameBookSameMember(member, book5, loans));
        assertFalse(checks.LendingEligibilityOk(member, book11, loans, LocalDate.of(2020, 12, 23)));
    }

    @Test
    public void enableLending1BooksTest() {
        Member member = new Member("M0001", "takuya", MemberType.STUDENT);
        Book book1 = new Book("3434343434343", "hon1", "ore1", 12, BigDecimal.valueOf(500));
        Book book2 = new Book("3434343434344", "hon2", "ore1", 12, BigDecimal.valueOf(500));
        Book book3 = new Book("3434343434345", "hon3", "ore1", 12, BigDecimal.valueOf(500));
        Book book4 = new Book("3434343434346", "hon4", "ore1", 12, BigDecimal.valueOf(500));
        Book book5 = new Book("3434343434348", "hon6", "ore1", 12, BigDecimal.valueOf(500));
        Book book6 = new Book("3434343434349", "hon6", "ore1", 12, BigDecimal.valueOf(500));
        Book book7 = new Book("3434343434350", "hon6", "ore1", 12, BigDecimal.valueOf(500));
        Book book8 = new Book("3434343434351", "hon6", "ore1", 12, BigDecimal.valueOf(500));
        Book book9 = new Book("3434343434352", "hon6", "ore1", 12, BigDecimal.valueOf(500));
        Book book10 = new Book("3434343434353", "hon6", "ore1", 12, BigDecimal.valueOf(500));

        Book book11 = new Book("3434343434347", "hon5", "ore1", 1, BigDecimal.valueOf(500));

        List<Loan> loans = new ArrayList<>();

        LendingEligibilityCheck checks = new LendingEligibilityCheck();
        Loan loan1 = new Loan("M1234", "M0001", book1.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
        Loan loan2 = new Loan("M1235", "M0001", book2.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
        Loan loan3 = new Loan("M1236", "M0001", book3.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
        Loan loan4 = new Loan("M1237", "M0001", book4.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
        Loan loan5 = new Loan("M1238", "M0001", book5.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
        Loan loan6 = new Loan("M1239", "M0001", book6.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
        Loan loan7 = new Loan("M1240", "M0001", book7.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
        Loan loan8 = new Loan("M1241", "M0001", book8.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
        Loan loan9 = new Loan("M1242", "M0001", book9.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
        Loan loan10 = new Loan("M1243", "M0001", book11.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), LocalDate.of(2020,12,27), false);

        loans.add(loan1);
        loans.add(loan2);
        loans.add(loan3);
        loans.add(loan4);
        loans.add(loan5);
        loans.add(loan6);
        loans.add(loan7);
        loans.add(loan8);
        loans.add(loan9);
        loans.add(loan10);

        //assertTrue(checks.isMaxBookLoanOk(member, loans));
        //assertTrue(checks.isMaxLendingBookOk(book5, loans));
        //assertTrue(checks.doesntReturnedBookNotExcistAndExtended(member, loans));
        //assertTrue(checks.doesntLendSameBookSameMember(member, book5, loans));
        assertTrue(checks.LendingEligibilityOk(member, book11, loans, LocalDate.of(2020, 12, 23)));
    }

    @Test
    public void enableLending0BooksTest() {
        Member member = new Member("M0001", "takuya", MemberType.STUDENT);
        Book book1 = new Book("3434343434343", "hon1", "ore1", 12, BigDecimal.valueOf(500));
        Book book2 = new Book("3434343434344", "hon2", "ore1", 12, BigDecimal.valueOf(500));
        Book book3 = new Book("3434343434345", "hon3", "ore1", 12, BigDecimal.valueOf(500));
        Book book4 = new Book("3434343434346", "hon4", "ore1", 12, BigDecimal.valueOf(500));
        Book book5 = new Book("3434343434348", "hon6", "ore1", 12, BigDecimal.valueOf(500));
        Book book6 = new Book("3434343434349", "hon6", "ore1", 12, BigDecimal.valueOf(500));
        Book book7 = new Book("3434343434350", "hon6", "ore1", 12, BigDecimal.valueOf(500));
        Book book8 = new Book("3434343434351", "hon6", "ore1", 12, BigDecimal.valueOf(500));
        Book book9 = new Book("3434343434352", "hon6", "ore1", 12, BigDecimal.valueOf(500));
        Book book10 = new Book("3434343434353", "hon6", "ore1", 12, BigDecimal.valueOf(500));

        Book book11 = new Book("3434343434347", "hon5", "ore1", 1, BigDecimal.valueOf(500));

        List<Loan> loans = new ArrayList<>();

        LendingEligibilityCheck checks = new LendingEligibilityCheck();
        Loan loan1 = new Loan("M1234", "M0001", book1.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
        Loan loan2 = new Loan("M1235", "M0001", book2.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
        Loan loan3 = new Loan("M1236", "M0001", book3.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
        Loan loan4 = new Loan("M1237", "M0001", book4.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
        Loan loan5 = new Loan("M1238", "M0001", book5.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
        Loan loan6 = new Loan("M1239", "M0001", book6.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
        Loan loan7 = new Loan("M1240", "M0001", book7.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
        Loan loan8 = new Loan("M1241", "M0001", book8.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
        Loan loan9 = new Loan("M1242", "M0001", book9.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
        Loan loan10 = new Loan("M1243", "M0001", book11.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);

        loans.add(loan1);
        loans.add(loan2);
        loans.add(loan3);
        loans.add(loan4);
        loans.add(loan5);
        loans.add(loan6);
        loans.add(loan7);
        loans.add(loan8);
        loans.add(loan9);
        loans.add(loan10);

        //assertTrue(checks.isMaxBookLoanOk(member, loans));
        //assertTrue(checks.isMaxLendingBookOk(book5, loans));
        //assertTrue(checks.doesntReturnedBookNotExcistAndExtended(member, loans));
        //assertTrue(checks.doesntLendSameBookSameMember(member, book5, loans));
        assertFalse(checks.LendingEligibilityOk(member, book11, loans, LocalDate.of(2020, 12, 23)));
    }

    @Test
    public void havingDoesntReturnedAndOverLimitDateTest() {
        Member member = new Member("M0001", "takuya", MemberType.STUDENT);
        Book book1 = new Book("3434343434343", "hon1", "ore1", 12, BigDecimal.valueOf(500));
        Book book2 = new Book("3434343434344", "hon2", "ore1", 12, BigDecimal.valueOf(500));
        Book book3 = new Book("3434343434345", "hon3", "ore1", 12, BigDecimal.valueOf(500));
        Book book4 = new Book("3434343434346", "hon4", "ore1", 12, BigDecimal.valueOf(500));
        Book book5 = new Book("3434343434348", "hon6", "ore1", 12, BigDecimal.valueOf(500));
        Book book6 = new Book("3434343434349", "hon6", "ore1", 12, BigDecimal.valueOf(500));
        Book book7 = new Book("3434343434350", "hon6", "ore1", 12, BigDecimal.valueOf(500));
        Book book8 = new Book("3434343434351", "hon6", "ore1", 12, BigDecimal.valueOf(500));
        Book book9 = new Book("3434343434352", "hon6", "ore1", 12, BigDecimal.valueOf(500));
        Book book10 = new Book("3434343434353", "hon6", "ore1", 12, BigDecimal.valueOf(500));

        Book book11 = new Book("3434343434347", "hon5", "ore1", 12, BigDecimal.valueOf(500));

        List<Loan> loans = new ArrayList<>();

        LendingEligibilityCheck checks = new LendingEligibilityCheck();
//        Loan loan1 = new Loan("M1234", "M0001", book1.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
//        Loan loan2 = new Loan("M1235", "M0001", book2.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
//        Loan loan3 = new Loan("M1236", "M0001", book3.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
//        Loan loan4 = new Loan("M1237", "M0001", book4.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
//        Loan loan5 = new Loan("M1238", "M0001", book5.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
//        Loan loan6 = new Loan("M1239", "M0001", book6.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
//        Loan loan7 = new Loan("M1240", "M0001", book7.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
//        Loan loan8 = new Loan("M1241", "M0001", book8.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
//        Loan loan9 = new Loan("M1242", "M0001", book9.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
        Loan loan10 = new Loan("M1243", "M0001", book10.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);

//        loans.add(loan1);
//        loans.add(loan2);
//        loans.add(loan3);
//        loans.add(loan4);
//        loans.add(loan5);
//        loans.add(loan6);
//        loans.add(loan7);
//        loans.add(loan8);
//        loans.add(loan9);
        loans.add(loan10);

        //assertTrue(checks.isMaxBookLoanOk(member, loans));
        //assertTrue(checks.isMaxLendingBookOk(book5, loans));
        //assertTrue(checks.doesntReturnedBookNotExcistAndExtended(member, loans));
        //assertTrue(checks.doesntLendSameBookSameMember(member, book5, loans));
        assertFalse(checks.LendingEligibilityOk(member, book11, loans, LocalDate.of(2021, 2, 1)));
    }

    @Test
    public void havingDoesntReturnedAndOverLimitOnYesterdayTest() {
        Member member = new Member("M0001", "takuya", MemberType.STUDENT);
        Book book1 = new Book("3434343434343", "hon1", "ore1", 12, BigDecimal.valueOf(500));
        Book book2 = new Book("3434343434344", "hon2", "ore1", 12, BigDecimal.valueOf(500));
        Book book3 = new Book("3434343434345", "hon3", "ore1", 12, BigDecimal.valueOf(500));
        Book book4 = new Book("3434343434346", "hon4", "ore1", 12, BigDecimal.valueOf(500));
        Book book5 = new Book("3434343434348", "hon6", "ore1", 12, BigDecimal.valueOf(500));
        Book book6 = new Book("3434343434349", "hon6", "ore1", 12, BigDecimal.valueOf(500));
        Book book7 = new Book("3434343434350", "hon6", "ore1", 12, BigDecimal.valueOf(500));
        Book book8 = new Book("3434343434351", "hon6", "ore1", 12, BigDecimal.valueOf(500));
        Book book9 = new Book("3434343434352", "hon6", "ore1", 12, BigDecimal.valueOf(500));
        Book book10 = new Book("3434343434353", "hon6", "ore1", 12, BigDecimal.valueOf(500));

        Book book11 = new Book("3434343434347", "hon5", "ore1", 12, BigDecimal.valueOf(500));

        List<Loan> loans = new ArrayList<>();

        LendingEligibilityCheck checks = new LendingEligibilityCheck();
        Loan loan1 = new Loan("M1234", "M0001", book1.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
        Loan loan2 = new Loan("M1235", "M0001", book2.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
        Loan loan3 = new Loan("M1236", "M0001", book3.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
        Loan loan4 = new Loan("M1237", "M0001", book4.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
        Loan loan5 = new Loan("M1238", "M0001", book5.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
        Loan loan6 = new Loan("M1239", "M0001", book6.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
        Loan loan7 = new Loan("M1240", "M0001", book7.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
//        Loan loan8 = new Loan("M1241", "M0001", book8.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
//        Loan loan9 = new Loan("M1242", "M0001", book9.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
//        Loan loan10 = new Loan("M1243", "M0001", book10.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);

        loans.add(loan1);
        loans.add(loan2);
        loans.add(loan3);
        loans.add(loan4);
        loans.add(loan5);
        loans.add(loan6);
        loans.add(loan7);
//        loans.add(loan8);
//        loans.add(loan9);
//        loans.add(loan10);

        //assertTrue(checks.isMaxBookLoanOk(member, loans));
        //assertTrue(checks.isMaxLendingBookOk(book5, loans));
        //assertTrue(checks.doesntReturnedBookNotExcistAndExtended(member, loans));
        //assertTrue(checks.doesntLendSameBookSameMember(member, book5, loans));
        assertFalse(checks.LendingEligibilityOk(member, book11, loans, LocalDate.of(2021, 1, 3)));
    }


    @Test
    public void havingDoesntReturnedAndOverLimitOnTodayTest() {
        Member member = new Member("M0001", "takuya", MemberType.STUDENT);
        Book book1 = new Book("3434343434343", "hon1", "ore1", 12, BigDecimal.valueOf(500));
        Book book2 = new Book("3434343434344", "hon2", "ore1", 12, BigDecimal.valueOf(500));
        Book book3 = new Book("3434343434345", "hon3", "ore1", 12, BigDecimal.valueOf(500));
        Book book4 = new Book("3434343434346", "hon4", "ore1", 12, BigDecimal.valueOf(500));
        Book book5 = new Book("3434343434348", "hon6", "ore1", 12, BigDecimal.valueOf(500));
        Book book6 = new Book("3434343434349", "hon6", "ore1", 12, BigDecimal.valueOf(500));
        Book book7 = new Book("3434343434350", "hon6", "ore1", 12, BigDecimal.valueOf(500));
        Book book8 = new Book("3434343434351", "hon6", "ore1", 12, BigDecimal.valueOf(500));
        Book book9 = new Book("3434343434352", "hon6", "ore1", 12, BigDecimal.valueOf(500));
        Book book10 = new Book("3434343434353", "hon6", "ore1", 12, BigDecimal.valueOf(500));

        Book book11 = new Book("3434343434347", "hon5", "ore1", 12, BigDecimal.valueOf(500));

        List<Loan> loans = new ArrayList<>();

        LendingEligibilityCheck checks = new LendingEligibilityCheck();
        Loan loan1 = new Loan("M1234", "M0001", book1.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
        Loan loan2 = new Loan("M1235", "M0001", book2.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
        Loan loan3 = new Loan("M1236", "M0001", book3.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
        Loan loan4 = new Loan("M1237", "M0001", book4.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
        Loan loan5 = new Loan("M1238", "M0001", book5.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
        Loan loan6 = new Loan("M1239", "M0001", book6.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
        Loan loan7 = new Loan("M1240", "M0001", book7.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
//        Loan loan8 = new Loan("M1241", "M0001", book8.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
//        Loan loan9 = new Loan("M1242", "M0001", book9.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
//        Loan loan10 = new Loan("M1243", "M0001", book10.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);

        loans.add(loan1);
        loans.add(loan2);
        loans.add(loan3);
        loans.add(loan4);
        loans.add(loan5);
        loans.add(loan6);
        loans.add(loan7);
//        loans.add(loan8);
//        loans.add(loan9);
//        loans.add(loan10);

        //assertTrue(checks.isMaxBookLoanOk(member, loans));
        //assertTrue(checks.isMaxLendingBookOk(book5, loans));
        //assertTrue(checks.doesntReturnedBookNotExcistAndExtended(member, loans));
        //assertTrue(checks.doesntLendSameBookSameMember(member, book5, loans));
        assertTrue(checks.LendingEligibilityOk(member, book11, loans, LocalDate.of(2021, 1, 1)));
    }

    @Test
    public void extendedButReturnedBookTest() {
        Member member = new Member("M0001", "takuya", MemberType.STUDENT);
        Book book1 = new Book("3434343434343", "hon1", "ore1", 12, BigDecimal.valueOf(500));
        Book book2 = new Book("3434343434344", "hon2", "ore1", 12, BigDecimal.valueOf(500));
        Book book3 = new Book("3434343434345", "hon3", "ore1", 12, BigDecimal.valueOf(500));
        Book book4 = new Book("3434343434346", "hon4", "ore1", 12, BigDecimal.valueOf(500));
        Book book5 = new Book("3434343434348", "hon6", "ore1", 12, BigDecimal.valueOf(500));
        Book book6 = new Book("3434343434349", "hon6", "ore1", 12, BigDecimal.valueOf(500));
        Book book7 = new Book("3434343434350", "hon6", "ore1", 12, BigDecimal.valueOf(500));
//        Book book8 = new Book("3434343434351", "hon6", "ore1", 12, BigDecimal.valueOf(500));
//        Book book9 = new Book("3434343434352", "hon6", "ore1", 12, BigDecimal.valueOf(500));
//        Book book10 = new Book("3434343434353", "hon6", "ore1", 12, BigDecimal.valueOf(500));

        Book book11 = new Book("3434343434347", "hon5", "ore1", 12, BigDecimal.valueOf(500));

        List<Loan> loans = new ArrayList<>();

        LendingEligibilityCheck checks = new LendingEligibilityCheck();
//        Loan loan1 = new Loan("M1234", "M0001", book1.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
//        Loan loan2 = new Loan("M1235", "M0001", book2.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
//        Loan loan3 = new Loan("M1236", "M0001", book3.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
//        Loan loan4 = new Loan("M1237", "M0001", book4.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
//        Loan loan5 = new Loan("M1238", "M0001", book5.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
        Loan loan6 = new Loan("M1239", "M0001", book6.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), LocalDate.of(2021,1,24), true);
        Loan loan7 = new Loan("M1240", "M0001", book7.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), LocalDate.of(2021,1,22), true);
//        Loan loan8 = new Loan("M1241", "M0001", book8.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
//        Loan loan9 = new Loan("M1242", "M0001", book9.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
//        Loan loan10 = new Loan("M1243", "M0001", book10.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);

//        loans.add(loan1);
//        loans.add(loan2);
//        loans.add(loan3);
//        loans.add(loan4);
//        loans.add(loan5);
        loans.add(loan6);
        loans.add(loan7);
//        loans.add(loan8);
//        loans.add(loan9);
//        loans.add(loan10);

        //assertTrue(checks.isMaxBookLoanOk(member, loans));
        //assertTrue(checks.isMaxLendingBookOk(book5, loans));
        //assertTrue(checks.doesntReturnedBookNotExcistAndExtended(member, loans));
        //assertTrue(checks.doesntLendSameBookSameMember(member, book5, loans));
        assertTrue(checks.LendingEligibilityOk(member, book11, loans, LocalDate.of(2021, 1, 30)));
    }

    @Test
    public void sameBookLendTest() {
        Member member = new Member("M0001", "takuya", MemberType.STUDENT);
        Book book1 = new Book("3434343434343", "hon1", "ore1", 12, BigDecimal.valueOf(500));
        Book book2 = new Book("3434343434344", "hon2", "ore1", 12, BigDecimal.valueOf(500));
        Book book3 = new Book("3434343434345", "hon3", "ore1", 12, BigDecimal.valueOf(500));
        Book book4 = new Book("3434343434346", "hon4", "ore1", 12, BigDecimal.valueOf(500));
        Book book5 = new Book("3434343434348", "hon6", "ore1", 12, BigDecimal.valueOf(500));
        Book book6 = new Book("3434343434349", "hon6", "ore1", 12, BigDecimal.valueOf(500));
        Book book7 = new Book("3434343434350", "hon6", "ore1", 12, BigDecimal.valueOf(500));
//        Book book8 = new Book("3434343434351", "hon6", "ore1", 12, BigDecimal.valueOf(500));
//        Book book9 = new Book("3434343434352", "hon6", "ore1", 12, BigDecimal.valueOf(500));
//        Book book10 = new Book("3434343434353", "hon6", "ore1", 12, BigDecimal.valueOf(500));

        Book book11 = new Book("3434343434343", "hon1", "ore1", 12, BigDecimal.valueOf(500));

        List<Loan> loans = new ArrayList<>();

        LendingEligibilityCheck checks = new LendingEligibilityCheck();
        Loan loan1 = new Loan("M1234", "M0001", book1.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
//        Loan loan2 = new Loan("M1235", "M0001", book2.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
//        Loan loan3 = new Loan("M1236", "M0001", book3.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
//        Loan loan4 = new Loan("M1237", "M0001", book4.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
//        Loan loan5 = new Loan("M1238", "M0001", book5.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
        Loan loan6 = new Loan("M1239", "M0001", book6.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), LocalDate.of(2021,1,24), true);
        Loan loan7 = new Loan("M1240", "M0001", book7.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), LocalDate.of(2021,1,22), true);
//        Loan loan8 = new Loan("M1241", "M0001", book8.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
//        Loan loan9 = new Loan("M1242", "M0001", book9.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);
//        Loan loan10 = new Loan("M1243", "M0001", book10.isbn(), LocalDate.of(2020,12,12), checks.calculateDueDate(member, LocalDate.of(2020,12,12)), null, false);

        loans.add(loan1);
//        loans.add(loan2);
//        loans.add(loan3);
//        loans.add(loan4);
//        loans.add(loan5);
        loans.add(loan6);
        loans.add(loan7);
//        loans.add(loan8);
//        loans.add(loan9);
//        loans.add(loan10);

        //assertTrue(checks.isMaxBookLoanOk(member, loans));
        //assertTrue(checks.isMaxLendingBookOk(book5, loans));
        //assertTrue(checks.doesntReturnedBookNotExcistAndExtended(member, loans));
        //assertTrue(checks.doesntLendSameBookSameMember(member, book5, loans));
        assertFalse(checks.LendingEligibilityOk(member, book11, loans, LocalDate.of(2020, 12, 13)));
    }

    @Test
    public void regularDueDateTest() {
        Member member = new Member("M0001", "takuya", MemberType.REGULAR);
        LocalDate loanDate = LocalDate.of(2020,1,1);
        LendingEligibilityCheck checks = new LendingEligibilityCheck();
        assertEquals(LocalDate.of(2020,1,15), checks.calculateDueDate(member, loanDate));
    }

    @Test
    public void studentDueDateTest() {
        Member member = new Member("M0001", "takuya", MemberType.STUDENT);
        LocalDate loanDate = LocalDate.of(2020,1,1);
        LendingEligibilityCheck checks = new LendingEligibilityCheck();
        assertEquals(LocalDate.of(2020,1,22), checks.calculateDueDate(member, loanDate));
    }

    @Test
    public void DueDateOnLeapYearTest() {
        Member member = new Member("M0001", "takuya", MemberType.REGULAR);
        LocalDate loanDate = LocalDate.of(2024,2,20);
        LendingEligibilityCheck checks = new LendingEligibilityCheck();
        assertEquals(LocalDate.of(2024,3,5), checks.calculateDueDate(member, loanDate));
    }



}

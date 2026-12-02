import org.example.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.math.BigDecimal;

import static java.beans.Beans.isInstanceOf;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.*;

public class BookAndMemberTest {

    @ParameterizedTest
    @CsvSource({"null, title, takuya, 3, 2",
                "1212121212, title, takuya, 3, 2",
                "1231231231231212, title, takuya, 3, 2",
                "asasaasasasaasa, title, takuya, 3, 2"
                })
    public void ISBNNullTest(String isbn, String title, String takuya, int totalcopies, BigDecimal price) {
        assertThatThrownBy(() -> new Book(isbn, title, takuya, totalcopies, price))
                .isInstanceOf(IllegalArgumentException.class);
//        BookRule bookRule = new BookRule();
//        Book book = new Book(null, "title", "takuya", 3, BigDecimal.valueOf(2));
//
//        assertFalse(book);
//
//        assertThatThrownBy()
    }

    @Test
    public void ISBNEmptyTest() {
        BookRule bookRule = new BookRule();
        Book book = new Book("", "title", "takuya", 3, BigDecimal.valueOf(2));

        assertFalse(bookRule.isBookOk(book));
    }

    @Test
    public void ISBN12Test() {
        BookRule bookRule = new BookRule();
        Book book = new Book("34A434343434", "title", "takuya", 3, BigDecimal.valueOf(2));

        assertFalse(bookRule.isBookOk(book));
    }

    @Test
    public void ISBN14Test() {
        BookRule bookRule = new BookRule();
        Book book = new Book("34343434343423", "title", "takuya", 3, BigDecimal.valueOf(2));

        assertFalse(bookRule.isBookOk(book));
    }

    @Test
    public void ISBNNotNumberTest() {
        BookRule bookRule = new BookRule();
        Book book = new Book("abcdefghijklm", "title", "takuya", 3, BigDecimal.valueOf(2));

        assertFalse(bookRule.isBookOk(book));
    }

    @Test
    public void ISBNNTrueTest() {
        BookRule bookRule = new BookRule();
        Book book = new Book("3434343434343", "title", "takuya", 3, BigDecimal.valueOf(2));

        assertTrue(bookRule.isBookOk(book));
    }

    @Test
    public void TitleNullTest() {
        BookRule bookRule = new BookRule();
        Book book = new Book("3434343434343", null, "takuya", 3, BigDecimal.valueOf(2));

        assertFalse(bookRule.isBookOk(book));
    }

    @Test
    public void TitleEmptyTest() {
        BookRule bookRule = new BookRule();
        Book book = new Book("3434343434343", "", "takuya", 3, BigDecimal.valueOf(2));

        assertFalse(bookRule.isBookOk(book));
    }

    @Test
    public void TitleSpaceTest() {
        BookRule bookRule = new BookRule();
        Book book = new Book("3434343434343", " ", "takuya", 3, BigDecimal.valueOf(2));

        assertFalse(bookRule.isBookOk(book));
    }

    @Test
    public void TitleOver201Test() {
        BookRule bookRule = new BookRule();
        Book book = new Book("3434343434343", "jhsdfjhfdshjkdfsjhkdfsjkhsdfjkhfdsjkhdfsjhkdsfjhksdfjhkdsfjhksdfhjksdfjhkfsdhjksdfhjkfdsjhksdfjhksdfhjkdfsjhksdfjhkdsfjhksdfjhkdfsjhkdsfjhksdfjhksdfhjksdfjhkfdshjkdsfhjksdfjhksdfjhkdfjhkdfsjhkdfshjkdsfjhkdfshjkdsfjhkdsfjhkdfsjhksdfjhksdfhjkdsfhjksfdhjksdfhjksdfjhkdsfjhksdfjhksfdjhksdfhjksdfjhksdfkjhsdfhjksdfjhkdfsjhkfsdjkhdsfjkhdfsjkhsdfjhkdsfhjkdfshjkdfsjhkdsfjkhdsfjkhdsfhjkdsfhjkdsfhjkdfsjkhdsfhjkfds", "takuya", 3, BigDecimal.valueOf(2));

        assertFalse(bookRule.isBookOk(book));
    }

    @Test
    public void TitleEquals200Test() {
        BookRule bookRule = new BookRule();
        Book book = new Book("3434343434343", "OhbVrpoiVgRVIfLBcbfnoGMbJmTPSIAoCLrZaWZkSBvrjnWvgfygwwMqZcUDIhyfJsONxKmTecQoXsfogyrDOxkxwnQrSRPeMOkIUpkDyrOSJoRuXXdocZuzrenKTunPFzPDjqipVJIqVLBLzxoiGFfWdhjOkYRBMeyyMDHqJaRUhRIWrXPvhsBkDaUUqGWlGgOtOGMm", "takuya", 3, BigDecimal.valueOf(2));

        assertTrue(bookRule.isBookOk(book));
    }

    @Test
    public void TotalCopies1Test() {
        BookRule bookRule = new BookRule();
        Book book = new Book("3434343434343", "asddd", "takuya", -1, BigDecimal.valueOf(2));

        assertFalse(bookRule.isBookOk(book));
    }

    @Test
    public void TotalCopies0Test() {
        BookRule bookRule = new BookRule();
        Book book = new Book("3434343434343", "asddd", "takuya", 0, BigDecimal.valueOf(2));

        assertTrue(bookRule.isBookOk(book));
    }

    @Test
    public void Price0Test() {
        BookRule bookRule = new BookRule();
        Book book = new Book("3434343434343", "asddd", "takuya", 0, BigDecimal.valueOf(0));

        assertFalse(bookRule.isBookOk(book));
    }

    @Test
    public void PriceMinus1Test() {
        BookRule bookRule = new BookRule();
        Book book = new Book("3434343434343", "asddd", "takuya", 0, BigDecimal.valueOf(-1));

        assertFalse(bookRule.isBookOk(book));
    }

    @Test
    public void PriceNullTest() {
        BookRule bookRule = new BookRule();
        Book book = new Book("3434343434343", "asddd", "takuya", 0, null);

        assertFalse(bookRule.isBookOk(book));
    }

    @Test
    public void MemberIdMoo1Test() {
        MemberRule memberRule = new MemberRule();

        Member member = new Member("M001", "takuya", MemberType.REGULAR);


        assertFalse(memberRule.ismemberIdOk(member));
    }

    @Test
    public void MemberIdmoo1Test() {
        MemberRule memberRule = new MemberRule();

        Member member = new Member("m0001", "takuya", MemberType.REGULAR);


        assertFalse(memberRule.ismemberIdOk(member));
    }

    @Test
    public void MemberIdXoo1Test() {
        MemberRule memberRule = new MemberRule();

        Member member = new Member("X0001", "takuya", MemberType.REGULAR);

        assertFalse(memberRule.ismemberIdOk(member));
    }

    @Test
    public void MemberIdM00001Test() {
        MemberRule memberRule = new MemberRule();

        Member member = new Member("M00001", "takuya", MemberType.REGULAR);

        assertFalse(memberRule.ismemberIdOk(member));
    }

    @Test
    public void MemberIdM0001Test() {
        MemberRule memberRule = new MemberRule();

        Member member = new Member("M0001", "takuya", MemberType.REGULAR);

        assertTrue(memberRule.ismemberIdOk(member));
    }
}

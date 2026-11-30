package org.example;

import java.math.BigDecimal;
import java.util.regex.Pattern;

public class BookRule {

    public boolean isIsbnOk(Book book) {
        String[] separatedIsbn = book.isbn().split("");
        for (String eachString : separatedIsbn) {
            if (checkInteger(eachString)) {
                return true;
            }
        }
        return false;
    }

    public static boolean checkInteger(String string) {
        boolean res = true;

        Pattern pattern = Pattern.compile("^[0-9]+$|-[0-9]+$");
        res = pattern.matcher(string).matches();

        return res;
    }

    public boolean isTitleOk(Book book) {
        String[] separatedTitle = book.title().split("");
        return separatedTitle.length < 201 && !book.title().isEmpty();
    }

    public boolean isAuthorOk(Book book) {
        return !book.author().isEmpty();
    }

    public boolean isTotalCopiesOk(Book book) {
        return book.totalCopies() >= 0;
    }

    public boolean isPriceOK(Book book) {
        return book.price().compareTo(BigDecimal.ZERO) > 0;
    }


}

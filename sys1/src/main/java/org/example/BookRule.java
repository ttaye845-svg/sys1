package org.example;

import java.io.IOError;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.regex.Pattern;

public class BookRule {

    public boolean isIsbnOk(Book book) {
        try {
            int count = 0;
            String[] separatedIsbn = book.isbn().split("");
            for (String eachString : separatedIsbn) {
                if (checkInteger(eachString)) {
                    count++;
                }
            }

            return count == 13 && book.isbn().length() == 13;

        } catch (IllegalArgumentException | NullPointerException e) {
            System.out.println("むり");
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
        try {
            String[] separatedTitle = book.title().split("");
            return separatedTitle.length < 201 && !book.title().isEmpty() && !(book.title().isBlank());
        } catch (IllegalArgumentException | NullPointerException e) {
            System.out.println("むり");
            return false;
        }
    }

    public boolean isAuthorOk(Book book) {
        try {
            return !book.author().isEmpty();
        } catch (IllegalArgumentException | NullPointerException e) {
            System.out.println("むり");
            return false;
        }
    }

    public boolean isTotalCopiesOk(Book book) {
        return book.totalCopies() >= 0;
    }

    public boolean isPriceOK(Book book) {
        try {
            return book.price().compareTo(BigDecimal.ZERO) > 0;
        } catch (IllegalArgumentException | NullPointerException e) {
            System.out.println("むり");
        }
        return false;
    }

    public boolean isBookOk(Book book) {
        return isIsbnOk(book) && isAuthorOk(book) && isPriceOK(book) && isTitleOk(book) && isTotalCopiesOk(book);
    }


}

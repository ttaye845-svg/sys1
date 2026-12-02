package org.example;

import java.math.BigDecimal;

public record Book(String isbn, String title, String author, int totalCopies, BigDecimal price) {
    public Book {
        if (isbn == null || isbn.length() != 13 || !isbn.matches("\\d+")) {
            throw new IllegalArgumentException(
                    "isbnは13桁の数字である必要があります。 ISBN: "  + isbn
            );
        }

        if (title == null || title.isBlank() || title.length() > 200) {
            throw new IllegalArgumentException(
                    "titleは空/空白以外の200文字以下である必要があります。 Title: "  + title
            );
        }

        if(author == null || author.isBlank()) {
            throw new IllegalArgumentException(
                    "authorは空/空白以外である必要があります。 Author: "  + author
            );
        }

        if (totalCopies < 0) {
            throw new IllegalArgumentException(
                    "totalcopiesは0以上である必要があります。 totalCopies: "  + totalCopies
            );
        }

        if (price == null || price.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                    "priceは0より大きい必要があります。 Price: "  + price
            );
        }


    }

}



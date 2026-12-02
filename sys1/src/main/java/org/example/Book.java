package org.example;

import java.math.BigDecimal;

public record Book(String isbn, String title, String author, int totalCopies, BigDecimal price) {
    public Book {
        if(isbn == null || isbn.length() != 13 ) {
            throw new IllegalArgumentException(
                    "入力は13桁の数字である必要があります"  + isbn
            );
        };

    }

}



package org.example;

import java.math.BigDecimal;

public record Book(String isbn, String title, String author, int totalCopies, BigDecimal price) {
}



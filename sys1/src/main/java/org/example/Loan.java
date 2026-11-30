package org.example;

import java.time.LocalDate;
import java.util.Date;

public record Loan(String loanId, String memberId, String isbn, LocalDate loanDate, LocalDate dueDate, LocalDate returnDate, boolean extended) {
}

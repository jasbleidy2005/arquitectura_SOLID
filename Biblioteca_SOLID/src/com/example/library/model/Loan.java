
package com.example.library.model;

import java.time.LocalDate;
import java.util.Objects;

/** Entidad Loan (transacción).*/
public class Loan {
    public enum Status { BORROWED, RETURNED }

    private final String id;
    private final String bookId;
    private final String userId;
    private final LocalDate borrowDate;
    private final LocalDate dueDate;
    private LocalDate returnDate;
    private Status status;

    public Loan(String id, String bookId, String userId, LocalDate borrowDate, LocalDate dueDate) {
        this.id = Objects.requireNonNull(id);
        this.bookId = Objects.requireNonNull(bookId);
        this.userId = Objects.requireNonNull(userId);
        this.borrowDate = Objects.requireNonNull(borrowDate);
        this.dueDate = Objects.requireNonNull(dueDate);
        this.status = Status.BORROWED;
    }

    public String getId() { return id; }
    public String getBookId() { return bookId; }
    public String getUserId() { return userId; }
    public LocalDate getBorrowDate() { return borrowDate; }
    public LocalDate getDueDate() { return dueDate; }
    public LocalDate getReturnDate() { return returnDate; }
    public Status getStatus() { return status; }

    public void markReturned(LocalDate returnDate) {
        if (status == Status.RETURNED) throw new IllegalStateException("Loan already returned");
        this.returnDate = Objects.requireNonNull(returnDate);
        this.status = Status.RETURNED;
    }

    @Override
    public String toString() {
        return String.format("Loan{id=%s, bookId=%s, userId=%s, borrow=%s, due=%s, return=%s, status=%s}",
                id, bookId, userId, borrowDate, dueDate, returnDate, status);
    }
}

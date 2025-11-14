
package com.example.library.service;

import com.example.library.model.Loan;

import java.time.LocalDate;
import java.util.List;

public interface LoanService {
    Loan borrowBook(String userId, String bookId, LocalDate borrowDate, LocalDate dueDate);
    Loan returnBook(String loanId, LocalDate returnDate);
    List<Loan> getLoansByUser(String userId);
    List<Loan> getAllLoans();
}


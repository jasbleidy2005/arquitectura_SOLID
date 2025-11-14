
package com.example.library.service.impl;

import com.example.library.model.Book;
import com.example.library.model.Loan;
import com.example.library.model.User;
import com.example.library.repository.BookRepository;
import com.example.library.repository.LoanRepository;
import com.example.library.repository.UserRepository;
import com.example.library.service.LoanService;
import com.example.library.service.NotificationService;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

/**
 * Servicio de préstamos; orquesta repositorios y notificaciones.
 * Aplica Dependency Inversion: depende de abstracciones (repos + notification).
 */
public class DefaultLoanService implements LoanService {
    private final LoanRepository loanRepo;
    private final BookRepository bookRepo;
    private final UserRepository userRepo;
    private final NotificationService notifier;

    public DefaultLoanService(LoanRepository loanRepo, BookRepository bookRepo, UserRepository userRepo, NotificationService notifier) {
        this.loanRepo = loanRepo;
        this.bookRepo = bookRepo;
        this.userRepo = userRepo;
        this.notifier = notifier;
    }

    @Override
    public Loan borrowBook(String userId, String bookId, LocalDate borrowDate, LocalDate dueDate) {
        User user = userRepo.findById(userId).orElseThrow(() -> new IllegalArgumentException("User not found: " + userId));
        Book book = bookRepo.findById(bookId).orElseThrow(() -> new IllegalArgumentException("Book not found: " + bookId));

        if (book.getAvailableCopies() <= 0) throw new IllegalStateException("No copies available for book: " + book.getTitle());

        // reduce copies
        book.decreaseAvailable();
        bookRepo.save(book);

        Loan loan = new Loan(UUID.randomUUID().toString(), book.getId(), user.getId(), borrowDate, dueDate);
        loanRepo.save(loan);

        notifier.notifyBorrow(user.getEmail(), book.getTitle(), dueDate.toString());

        return loan;
    }

    @Override
    public Loan returnBook(String loanId, LocalDate returnDate) {
        Loan loan = loanRepo.findById(loanId).orElseThrow(() -> new IllegalArgumentException("Loan not found: " + loanId));
        if (loan.getStatus() == Loan.Status.RETURNED) throw new IllegalStateException("Loan already returned");

        Book book = bookRepo.findById(loan.getBookId()).orElseThrow(() -> new IllegalArgumentException("Book not found: " + loan.getBookId()));
        User user = userRepo.findById(loan.getUserId()).orElseThrow(() -> new IllegalArgumentException("User not found: " + loan.getUserId()));

        // marcar retorno y aumentar copias
        loan.markReturned(returnDate);
        loanRepo.update(loan);

        book.increaseAvailable();
        bookRepo.save(book);

        notifier.notifyReturn(user.getEmail(), book.getTitle(), returnDate.toString());
        return loan;
    }

    @Override
    public List<Loan> getLoansByUser(String userId) {
        return loanRepo.findByUserId(userId);
    }

    @Override
    public List<Loan> getAllLoans() {
        return loanRepo.findAll();
    }
}

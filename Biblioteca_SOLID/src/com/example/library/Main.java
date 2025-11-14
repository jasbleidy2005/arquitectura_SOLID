package com.example.library;

import com.example.library.model.Book;
import com.example.library.model.Loan;
import com.example.library.model.User;
import com.example.library.repository.InMemoryBookRepository;
import com.example.library.repository.InMemoryLoanRepository;
import com.example.library.repository.InMemoryUserRepository;
import com.example.library.service.BookService;
import com.example.library.service.LoanService;
import com.example.library.service.NotificationService;
import com.example.library.service.UserService;
import com.example.library.service.impl.ConsoleNotificationService;
import com.example.library.service.impl.DefaultBookService;
import com.example.library.service.impl.DefaultLoanService;
import com.example.library.service.impl.DefaultUserService;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

/** Demo app para probar funcionalidades. */
public class Main {
    public static void main(String[] args) {
        // Repos (inyección manual)
        var bookRepo = new InMemoryBookRepository();
        var userRepo = new InMemoryUserRepository();
        var loanRepo = new InMemoryLoanRepository();

        // Services
        NotificationService notif = new ConsoleNotificationService();
        BookService bookService = new DefaultBookService(bookRepo);
        UserService userService = new DefaultUserService(userRepo);
        LoanService loanService = new DefaultLoanService(loanRepo, bookRepo, userRepo, notif);

        // Crear datos
        Book b1 = new Book(UUID.randomUUID().toString(), "Clean Code", "Robert C. Martin", 3);
        Book b2 = new Book(UUID.randomUUID().toString(), "Domain-Driven Design", "Eric Evans", 2);
        bookService.addBook(b1);
        bookService.addBook(b2);

        User u1 = new User(UUID.randomUUID().toString(), "María Pérez", "maria@example.com");
        User u2 = new User(UUID.randomUUID().toString(), "Juan Gómez", "juan@example.com");
        userService.registerUser(u1);
        userService.registerUser(u2);

        // Préstamo
        System.out.println("\n--- PRESTAMOS ---");
        loanService.borrowBook(u1.getId(), b1.getId(), LocalDate.now(), LocalDate.now().plusDays(14));
        loanService.borrowBook(u2.getId(), b1.getId(), LocalDate.now(), LocalDate.now().plusDays(7));

        // Mostrar estado libros
        System.out.println("\nLibros:");
        bookService.listAll().forEach(System.out::println);

        // Listar préstamos de usuario
        System.out.println("\nPréstamos de " + u1.getName() + ":");
        List<Loan> loansUser1 = loanService.getLoansByUser(u1.getId());
        loansUser1.forEach(System.out::println);

        // Devolver un libro
        System.out.println("\n--- DEVOLUCIÓN ---");
        String loanId = loansUser1.get(0).getId();
        loanService.returnBook(loanId, LocalDate.now().plusDays(3));

        // Estado final
        System.out.println("\nEstado final de libros:");
        bookService.listAll().forEach(System.out::println);

        System.out.println("\nTodos los préstamos:");
        loanService.getAllLoans().forEach(System.out::println);
    }
}


package com.example.library.model;

import java.util.Objects;

/** Entidad Book. */
public class Book {
    private final String id;
    private final String title;
    private final String author;
    private final int totalCopies;
    private int availableCopies;

    public Book(String id, String title, String author, int totalCopies) {
        if (totalCopies < 0) throw new IllegalArgumentException("totalCopies must be >= 0");
        this.id = Objects.requireNonNull(id);
        this.title = Objects.requireNonNull(title);
        this.author = Objects.requireNonNull(author);
        this.totalCopies = totalCopies;
        this.availableCopies = totalCopies;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public int getTotalCopies() { return totalCopies; }
    public int getAvailableCopies() { return availableCopies; }

    public void decreaseAvailable() {
        if (availableCopies <= 0) throw new IllegalStateException("No copies available");
        availableCopies--;
    }

    public void increaseAvailable() {
        if (availableCopies >= totalCopies) throw new IllegalStateException("Available copies cannot exceed total");
        availableCopies++;
    }

    @Override
    public String toString() {
        return String.format("Book{id=%s, title='%s', author='%s', available=%d/%d}", id, title, author, availableCopies, totalCopies);
    }
}

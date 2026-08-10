package com.library.entity;

import java.io.Serializable;
import java.util.Objects;

/**
 * Represents a book in the library system.
 * Immutable class for book information with validation.
 */
public class Book implements Comparable<Book>, Serializable {
    private static final long serialVersionUID = 1L;
    
    private final String bookId;
    private final String title;
    private final String author;
    private final String isbn;
    private final int totalCopies;
    private int availableCopies;
    private final int publicationYear;
    
    /**
     * Constructor for Book with validation.
     * 
     * @param bookId unique identifier for the book
     * @param title title of the book
     * @param author author of the book
     * @param isbn ISBN of the book
     * @param totalCopies total number of copies in library
     * @param publicationYear year the book was published
     * @throws IllegalArgumentException if validation fails
     */
    public Book(String bookId, String title, String author, String isbn, 
                int totalCopies, int publicationYear) {
        if (bookId == null || bookId.trim().isEmpty()) {
            throw new IllegalArgumentException("Book ID cannot be null or empty");
        }
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be null or empty");
        }
        if (author == null || author.trim().isEmpty()) {
            throw new IllegalArgumentException("Author cannot be null or empty");
        }
        if (isbn == null || isbn.trim().isEmpty()) {
            throw new IllegalArgumentException("ISBN cannot be null or empty");
        }
        if (totalCopies <= 0) {
            throw new IllegalArgumentException("Total copies must be greater than 0");
        }
        if (publicationYear < 1000 || publicationYear > 2100) {
            throw new IllegalArgumentException("Publication year must be between 1000 and 2100");
        }
        
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.totalCopies = totalCopies;
        this.availableCopies = totalCopies;
        this.publicationYear = publicationYear;
    }
    
    // Getters
    public String getBookId() {
        return bookId;
    }
    
    public String getTitle() {
        return title;
    }
    
    public String getAuthor() {
        return author;
    }
    
    public String getIsbn() {
        return isbn;
    }
    
    public int getTotalCopies() {
        return totalCopies;
    }
    
    public int getAvailableCopies() {
        return availableCopies;
    }
    
    public int getPublicationYear() {
        return publicationYear;
    }
    
    public int getBorrowedCopies() {
        return totalCopies - availableCopies;
    }
    
    /**
     * Decreases available copies when a book is borrowed.
     * 
     * @throws IllegalStateException if no copies are available
     */
    public void borrowCopy() {
        if (availableCopies <= 0) {
            throw new IllegalStateException("No available copies of this book");
        }
        availableCopies--;
    }
    
    /**
     * Increases available copies when a book is returned.
     * 
     * @throws IllegalStateException if returning would exceed total copies
     */
    public void returnCopy() {
        if (availableCopies >= totalCopies) {
            throw new IllegalStateException("Cannot return more copies than total");
        }
        availableCopies++;
    }
    
    @Override
    public int compareTo(Book other) {
        return this.title.compareToIgnoreCase(other.title);
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Book book = (Book) o;
        return Objects.equals(bookId, book.bookId);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(bookId);
    }
    
    @Override
    public String toString() {
        return "Book{" +
                "bookId='" + bookId + '\'' +
                ", title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", isbn='" + isbn + '\'' +
                ", availableCopies=" + availableCopies +
                ", totalCopies=" + totalCopies +
                ", publicationYear=" + publicationYear +
                '}';
    }
}

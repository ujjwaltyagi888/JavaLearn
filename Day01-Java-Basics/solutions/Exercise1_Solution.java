package com.learn.day01.solutions;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

// 1. Create the Book class
class Book {
    private final String title;
    private final String author;

    public Book(String title, String author) {
        this.title = title;
        this.author = author;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    @Override
    public String toString() {
        return "Book{" +
                "title='" + title + '\'' +
                ", author='" + author + '\'' +
                '}';
    }

    // 2. Override equals()
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Book book = (Book) o;
        return Objects.equals(title, book.title) &&
               Objects.equals(author, book.author);
    }

    // 2. Override hashCode()
    @Override
    public int hashCode() {
        return Objects.hash(title, author);
    }
}

public class Exercise1_Solution {
    public static void main(String[] args) {
        // 3. Create two identical book instances
        Book book1 = new Book("Effective Java", "Joshua Bloch");
        Book book2 = new Book("Effective Java", "Joshua Bloch");

        System.out.println("book1 equals book2: " + book1.equals(book2)); // Should be true
        System.out.println("book1 == book2: " + (book1 == book2));       // Should be false

        // 4. Create a HashSet and add one book
        Set<Book> bookSet = new HashSet<>();
        bookSet.add(book1);

        System.out.println("Book set: " + bookSet);

        // 5. Check if the set contains the second book
        // This works because we correctly implemented hashCode() and equals()
        System.out.println("Set contains book2? " + bookSet.contains(book2)); // Should be true
    }
}

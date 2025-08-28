package com.example.books;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

@Service
public class BookService {

    // Static in-memory store as per requirement
    private static final List<Book> books = new CopyOnWriteArrayList<>();
    private static final AtomicInteger idSeq = new AtomicInteger(1);

    public BookService() {
        // Seed with a couple of books for easy testing
        if (books.isEmpty()) {
            books.add(new Book(idSeq.getAndIncrement(), "Clean Code", "Robert C. Martin", 450.0));
            books.add(new Book(idSeq.getAndIncrement(), "Effective Java", "Joshua Bloch", 700.0));
        }
    }

    public Book add(Book book) {
        if (book.getId() == null) {
            book.setId(idSeq.getAndIncrement());
        }
        books.add(book);
        return book;
    }

    public List<Book> findAll() {
        // Return a sorted copy by id
        return books.stream()
                .sorted(Comparator.comparing(Book::getId))
                .collect(Collectors.toList());
    }

    public Optional<Book> findById(Integer id) {
        return books.stream().filter(b -> b.getId().equals(id)).findFirst();
    }

    public Optional<Book> update(Integer id, Book incoming) {
        return findById(id).map(existing -> {
            existing.setTitle(incoming.getTitle());
            existing.setAuthor(incoming.getAuthor());
            existing.setPrice(incoming.getPrice());
            return existing;
        });
    }

    public boolean delete(Integer id) {
        return books.removeIf(b -> b.getId().equals(id));
    }

    public List<Book> findByAuthor(String author) {
        String a = author == null ? "" : author.trim().toLowerCase();
        return books.stream()
                .filter(b -> b.getAuthor() != null && b.getAuthor().toLowerCase().contains(a))
                .sorted(Comparator.comparing(Book::getId))
                .collect(Collectors.toList());
    }

    public List<Book> findCheaperThan(double price) {
        return books.stream()
                .filter(b -> b.getPrice() != null && b.getPrice() < price)
                .sorted(Comparator.comparing(Book::getPrice))
                .collect(Collectors.toList());
    }
}

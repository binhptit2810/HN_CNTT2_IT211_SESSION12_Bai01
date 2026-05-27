package com.attraction.session12_bai01.service;

import com.attraction.session12_bai01.model.Book;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class BookService {
    private final List<Book> books = new ArrayList<>();
    private final AtomicLong idSequence = new AtomicLong(0);

    public List<Book> findAll() {
        return new ArrayList<>(books);
    }

    public Optional<Book> findById(Long id) {
        return books.stream().filter(book -> book.getId().equals(id)).findFirst();
    }

    public Optional<Book> create(Book book) {
        if (!isValid(book)) {
            return Optional.empty();
        }

        long newId = idSequence.incrementAndGet();
        Book created = new Book(newId, book.getTitle(), book.getAuthor(), book.getPrice());
        books.add(created);
        return Optional.of(created);
    }

    public Optional<Book> update(Long id, Book book) {
        if (!isValid(book)) {
            return Optional.empty();
        }

        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getId().equals(id)) {
                Book updated = new Book(id, book.getTitle(), book.getAuthor(), book.getPrice());
                books.set(i, updated);
                return Optional.of(updated);
            }
        }
        return Optional.empty();
    }

    public boolean delete(Long id) {
        return books.removeIf(book -> book.getId().equals(id));
    }

    private boolean isValid(Book book) {
        if (book == null) {
            return false;
        }
        if (book.getTitle() == null || book.getTitle().trim().isEmpty()) {
            return false;
        }
        if (book.getAuthor() == null || book.getAuthor().trim().isEmpty()) {
            return false;
        }
        return book.getPrice() != null && book.getPrice() >= 0;
    }
}


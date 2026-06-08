package com.rikkei.bai1.service;

import com.rikkei.bai1.model.Book;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class BookService {
    private final List<Book> books = new ArrayList<>();
    private long idCounter = 1;

    public List<Book> getAll() {
        return books;
    }

    public Optional<Book> getById(Long id) {
        return books.stream().filter(b -> b.getId().equals(id)).findFirst();
    }

    public Book save(Book book) {
        book.setId(idCounter++);
        books.add(book);
        return book;
    }

    public Book update(Long id, Book bookDetails) {
        Optional<Book> existing = getById(id);
        if (existing.isPresent()) {
            Book b = existing.get();
            b.setTitle(bookDetails.getTitle());
            b.setAuthor(bookDetails.getAuthor());
            b.setPrice(bookDetails.getPrice());
            return b;
        }
        return null;
    }

    public boolean delete(Long id) {
        return books.removeIf(b -> b.getId().equals(id));
    }
}

package com.attraction.session12_bai01;

import com.attraction.session12_bai01.model.Book;
import com.attraction.session12_bai01.service.BookService;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BookControllerTests {

    @Test
    void createAndFindBook() {
        BookService service = new BookService();
        Book book = new Book(null, "Clean Code", "Robert C. Martin", 25.5);

        Optional<Book> created = service.create(book);

        assertTrue(created.isPresent());
        assertTrue(created.get().getId() > 0);
        assertEquals(1, service.findAll().size());
    }

    @Test
    void updateAndDeleteBook() {
        BookService service = new BookService();
        Book book = new Book(null, "Original", "Author", 10.0);
        long id = service.create(book).orElseThrow().getId();

        Optional<Book> updated = service.update(id, new Book(null, "Updated", "Author", 12.0));
        assertTrue(updated.isPresent());
        assertEquals("Updated", updated.get().getTitle());

        boolean deleted = service.delete(id);
        assertTrue(deleted);
        assertFalse(service.findById(id).isPresent());
    }

    @Test
    void invalidBookIsRejected() {
        BookService service = new BookService();
        Optional<Book> created = service.create(new Book(null, "", "", -1.0));

        assertTrue(created.isEmpty());
        assertEquals(0, service.findAll().size());
    }
}

package com.example.booksauthors.service;

import com.example.booksauthors.model.Author;
import com.example.booksauthors.model.Book;
import com.example.booksauthors.repository.BookRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class BookServiceTest {

    @Mock
    private BookRepository bookRepository;

    @InjectMocks
    private BookService bookService;

    private Author testAuthor;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        testAuthor = new Author(1L, "Author One", "American");
    }

    @Test
    void testGetAllBooks() {
        Book b1 = new Book(1L, "Book One", "ISBN-111", "Sci-Fi", 12.99, testAuthor);
        Book b2 = new Book(2L, "Book Two", "ISBN-222", "Drama", 15.00, testAuthor);

        when(bookRepository.findAll()).thenReturn(Arrays.asList(b1, b2));

        List<Book> books = bookService.getAllBooks();
        assertEquals(2, books.size());
        assertEquals("Book One", books.get(0).getTitle());
    }

    @Test
    void testGetBookById() {
        Book b = new Book(1L, "Book One", "ISBN-111", "Sci-Fi", 12.99, testAuthor);
        when(bookRepository.findById(1L)).thenReturn(Optional.of(b));

        Optional<Book> result = bookService.getBookById(1L);
        assertTrue(result.isPresent());
        assertEquals("Book One", result.get().getTitle());
    }

    @Test
    void testSaveBook() {
        Book b = new Book("Book Three", "ISBN-333", "Horror", 9.99, testAuthor);
        Book savedBook = new Book(3L, "Book Three", "ISBN-333", "Horror", 9.99, testAuthor);
        when(bookRepository.save(b)).thenReturn(savedBook);

        Book result = bookService.saveBook(b);
        assertNotNull(result.getId());
        assertEquals("Book Three", result.getTitle());
    }

    @Test
    void testGetBooksByAuthorNationality() {
        Book b = new Book(1L, "Book One", "ISBN-111", "Sci-Fi", 12.99, testAuthor);
        when(bookRepository.findBooksByAuthorNationality("American")).thenReturn(Arrays.asList(b));

        List<Book> books = bookService.getBooksByAuthorNationality("American");
        assertEquals(1, books.size());
        assertEquals("Book One", books.get(0).getTitle());
    }
}

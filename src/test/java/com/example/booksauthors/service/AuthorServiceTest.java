package com.example.booksauthors.service;

import com.example.booksauthors.model.Author;
import com.example.booksauthors.repository.AuthorRepository;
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

class AuthorServiceTest {

    @Mock
    private AuthorRepository authorRepository;

    @InjectMocks
    private AuthorService authorService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetAllAuthors() {
        Author a1 = new Author(1L, "Author One", "American");
        Author a2 = new Author(2L, "Author Two", "British");

        when(authorRepository.findAll()).thenReturn(Arrays.asList(a1, a2));

        List<Author> authors = authorService.getAllAuthors();
        assertEquals(2, authors.size());
        assertEquals("Author One", authors.get(0).getName());
    }

    @Test
    void testGetAuthorById() {
        Author a = new Author(1L, "Author One", "American");
        when(authorRepository.findById(1L)).thenReturn(Optional.of(a));

        Optional<Author> result = authorService.getAuthorById(1L);
        assertTrue(result.isPresent());
        assertEquals("Author One", result.get().getName());
    }

    @Test
    void testSaveAuthor() {
        Author a = new Author("Author Three", "French");
        Author savedAuthor = new Author(3L, "Author Three", "French");
        when(authorRepository.save(a)).thenReturn(savedAuthor);

        Author result = authorService.saveAuthor(a);
        assertNotNull(result.getId());
        assertEquals("Author Three", result.getName());
    }

    @Test
    void testDeleteAuthor() {
        doNothing().when(authorRepository).deleteById(1L);
        authorService.deleteAuthor(1L);
        verify(authorRepository, times(1)).deleteById(1L);
    }
}

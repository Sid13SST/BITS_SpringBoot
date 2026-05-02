package com.example.booksauthors.config;

import com.example.booksauthors.model.Author;
import com.example.booksauthors.model.Book;
import com.example.booksauthors.repository.AuthorRepository;
import com.example.booksauthors.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    private final AuthorRepository authorRepository;
    private final BookRepository bookRepository;

    @Autowired
    public DataInitializer(AuthorRepository authorRepository, BookRepository bookRepository) {
        this.authorRepository = authorRepository;
        this.bookRepository = bookRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        // Only seed if empty to prevent duplicate key errors
        if (authorRepository.count() == 0 && bookRepository.count() == 0) {
            String[] authorNames = {
                "George Orwell", "Jane Austen", "J.K. Rowling", "Ernest Hemingway", 
                "Mark Twain", "Agatha Christie", "Stephen King", "Gabriel Garcia Marquez", 
                "Leo Tolstoy", "Haruki Murakami"
            };

            String[] authorNationalities = {
                "British", "British", "British", "American", 
                "American", "British", "American", "Colombian", 
                "Russian", "Japanese"
            };

            List<Author> authors = new ArrayList<>();
            for (int i = 0; i < 10; i++) {
                Author a = new Author(authorNames[i], authorNationalities[i]);
                authors.add(authorRepository.save(a));
            }

            String[] bookTitles = {
                "1984", "Pride and Prejudice", "Harry Potter", "The Old Man and the Sea", 
                "Adventures of Huckleberry Finn", "Murder on the Orient Express", "The Shining", 
                "One Hundred Years of Solitude", "War and Peace", "Norwegian Wood"
            };

            String[] bookIsbns = {
                "ISBN-001", "ISBN-002", "ISBN-003", "ISBN-004", 
                "ISBN-005", "ISBN-006", "ISBN-007", "ISBN-008", 
                "ISBN-009", "ISBN-010"
            };

            String[] genres = {
                "Dystopian", "Romance", "Fantasy", "Fiction", 
                "Adventure", "Mystery", "Horror", "Magic Realism", 
                "Historical Fiction", "Fiction"
            };

            Double[] prices = {
                12.99, 9.99, 19.99, 14.50, 
                8.75, 11.20, 15.99, 13.45, 
                22.00, 16.50
            };

            for (int i = 0; i < 10; i++) {
                Book b = new Book(bookTitles[i], bookIsbns[i], genres[i], prices[i], authors.get(i));
                bookRepository.save(b);
            }
        }
    }
}

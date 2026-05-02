package com.example.booksauthors.controller;

import com.example.booksauthors.model.Author;
import com.example.booksauthors.model.Book;
import com.example.booksauthors.service.AuthorService;
import com.example.booksauthors.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
public class AppController {

    private final AuthorService authorService;
    private final BookService bookService;

    @Autowired
    public AppController(AuthorService authorService, BookService bookService) {
        this.authorService = authorService;
        this.bookService = bookService;
    }

    // ---------------- READ OPERATIONS ----------------

    @GetMapping("/")
    public String listEntities(Model model) {
        model.addAttribute("authors", authorService.getAllAuthors());
        // Use the custom query with inner join to fetch books and their authors
        model.addAttribute("books", bookService.getAllBooksWithAuthors());
        return "list-entities";
    }

    @GetMapping("/books/filter")
    public String filterBooks(@RequestParam(value = "nationality", required = false) String nationality, Model model) {
        if (nationality != null && !nationality.trim().isEmpty()) {
            model.addAttribute("books", bookService.getBooksByAuthorNationality(nationality));
        } else {
            model.addAttribute("books", bookService.getAllBooksWithAuthors());
        }
        model.addAttribute("authors", authorService.getAllAuthors());
        model.addAttribute("selectedNationality", nationality);
        return "list-entities";
    }

    // ---------------- CREATE AUTHOR ----------------

    @GetMapping("/authors/add")
    public String showAddAuthorForm(Model model) {
        model.addAttribute("author", new Author());
        return "add-author";
    }

    @PostMapping("/authors/add")
    public String addAuthor(@ModelAttribute("author") Author author, Model model) {
        try {
            authorService.saveAuthor(author);
            return "redirect:/";
        } catch (Exception e) {
            model.addAttribute("error", "Error creating author: " + e.getMessage());
            return "add-author";
        }
    }

    // ---------------- UPDATE AUTHOR ----------------

    @GetMapping("/authors/update/{id}")
    public String showUpdateAuthorForm(@PathVariable("id") Long id, Model model) {
        Optional<Author> authorOpt = authorService.getAuthorById(id);
        if (authorOpt.isPresent()) {
            model.addAttribute("author", authorOpt.get());
            return "update-author";
        }
        return "redirect:/";
    }

    @PostMapping("/authors/update/{id}")
    public String updateAuthor(@PathVariable("id") Long id, @ModelAttribute("author") Author author, Model model) {
        try {
            author.setId(id);
            authorService.saveAuthor(author);
            return "redirect:/";
        } catch (Exception e) {
            model.addAttribute("error", "Error updating author: " + e.getMessage());
            return "update-author";
        }
    }

    // ---------------- CREATE BOOK ----------------

    @GetMapping("/books/add")
    public String showAddBookForm(Model model) {
        model.addAttribute("book", new Book());
        model.addAttribute("authors", authorService.getAllAuthors());
        return "add-book";
    }

    @PostMapping("/books/add")
    public String addBook(@ModelAttribute("book") Book book, @RequestParam("authorId") Long authorId, Model model) {
        try {
            Optional<Author> authorOpt = authorService.getAuthorById(authorId);
            if (authorOpt.isPresent()) {
                book.setAuthor(authorOpt.get());
                bookService.saveBook(book);
                return "redirect:/";
            } else {
                model.addAttribute("error", "Selected author does not exist.");
            }
        } catch (Exception e) {
            model.addAttribute("error", "Error creating book: " + e.getMessage());
        }
        model.addAttribute("authors", authorService.getAllAuthors());
        return "add-book";
    }

    // ---------------- UPDATE BOOK ----------------

    @GetMapping("/books/update/{id}")
    public String showUpdateBookForm(@PathVariable("id") Long id, Model model) {
        Optional<Book> bookOpt = bookService.getBookById(id);
        if (bookOpt.isPresent()) {
            model.addAttribute("book", bookOpt.get());
            model.addAttribute("authors", authorService.getAllAuthors());
            return "update-book";
        }
        return "redirect:/";
    }

    @PostMapping("/books/update/{id}")
    public String updateBook(@PathVariable("id") Long id, @ModelAttribute("book") Book book, @RequestParam("authorId") Long authorId, Model model) {
        try {
            Optional<Author> authorOpt = authorService.getAuthorById(authorId);
            if (authorOpt.isPresent()) {
                book.setId(id);
                book.setAuthor(authorOpt.get());
                bookService.saveBook(book);
                return "redirect:/";
            } else {
                model.addAttribute("error", "Selected author does not exist.");
            }
        } catch (Exception e) {
            model.addAttribute("error", "Error updating book: " + e.getMessage());
        }
        model.addAttribute("authors", authorService.getAllAuthors());
        return "update-book";
    }

    // ---------------- DELETE ----------------

    @GetMapping("/authors/delete/{id}")
    public String deleteAuthor(@PathVariable("id") Long id) {
        authorService.deleteAuthor(id);
        return "redirect:/";
    }

    @GetMapping("/books/delete/{id}")
    public String deleteBook(@PathVariable("id") Long id) {
        bookService.deleteBook(id);
        return "redirect:/";
    }
}

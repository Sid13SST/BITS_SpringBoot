# Project Approach & Implementation Report

**Project Name**: Books and Authors Directory Management System  
**Framework**: Spring Boot 3  
**Database**: H2 In-Memory  
**Repository URL**: [https://github.com/Sid13SST/BITS_SpringBoot](https://github.com/Sid13SST/BITS_SpringBoot)

---

## 1. Entity Relationship Design

We chose **Author** and **Book** as our two entities to build a bidirectional **One-to-Many** relationship:

- An **Author** can write many books (`@OneToMany`).
- A **Book** belongs to a single author (`@ManyToOne`).

### Author Entity Attributes:
- `id` (Long, Generated Primary Key)
- `name` (String, Non-Nullable, Unique)
- `nationality` (String, Non-Nullable)
- `books` (List of Books)

### Book Entity Attributes:
- `id` (Long, Generated Primary Key)
- `title` (String, Non-Nullable)
- `isbn` (String, Non-Nullable, Unique)
- `genre` (String, Non-Nullable)
- `price` (Double, Non-Nullable)
- `author` (Author, Foreign Key)

```
+---------------+              +---------------+
|    Author     |              |     Book      |
+---------------+              +---------------+
| id (PK)       | 1          * | id (PK)       |
| name          |--------------| title         |
| nationality   |              | isbn          |
|               |              | genre         |
|               |              | price         |
|               |              | author_id (FK)|
+---------------+              +---------------+
```

---

## 2. Implementation Details & Operations

### 2.1 Populate Database
When the application launches, a `CommandLineRunner` seeds exactly 10 authors and 10 books into the database, avoiding duplicate key exceptions.

#### DataInitializer Snippet:
```java
@Component
public class DataInitializer implements CommandLineRunner {
    // ... setup and save authors and books ...
}
```

---

### 2.2 Create Operation
Form implemented in JSP to add a new Author or Book. Handled securely by the controller with validation and exception catching to prevent unique constraint (ISBN/Name) violations.

#### Create Author Controller Code:
```java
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
```

---

### 2.3 Read Operation
Pulls entities through the service layer. A custom JPQL query performs an inner join fetch to load Authors and Books together in a single query.

#### Custom JPQL in Repository:
```java
@Query("SELECT b FROM Book b INNER JOIN FETCH b.author")
List<Book> findAllBooksWithAuthorInnerJoin();
```

---

### 2.4 Update Operation
Loads existing entities by ID and provides a pre-populated form to update entity fields and relationships.

#### Update Book Controller Code:
```java
@PostMapping("/books/update/{id}")
public String updateBook(@PathVariable("id") Long id, @ModelAttribute("book") Book book, @RequestParam("authorId") Long authorId, Model model) {
    try {
        Optional<Author> authorOpt = authorService.getAuthorById(authorId);
        if (authorOpt.isPresent()) {
            book.setId(id);
            book.setAuthor(authorOpt.get());
            bookService.saveBook(book);
            return "redirect:/";
        }
    } catch (Exception e) {
        model.addAttribute("error", "Error updating book: " + e.getMessage());
    }
    return "update-book";
}
```

---

## 3. Challenges Faced & How We Overcame Them

### 3.1 JSP & Jakarta EE Support in Spring Boot 3
- **Challenge**: Standard JSPs and JSTL often encounter issues in Spring Boot 3 due to the switch from `javax` to `jakarta` namespaces.
- **Resolution**: Included `jakarta.servlet.jsp.jstl-api` alongside its implementation from GlassFish (`org.glassfish.web:jakarta.servlet.jsp.jstl`) and packaged as a **WAR** file to ensure compatibility.

### 3.2 Port Collision on Execution
- **Challenge**: Port `8080` was already in use by another process.
- **Resolution**: Switched the server port configuration in `application.properties` to `server.port=8081`.

### 3.3 Lazy Initialization Exceptions
- **Challenge**: Attempting to fetch author information lazily inside JSPs could cause lazy initialization errors.
- **Resolution**: Used a custom query containing an explicit `INNER JOIN FETCH` to fetch the relationship eagerly.

---

## 4. Manual Verification Screenshots

### Read & View Directory
![Read Operation](screenshots/homepage_lists_verification_1777747173114.png)

### Filtering & Update Operation
![Update Operation](screenshots/updated_author_list_1777747261037.png)

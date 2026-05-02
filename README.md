# 📚 Books & Authors Directory Management System

A beautiful, high-performance **Spring Boot 3** application to manage the information of Authors and Books. 
Built using **Spring Data JPA**, **Spring MVC**, **JSP with JSTL**, and styled with custom premium CSS tokens.

---

## 🌟 Key Features

- **Dynamic Reading UI**: Sleek and modern layout powered by glassmorphism to show all Authors and Books.
- **Seeded Dummy Data**: Starts instantly with 10 authors and 10 books pre-loaded into an in-memory **H2 Database**.
- **CRUD Actions**: Provides simple yet rich web forms for Creating, Reading, and Updating entities.
- **Inner Join Query Fetch**: Includes a custom JPQL inner join query to extract specific books from the database.
- **Automated Verification**: Complete unit tests using **JUnit** and **Mockito** for the service layers.

---

## 🛠️ Technology Stack

- **Framework**: Spring Boot 3.3.5
- **Database**: H2 In-Memory
- **View Layer**: JSP + JSTL (Jakarta EE namespace)
- **Persistence Layer**: Spring Data JPA + Hibernate
- **Build Tool**: Apache Maven 3.9.6+
- **Styling**: Premium Vanilla CSS Direct Styles
- **Testing**: JUnit 5, Mockito

---

## 📸 Screenshots

### Home Page & Lists
![Home Page](screenshots/homepage_lists_verification_1777747173114.png)

### Update Operation & Filtering
![Update Author](screenshots/updated_author_list_1777747261037.png)

---

## 🚀 Getting Started

### Prerequisites
- **Java**: JDK 17 or above
- **Maven**: Version 3.8+ or use the Maven wrapper

### Execution & Running

1. **Clone or Extract** the project directory:
   ```bash
   cd BITS_SpringBoot
   ```

2. **Run the Application** using Maven:
   ```bash
   mvn spring-boot:run
   ```

3. **Access the application** in your browser at:
   [http://localhost:8081/](http://localhost:8081/)

4. **Access the H2 Console** at:
   [http://localhost:8081/h2-console](http://localhost:8081/h2-console)
   - **JDBC URL**: `jdbc:h2:mem:testdb`
   - **Username**: `sa`
   - **Password**: *(leave blank)*

---

## 🧪 Running Tests

To run the full suite of unit tests, execute the following command:
```bash
mvn test
```

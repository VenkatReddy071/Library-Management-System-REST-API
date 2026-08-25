# 📚 Library Management System

A backend REST API for managing a library's **books, members, and borrowing operations** using Java and Spring Boot.

The project provides APIs to manage library resources and demonstrates CRUD operations, REST API design, validation, JPA/Hibernate entity relationships, and PostgreSQL database integration.

---

## 🚀 Features

### 📚 Book Management

The Book module supports:

* Create a new book
* Get all books
* Get a book by ID
* Update book details
* Delete a book
* Track total copies
* Track available copies

Example book data:

```json
{
  "bookName": "Clean Code",
  "author": "Robert C. Martin",
  "totalCopies": 10,
  "avaliableCopies": 8,
  "bookEnteredDate": "2026-08-25T17:30:00"
}
```

### 👥 Member Management

The Member module supports:

* Create a library member
* Get all members
* Get member by ID
* Update member information
* Store membership dates
* Store membership expiry information
* Store renewal information

Example:

```json
{
  "name": "Rahul Sharma",
  "email": "rahul.sharma@gmail.com",
  "phoneNumber": "9876543210",
  "memberShipDate": "2026-08-25",
  "expiryDate": "2027-08-25",
  "membersJoinedDate": "2026-08-25T10:00:00",
  "renevalDate": null
}
```

### 📖 Borrow Management

The Borrow module handles library borrowing operations.

The project includes APIs for:

* Creating a borrow record
* Getting borrow information
* Updating borrow information
* Managing book/member borrowing relationships
* Managing borrow status

---

## 🛠️ Technologies Used

| Technology         | Purpose                 |
| ------------------ | ----------------------- |
| Java               | Programming Language    |
| Spring Boot        | Backend Framework       |
| Spring Web         | REST API Development    |
| Spring Data JPA    | Database Access         |
| Hibernate          | ORM                     |
| PostgreSQL         | Relational Database     |
| Maven              | Dependency Management   |
| Lombok             | Reduce Boilerplate Code |
| Jakarta Validation | Request Validation      |
| Postman            | API Testing             |

---

## 🏗️ Project Architecture

The application follows a layered Spring Boot architecture:

```text
Client / Postman
       ↓
Controller
       ↓
Request DTO
       ↓
Service
       ↓
Repository
       ↓
JPA / Hibernate
       ↓
PostgreSQL
```

### Main Layers

```text
src/main/java
│
└── com.example.demo
    │
    ├── controller
    │
    ├── service
    │
    ├── serviceImpl
    │
    ├── repository
    │
    ├── entity
    │
    ├── request
    │
    ├── response
    │
    ├── constants
    │
    └── exception
```

---

## 🔗 API Endpoints

Base URL:

```text
http://localhost:8081
```

### 📚 Books

| Method | Endpoint                            | Description    |
| ------ | ----------------------------------- | -------------- |
| POST   | `/api/books/create-book`            | Create a book  |
| POST   | `/api/books/get-all-books`          | Get all books  |
| GET    | `/api/books/get-book-by-id/{id}`    | Get book by ID |
| PUT    | `/api/books/update-book-by-id/{id}` | Update book    |
| DELETE | `/api/books/delete-book-by-id/{id}` | Delete book    |

These endpoints are included in the project's Postman collection.

### 👥 Members

| Method | Endpoint                              | Description      |
| ------ | ------------------------------------- | ---------------- |
| POST   | `/api/members/create-member`          | Create member    |
| POST   | `/api/members/get-all-members`        | Get all members  |
| GET    | `/api/members/find-member-by-id/{id}` | Get member by ID |
| PUT    | `/api/members/find-member-by-id/{id}` | Update member    |

The member endpoints and sample request data are included in the Postman collection.

### 📖 Borrow

| Method | Endpoint                    | Description      |
| ------ | --------------------------- | ---------------- |
| POST   | `/api/borrow/new-borrow`    | Create borrow    |
| POST   | `/api/borrow/MakeABorrow`   | Borrow operation |
| PUT    | `/api/borrow/update-borrow` | Update borrow    |

The Postman collection contains the Borrow API requests.

---

## 🗄️ Database

The application uses **PostgreSQL** as the relational database.

Example configuration:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/library_management
spring.datasource.username=postgres
spring.datasource.password=YOUR_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

Create the database before starting the application:

```sql
CREATE DATABASE library_management;
```

---

## ▶️ How to Run

### 1. Clone the repository

```bash
git clone https://github.com/YOUR_USERNAME/library-management-system-springboot.git
```

### 2. Open the project

Open the project in:

* IntelliJ IDEA
* Eclipse
* Spring Tool Suite
* VS Code

### 3. Configure PostgreSQL

Update:

```properties
spring.datasource.url
spring.datasource.username
spring.datasource.password
```

with your PostgreSQL credentials.

### 4. Start the application

Using Maven:

```bash
mvn spring-boot:run
```

Or run the main Spring Boot application class from your IDE.

### 5. Test the APIs

Import the provided Postman collection and test the endpoints.

The current Postman collection uses:

```text
http://localhost:8081
```

as the API server.

---

## 🧪 API Testing

Postman is used for API testing.

The collection contains requests for:

* Books
* Members
* Borrow operations

Example:

```http
POST http://localhost:8081/api/books/create-book
```

Request:

```json
{
  "bookName": "The Alchemist",
  "author": "Paulo Coelho",
  "totalCopies": 10,
  "avaliableCopies": 7,
  "bookEnteredDate": "2026-08-25T10:00:00"
}
```

---

## 🔐 Validation

Request DTOs use Jakarta Bean Validation to validate incoming data.

Example:

```java
@NotBlank(message = "Book Name is required.!")
private String bookName;

@NotBlank(message = "Author Name is required.!")
private String author;

@NotNull(message = "Total Number of copies is required.!")
private Integer totalCopies;

@NotNull(message = "Available copies count is required.!")
private Integer avaliableCopies;
```

---

## 📊 Main Entities

The core domain consists of:

```text
Book
 │
 │
 └──── Borrow ──── Member
```

### Book

Stores:

* Book name
* Author
* Total copies
* Available copies
* Book entered date

### Member

Stores:

* Name
* Email
* Phone number
* Membership date
* Expiry date
* Joined date
* Renewal date

### Borrow

Connects members with books and maintains borrowing information and status.

---

## 📁 Postman Collection

A Postman collection is included for API testing.

The collection contains the Library Management module with:

```text
LibraryManagement
│
├── Members
│   ├── CreateMember
│   ├── GetAllMembers
│   ├── GetMemberById
│   └── UpdateMember
│
├── Borrow
│   ├── CreateBorrow
│   ├── GetAllBorrows
│   ├── GetBorrowById
│   ├── GetBookBy
│   └── UpdateBorrow
│
├── CreateBook
├── GetAllBooks
├── GetBookById
├── UpdateBook
└── DeleteBook
```

The structure is based on the provided Postman collection.

---

## 🎯 Learning Objectives

This project was developed to practice:

* Spring Boot REST API development
* Controller-Service-Repository architecture
* DTO pattern
* Spring Data JPA
* Hibernate
* PostgreSQL integration
* Entity relationships
* CRUD operations
* Bean validation
* Exception handling
* Enum handling
* API testing with Postman
* Git and GitHub workflow

---

## 🔮 Future Improvements

Possible future enhancements:

* [ ] JWT authentication
* [ ] Role-based authorization
* [ ] Global exception handling
* [ ] Swagger/OpenAPI documentation
* [ ] Pagination
* [ ] Search and filtering
* [ ] Borrow history
* [ ] Automatic overdue detection
* [ ] Fine calculation
* [ ] Email notifications
* [ ] Book availability dashboard
* [ ] Docker deployment
* [ ] Cloud deployment

---

## 👨‍💻 Author

**Venkat Reddy**

Computer Science & Engineering

### Technologies

`Java` `Spring Boot` `Spring Data JPA` `Hibernate` `PostgreSQL` `REST API` `Maven` `Postman`

---

## ⭐ Support

If you find this project useful, consider giving the repository a ⭐ on GitHub.

---

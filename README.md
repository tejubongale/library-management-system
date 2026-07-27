# Library Management System (OOP)

A CLI-based Library Management System in Java demonstrating core Object-Oriented Programming concepts — encapsulation, multiple collaborating classes, and real-world entity modeling.

## Objective
Develop a mini system to manage books and users, with issue/return functionality, to build a solid understanding of OOP.

## Tools Used
- Java (JDK)
- VS Code
- Terminal

## Project Structure
- **`Book.java`** — Represents a book (ID, title, author, issued status, who it's issued to).
- **`User.java`** — Represents a library member (ID, name, list of currently issued book IDs).
- **`Library.java`** — Core logic: manages the collection of books and users, and handles issue/return operations.
- **`LibraryManagementSystem.java`** — Entry point with the CLI menu that ties everything together.

## Features
- Add books and users
- View all books (with issued/available status) and all users
- Issue a book to a user (checks book availability and valid IDs)
- Return a book (validates the book was actually issued to that user)
- Basic input validation and duplicate ID checks

## How It Works
1. The program shows a menu: Add Book, Add User, View Books, View Users, Issue Book, Return Book, Exit.
2. Books and users are added independently.
3. Issuing a book links a `Book` to a `User` — the book's status updates to "Issued to <user>", and the user's issued-books list updates.
4. Returning a book validates the book/user link before reverting the book to "Available".

## How to Run
```bash
javac Book.java User.java Library.java LibraryManagementSystem.java
java LibraryManagementSystem
```

## Example
```
===== Library Management System =====

1. Add Book
2. Add User
3. View Books
4. View Users
5. Issue Book
6. Return Book
7. Exit
Enter your choice: 1
Enter Book ID: 1
Enter Title: Clean Code
Enter Author: Robert Martin
Book added successfully.
```

## What I Learned
- Structuring a project across multiple collaborating classes instead of one file
- Applying core OOP principles: encapsulation (private fields with getters/setters), separation of concerns (Book/User/Library each own their responsibility)
- Modeling relationships between objects (a Book referencing who holds it, a User tracking their issued books)
- Implementing real-world business logic (issue/return rules) on top of data structures

## Author
Tejaswini Vijaykumar Bongale

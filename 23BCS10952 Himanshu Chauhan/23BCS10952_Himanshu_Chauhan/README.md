# Library Management System

A simple Java-based Library Management System with a JavaFX GUI that allows you to manage books, track issues, returns, and overdue books.

## Features

- Add new books to the library
- Issue books to readers
- Return books
- Track overdue books
- Persistent storage using SQLite database
- Modern JavaFX GUI

## Requirements

- Java 17 or higher
- JavaFX 17 or higher
- SQLite JDBC driver

## Setup

1. Make sure you have Java 17+ installed on your system
2. Download the required dependencies:
   - JavaFX SDK
   - SQLite JDBC driver (org.xerial:sqlite-jdbc)

3. Add the following VM arguments when running the application:
   ```
   --module-path /path/to/javafx-sdk/lib --add-modules javafx.controls,javafx.fxml
   ```

## Running the Application

1. Compile the Java files:
   ```
   javac --module-path /path/to/javafx-sdk/lib --add-modules javafx.controls,javafx.fxml *.java
   ```

2. Run the application:
   ```
   java --module-path /path/to/javafx-sdk/lib --add-modules javafx.controls,javafx.fxml LibraryManagementSystem
   ```

## Usage

1. Add a new book:
   - Enter the book details (title, author, ISBN)
   - Click "Add Book"

2. Issue a book:
   - Select a book from the table
   - Click "Issue Book"

3. Return a book:
   - Select an issued book from the table
   - Click "Return Book"

## Database

The application uses SQLite for data persistence. The database file (library.db) will be created automatically in the application directory when you first run the program.

## License

This project is open source and available under the MIT License. 
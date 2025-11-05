import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class DatabaseHandler {
    private static final String DB_URL = "jdbc:sqlite:library.db";
    
    public DatabaseHandler() {
        initializeDatabase();
    }
    
    private void initializeDatabase() {
        try (Connection conn = DriverManager.getConnection(DB_URL)) {
            String sql = """
                CREATE TABLE IF NOT EXISTS books (
                    isbn TEXT PRIMARY KEY,
                    title TEXT NOT NULL,
                    author TEXT NOT NULL,
                    status TEXT NOT NULL,
                    issue_date TEXT,
                    due_date TEXT
                )
            """;
            
            try (Statement stmt = conn.createStatement()) {
                stmt.execute(sql);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public void addBook(Book book) {
        String sql = "INSERT OR REPLACE INTO books (isbn, title, author, status) VALUES (?, ?, ?, ?)";
        
        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, book.getIsbn());
            pstmt.setString(2, book.getTitle());
            pstmt.setString(3, book.getAuthor());
            pstmt.setString(4, book.getStatus());
            
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public void updateBookStatus(Book book) {
        String sql = "UPDATE books SET status = ?, issue_date = ?, due_date = ? WHERE isbn = ?";
        
        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, book.getStatus());
            pstmt.setString(2, book.getIssueDate() != null ? book.getIssueDate().toString() : null);
            pstmt.setString(3, book.getDueDate() != null ? book.getDueDate().toString() : null);
            pstmt.setString(4, book.getIsbn());
            
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public List<Book> getAllBooks() {
        List<Book> books = new ArrayList<>();
        String sql = "SELECT * FROM books";
        
        try (Connection conn = DriverManager.getConnection(DB_URL);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Book book = new Book(
                    rs.getString("title"),
                    rs.getString("author"),
                    rs.getString("isbn")
                );
                
                book.setStatus(rs.getString("status"));
                
                String issueDateStr = rs.getString("issue_date");
                String dueDateStr = rs.getString("due_date");
                
                if (issueDateStr != null) {
                    book.setIssueDate(LocalDate.parse(issueDateStr));
                }
                if (dueDateStr != null) {
                    book.setDueDate(LocalDate.parse(dueDateStr));
                }
                
                books.add(book);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return books;
    }
} 
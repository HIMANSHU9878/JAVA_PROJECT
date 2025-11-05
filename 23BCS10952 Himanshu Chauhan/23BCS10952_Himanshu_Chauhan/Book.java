import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import java.time.LocalDate;

public class Book {
    private final StringProperty title;
    private final StringProperty author;
    private final StringProperty isbn;
    private final StringProperty status;
    private LocalDate issueDate;
    private LocalDate dueDate;
    
    public Book(String title, String author, String isbn) {
        this.title = new SimpleStringProperty(title);
        this.author = new SimpleStringProperty(author);
        this.isbn = new SimpleStringProperty(isbn);
        this.status = new SimpleStringProperty("Available");
    }
    
    // Getters and setters for properties
    public StringProperty titleProperty() {
        return title;
    }
    
    public StringProperty authorProperty() {
        return author;
    }
    
    public StringProperty isbnProperty() {
        return isbn;
    }
    
    public StringProperty statusProperty() {
        return status;
    }
    
    // Regular getters and setters
    public String getTitle() {
        return title.get();
    }
    
    public void setTitle(String value) {
        title.set(value);
    }
    
    public String getAuthor() {
        return author.get();
    }
    
    public void setAuthor(String value) {
        author.set(value);
    }
    
    public String getIsbn() {
        return isbn.get();
    }
    
    public void setIsbn(String value) {
        isbn.set(value);
    }
    
    public String getStatus() {
        return status.get();
    }
    
    public void setStatus(String value) {
        status.set(value);
    }
    
    public LocalDate getIssueDate() {
        return issueDate;
    }
    
    public void setIssueDate(LocalDate issueDate) {
        this.issueDate = issueDate;
    }
    
    public LocalDate getDueDate() {
        return dueDate;
    }
    
    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }
    
    public boolean isOverdue() {
        if (dueDate != null) {
            return LocalDate.now().isAfter(dueDate);
        }
        return false;
    }
} 
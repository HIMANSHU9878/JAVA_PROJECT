import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class LibraryManager {
    private List<Book> books;
    private static final int LOAN_PERIOD_DAYS = 14;
    
    public LibraryManager() {
        this.books = new ArrayList<>();
    }
    
    public void addBook(Book book) {
        books.add(book);
    }
    
    public void issueBook(Book book) {
        if (book.getStatus().equals("Available")) {
            book.setStatus("Issued");
            book.setIssueDate(LocalDate.now());
            book.setDueDate(LocalDate.now().plusDays(LOAN_PERIOD_DAYS));
        }
    }
    
    public void returnBook(Book book) {
        if (book.getStatus().equals("Issued")) {
            book.setStatus("Available");
            book.setIssueDate(null);
            book.setDueDate(null);
        }
    }
    
    public List<Book> getOverdueBooks() {
        List<Book> overdueBooks = new ArrayList<>();
        for (Book book : books) {
            if (book.isOverdue()) {
                overdueBooks.add(book);
            }
        }
        return overdueBooks;
    }
    
    public List<Book> getAllBooks() {
        return new ArrayList<>(books);
    }
    
    public List<Book> getIssuedBooks() {
        List<Book> issuedBooks = new ArrayList<>();
        for (Book book : books) {
            if (book.getStatus().equals("Issued")) {
                issuedBooks.add(book);
            }
        }
        return issuedBooks;
    }
} 
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.geometry.Insets;
import javafx.geometry.Pos;

public class LibraryManagementSystem extends Application {
    private LibraryManager libraryManager;
    private TableView<Book> bookTable;
    private TextField titleField, authorField, isbnField;
    
    @Override
    public void start(Stage primaryStage) {
        libraryManager = new LibraryManager();
        
        // Create the main layout
        BorderPane mainLayout = new BorderPane();
        
        // Create the top menu
        MenuBar menuBar = createMenuBar();
        mainLayout.setTop(menuBar);
        
        // Create the center content
        VBox centerContent = createCenterContent();
        mainLayout.setCenter(centerContent);
        
        // Set up the scene
        Scene scene = new Scene(mainLayout, 800, 600);
        primaryStage.setTitle("Library Management System");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
    
    private MenuBar createMenuBar() {
        MenuBar menuBar = new MenuBar();
        
        Menu fileMenu = new Menu("File");
        MenuItem exitItem = new MenuItem("Exit");
        exitItem.setOnAction(e -> System.exit(0));
        fileMenu.getItems().add(exitItem);
        
        Menu helpMenu = new Menu("Help");
        MenuItem aboutItem = new MenuItem("About");
        helpMenu.getItems().add(aboutItem);
        
        menuBar.getMenus().addAll(fileMenu, helpMenu);
        return menuBar;
    }
    
    private VBox createCenterContent() {
        VBox content = new VBox(10);
        content.setPadding(new Insets(10));
        
        // Create input fields
        GridPane inputGrid = new GridPane();
        inputGrid.setHgap(10);
        inputGrid.setVgap(10);
        
        titleField = new TextField();
        authorField = new TextField();
        isbnField = new TextField();
        
        inputGrid.addRow(0, new Label("Title:"), titleField);
        inputGrid.addRow(1, new Label("Author:"), authorField);
        inputGrid.addRow(2, new Label("ISBN:"), isbnField);
        
        // Create buttons
        HBox buttonBox = new HBox(10);
        Button addButton = new Button("Add Book");
        Button issueButton = new Button("Issue Book");
        Button returnButton = new Button("Return Book");
        
        addButton.setOnAction(e -> addBook());
        issueButton.setOnAction(e -> issueBook());
        returnButton.setOnAction(e -> returnBook());
        
        buttonBox.getChildren().addAll(addButton, issueButton, returnButton);
        buttonBox.setAlignment(Pos.CENTER);
        
        // Create book table
        bookTable = createBookTable();
        
        content.getChildren().addAll(inputGrid, buttonBox, bookTable);
        return content;
    }
    
    private TableView<Book> createBookTable() {
        TableView<Book> table = new TableView<>();
        
        TableColumn<Book, String> titleCol = new TableColumn<>("Title");
        titleCol.setCellValueFactory(data -> data.getValue().titleProperty());
        
        TableColumn<Book, String> authorCol = new TableColumn<>("Author");
        authorCol.setCellValueFactory(data -> data.getValue().authorProperty());
        
        TableColumn<Book, String> isbnCol = new TableColumn<>("ISBN");
        isbnCol.setCellValueFactory(data -> data.getValue().isbnProperty());
        
        TableColumn<Book, String> statusCol = new TableColumn<>("Status");
        statusCol.setCellValueFactory(data -> data.getValue().statusProperty());
        
        table.getColumns().addAll(titleCol, authorCol, isbnCol, statusCol);
        return table;
    }
    
    private void addBook() {
        String title = titleField.getText();
        String author = authorField.getText();
        String isbn = isbnField.getText();
        
        if (!title.isEmpty() && !author.isEmpty() && !isbn.isEmpty()) {
            Book book = new Book(title, author, isbn);
            libraryManager.addBook(book);
            bookTable.getItems().add(book);
            clearFields();
        }
    }
    
    private void issueBook() {
        Book selectedBook = bookTable.getSelectionModel().getSelectedItem();
        if (selectedBook != null) {
            libraryManager.issueBook(selectedBook);
            bookTable.refresh();
        }
    }
    
    private void returnBook() {
        Book selectedBook = bookTable.getSelectionModel().getSelectedItem();
        if (selectedBook != null) {
            libraryManager.returnBook(selectedBook);
            bookTable.refresh();
        }
    }
    
    private void clearFields() {
        titleField.clear();
        authorField.clear();
        isbnField.clear();
    }
    
    public static void main(String[] args) {
        launch(args);
    }
} 
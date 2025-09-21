import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

// Book class
class Book {
    private String title;
    private String author;
    private String isbn;
    private boolean issued;

    public Book(String title, String author, String isbn) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.issued = false; // By default, the book is not issued
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getIsbn() {
        return isbn;
    }

    public boolean isIssued() {
        return issued;
    }

    public void issueBook() {
        issued = true; // Mark the book as issued
    }

    public void returnBook() {
        issued = false; // Mark the book as available
    }

    @Override
    public String toString() {
        return title + " by " + author + " (ISBN: " + isbn + ")"; // Update to show title, author, and ISBN
    }
}

// IssuedBook class to hold issued book data
class IssuedBook {
    private String userName;
    private String userId;
    private Book book;
    private long issuedDate;

    public IssuedBook(String userName, String userId, Book book) {
        this.userName = userName;
        this.userId = userId;
        this.book = book;
        this.issuedDate = System.currentTimeMillis(); // Store the current time as the issued date
    }

    public String getUserName() {
        return userName;
    }

    public String getUserId() {
        return userId;
    }

    public Book getBook() {
        return book;
    }

    public long getIssuedDate() {
        return issuedDate;
    }

    public int getDaysSinceIssued() {
        long currentTime = System.currentTimeMillis();
        long diff = currentTime - issuedDate; // Difference in milliseconds
        return (int) (diff / (1000 * 60 * 60 * 24)); // Convert to days
    }
}

// LibraryManager class
class LibraryManager {
    private ArrayList<Book> books;
    private ArrayList<IssuedBook> issuedBooks; // Track issued books

    public LibraryManager() {
        books = new ArrayList<>();
        issuedBooks = new ArrayList<>(); // Initialize issuedBooks list
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public void removeBook(String title) {
        books.removeIf(book -> book.getTitle().equalsIgnoreCase(title));
    }

    public ArrayList<Book> getBooks() {
        return books;
    }

    public Book findBookByTitle(String title) {
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title) && !book.isIssued()) {
                return book;
            }
        }
        return null; // Return null if not found or already issued
    }

    public ArrayList<Book> getAvailableBooks() {
        ArrayList<Book> availableBooks = new ArrayList<>();
        for (Book book : books) {
            if (!book.isIssued()) {
                availableBooks.add(book);
            }
        }
        return availableBooks;
    }

    public void issueBook(String userName, String userId, Book book) {
        if (book != null) {
            book.issueBook();
            issuedBooks.add(new IssuedBook(userName, userId, book)); // Add to issued books
        }
    }

    public ArrayList<IssuedBook> getIssuedBooks() {
        return issuedBooks; // Return list of issued books
    }

    public int getTotalBooks() {
        return books.size();
    }
}

// LibraryManagementSystem class
public class LibraryManagementSystem {
    private LibraryManager libraryManager;
    private JFrame frame;
    private JTextField titleField;
    private JTextField authorField;
    private JTextField isbnField;
    private JTextField userNameField;
    private JTextField userIdField;
    private JComboBox<String> bookComboBox; // ComboBox for available books
    private JTabbedPane tabbedPane;
    private DefaultListModel<Book> bookListModel; // List model for JList
    private DefaultTableModel issuedBookTableModel; // Table model for issued books

    public LibraryManagementSystem() {
        libraryManager = new LibraryManager();
        createGUI();
    }

    public void createGUI() {
        frame = new JFrame("Library Management System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 400); // Frame size

        // Tabbed Pane
        tabbedPane = new JTabbedPane();

        // Add tabs to the tabbed pane
        tabbedPane.addTab("Add Books", createAddBooksPanel());
        tabbedPane.addTab("View Books", createViewBooksPanel());
        tabbedPane.addTab("Issue Books", createIssueBooksPanel());
        tabbedPane.addTab("Issued Books", createIssuedBooksPanel()); // New tab for issued books

        // Add tabbed pane to the frame
        frame.getContentPane().add(tabbedPane);
        frame.setVisible(true);
    }

    private JPanel createAddBooksPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 10, 10, 10); // Padding

        // Input fields for book details
        titleField = new JTextField(15);
        authorField = new JTextField(15);
        isbnField = new JTextField(15);

        // Adding components to the panel
        JLabel titleLabel = new JLabel("Title:");
        JLabel authorLabel = new JLabel("Author:");
        JLabel isbnLabel = new JLabel("ISBN:");

        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        authorLabel.setFont(new Font("Arial", Font.BOLD, 16));
        isbnLabel.setFont(new Font("Arial", Font.BOLD, 16));

        gbc.gridx = 0; gbc.gridy = 0; panel.add(titleLabel, gbc);
        gbc.gridx = 1; panel.add(titleField, gbc);
        gbc.gridx = 0; gbc.gridy = 1; panel.add(authorLabel, gbc);
        gbc.gridx = 1; panel.add(authorField, gbc);
        gbc.gridx = 0; gbc.gridy = 2; panel.add(isbnLabel, gbc);
        gbc.gridx = 1; panel.add(isbnField, gbc);

        JButton addButton = new JButton("Add Book");
        addButton.setFont(new Font("Arial", Font.PLAIN, 14));
        addButton.addActionListener(e -> addBook());

        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2; panel.add(addButton, gbc); // Span across two columns

        return panel;
    }

    private void addBook() {
        String title = titleField.getText();
        String author = authorField.getText();
        String isbn = isbnField.getText();

        // Check if fields are not empty before adding the book
        if (!title.isEmpty() && !author.isEmpty() && !isbn.isEmpty()) {
            Book newBook = new Book(title, author, isbn);
            libraryManager.addBook(newBook);
            JOptionPane.showMessageDialog(frame, "Book added successfully!", "Book Added", JOptionPane.INFORMATION_MESSAGE);
            titleField.setText("");
            authorField.setText("");
            isbnField.setText("");
            refreshBookList(); // Refresh the book list in the View Books tab
            updateBookComboBox(); // Update available books in Issue Books tab
        } else {
            JOptionPane.showMessageDialog(frame, "Please fill in all fields.", "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private JPanel createViewBooksPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());

        bookListModel = new DefaultListModel<>();
        JList<Book> bookList = new JList<>(bookListModel);
        bookList.setFont(new Font("Arial", Font.PLAIN, 16)); // Set font size for the book list
        refreshBookList(); // Load books into the list model
        JScrollPane scrollPane = new JScrollPane(bookList);

        JPanel buttonPanel = new JPanel();
        JButton editButton = new JButton("Edit Book");
        JButton deleteButton = new JButton("Delete Book");

        editButton.addActionListener(e -> editBook(bookList));
        deleteButton.addActionListener(e -> deleteBook(bookList));

        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);

        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        return panel;
    }

    private void refreshBookList() {
        bookListModel.clear(); // Clear the list model
        for (Book book : libraryManager.getBooks()) {
            bookListModel.addElement(book); // Re-add all books to the list
        }
    }

    private void editBook(JList<Book> bookList) {
        Book selectedBook = bookList.getSelectedValue();
        if (selectedBook != null) {
            String newTitle = JOptionPane.showInputDialog(frame, "Edit Title:", selectedBook.getTitle());
            String newAuthor = JOptionPane.showInputDialog(frame, "Edit Author:", selectedBook.getAuthor());
            String newIsbn = JOptionPane.showInputDialog(frame, "Edit ISBN:", selectedBook.getIsbn());

            if (newTitle != null && newAuthor != null && newIsbn != null) {
                // Remove the old book and add the updated one
                libraryManager.removeBook(selectedBook.getTitle());
                Book updatedBook = new Book(newTitle, newAuthor, newIsbn);
                libraryManager.addBook(updatedBook);
                refreshBookList(); // Refresh the displayed book list
            }
        }
    }

    private void deleteBook(JList<Book> bookList) {
        Book selectedBook = bookList.getSelectedValue();
        if (selectedBook != null) {
            libraryManager.removeBook(selectedBook.getTitle());
            refreshBookList(); // Refresh the displayed book list
            JOptionPane.showMessageDialog(frame, "Book deleted successfully!", "Book Deleted", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private JPanel createIssueBooksPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 10, 10, 10); // Padding

        userNameField = new JTextField(15);
        userIdField = new JTextField(15);
        bookComboBox = new JComboBox<>();
        updateBookComboBox(); // Populate the combo box with available books

        // Adding components to the panel
        JLabel userNameLabel = new JLabel("User Name:");
        JLabel userIdLabel = new JLabel("User ID:");
        JLabel issueBookLabel = new JLabel("Select Book:");

        userNameLabel.setFont(new Font("Arial", Font.BOLD, 16));
        userIdLabel.setFont(new Font("Arial", Font.BOLD, 16));
        issueBookLabel.setFont(new Font("Arial", Font.BOLD, 16));

        gbc.gridx = 0; gbc.gridy = 0; panel.add(userNameLabel, gbc);
        gbc.gridx = 1; panel.add(userNameField, gbc);
        gbc.gridx = 0; gbc.gridy = 1; panel.add(userIdLabel, gbc);
        gbc.gridx = 1; panel.add(userIdField, gbc);
        gbc.gridx = 0; gbc.gridy = 2; panel.add(issueBookLabel, gbc);
        gbc.gridx = 1; panel.add(bookComboBox, gbc);

        JButton issueButton = new JButton("Issue Book");
        issueButton.setFont(new Font("Arial", Font.PLAIN, 14));
        issueButton.addActionListener(e -> issueBook());

        gbc.gridx = 1; gbc.gridy = 3; panel.add(issueButton, gbc);

        // Note about fines
        JLabel fineNoteLabel = new JLabel("<html><font color='red'>Note: If you do not return the book within 7 days, you will need to pay a fine.</font></html>");
        fineNoteLabel.setFont(new Font("Arial", Font.ITALIC, 12)); // Italic font for the note
        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2; panel.add(fineNoteLabel, gbc); // Span across two columns

        return panel;
    }

    private void issueBook() {
        String userName = userNameField.getText();
        String userId = userIdField.getText();
        String selectedBookTitle = (String) bookComboBox.getSelectedItem();

        if (userName.isEmpty() || userId.isEmpty() || selectedBookTitle == null) {
            JOptionPane.showMessageDialog(frame, "Please fill in all fields.", "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Book bookToIssue = libraryManager.findBookByTitle(selectedBookTitle.split(" by ")[0]);
        if (bookToIssue != null) {
            libraryManager.issueBook(userName, userId, bookToIssue); // Issue the book
            JOptionPane.showMessageDialog(frame, "Book issued successfully!", "Book Issued", JOptionPane.INFORMATION_MESSAGE);
            updateBookComboBox(); // Update the book selection
            userNameField.setText("");
            userIdField.setText("");
            refreshIssuedBooksTable(); // Refresh issued books table
        } else {
            JOptionPane.showMessageDialog(frame, "Book not available.", "Issue Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void updateBookComboBox() {
        bookComboBox.removeAllItems();
        for (Book book : libraryManager.getAvailableBooks()) {
            bookComboBox.addItem(book.toString()); // Now shows title, author, and ISBN
        }
    }

    private JPanel createIssuedBooksPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());

        // Create table model for issued books
        issuedBookTableModel = new DefaultTableModel(new String[]{"User Name", "User ID", "Book Title", "Days Issued"}, 0);
        JTable issuedBookTable = new JTable(issuedBookTableModel);
        issuedBookTable.setFont(new Font("Arial", Font.PLAIN, 14)); // Set font for the table
        JScrollPane scrollPane = new JScrollPane(issuedBookTable);

        refreshIssuedBooksTable(); // Load issued books into the table

        panel.add(scrollPane, BorderLayout.CENTER);
        return panel;
    }

    private void refreshIssuedBooksTable() {
        issuedBookTableModel.setRowCount(0); // Clear existing rows
        for (IssuedBook issuedBook : libraryManager.getIssuedBooks()) {
            issuedBookTableModel.addRow(new Object[]{
                    issuedBook.getUserName(),
                    issuedBook.getUserId(),
                    issuedBook.getBook().getTitle(),
                    issuedBook.getDaysSinceIssued() // Calculate days since issued
            });
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(LibraryManagementSystem::new);
    }
}
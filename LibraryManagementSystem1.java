import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.text.SimpleDateFormat;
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
        this.issued = false;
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
        issued = true;
    }

    @Override
    public String toString() {
        return title + " by " + author + " (ISBN: " + isbn + ")";
    }
}

// IssuedBook class
class IssuedBook {
    private String userName;
    private String userId;
    private Book book;
    private long issuedDate;

    public IssuedBook(String userName, String userId, Book book) {
        this.userName = userName;
        this.userId = userId;
        this.book = book;
        this.issuedDate = System.currentTimeMillis();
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

    public String getFormattedIssuedDate() {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(issuedDate);
    }

    public int getDaysSinceIssued() {
        return (int) ((System.currentTimeMillis() - issuedDate) / (1000 * 60 * 60 * 24));
    }
}

// LibraryManagementSystem1 class
public class LibraryManagementSystem1 {
    private ArrayList<Book> books;
    private ArrayList<IssuedBook> issuedBooks;
    private JFrame frame;
    private JComboBox<String> bookComboBox;
    private DefaultTableModel issuedBookTableModel;

    public LibraryManagementSystem1() {
        books = new ArrayList<>();
        issuedBooks = new ArrayList<>();
        initializeBooks(); // Initialize books
        createUserDashboard();
    }

    private void initializeBooks() {
        // Add some books to the library
        books.add(new Book("Effective Java", "Joshua Bloch", "9780134686097"));
        books.add(new Book("Clean Code", "Robert C. Martin", "9780136083238"));
        books.add(new Book("Design Patterns", "Erich Gamma et al.", "9780201633610"));
    }

    private void createUserDashboard() {
        frame = new JFrame("User Dashboard");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 400);
        JTabbedPane tabbedPane = new JTabbedPane();

        tabbedPane.addTab("Issue Book", createIssueBookPanel());
        tabbedPane.addTab("Issued Books", createIssuedBooksPanel());

        frame.getContentPane().add(tabbedPane);
        frame.setVisible(true);
    }

    private JPanel createIssueBookPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 10, 10, 10);

        JLabel userNameLabel = new JLabel("User Name:");
        JTextField userNameField = new JTextField(15);
       
        JLabel userIdLabel = new JLabel("User ID:");
        JTextField userIdField = new JTextField(15);
       
        bookComboBox = new JComboBox<>();
        updateBookComboBox();

        gbc.gridx = 0; gbc.gridy = 0; panel.add(userNameLabel, gbc);
        gbc.gridx = 1; panel.add(userNameField, gbc);
        gbc.gridx = 0; gbc.gridy = 1; panel.add(userIdLabel, gbc);
        gbc.gridx = 1; panel.add(userIdField, gbc);
       
        JLabel issueBookLabel = new JLabel("Select Book:");
        gbc.gridx = 0; gbc.gridy = 2; panel.add(issueBookLabel, gbc);
        gbc.gridx = 1; panel.add(bookComboBox, gbc);

        JButton issueButton = new JButton("Issue Book");
        issueButton.addActionListener(e -> issueBook(userNameField.getText(), userIdField.getText()));

        gbc.gridx = 1; gbc.gridy = 3; panel.add(issueButton, gbc);

        return panel;
    }

    private void issueBook(String userName, String userId) {
        String selectedBookTitle = (String) bookComboBox.getSelectedItem();

        if (selectedBookTitle == null) {
            JOptionPane.showMessageDialog(frame, "Please select a book to issue.", "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Book bookToIssue = findBookByTitle(selectedBookTitle.split(" by ")[0]);
        if (bookToIssue != null) {
            bookToIssue.issueBook();
            issuedBooks.add(new IssuedBook(userName, userId, bookToIssue));
            JOptionPane.showMessageDialog(frame, "Book issued successfully!", "Book Issued", JOptionPane.INFORMATION_MESSAGE);
            updateBookComboBox();
            showReceipt(userName, userId, bookToIssue);
            loadIssuedBooks();
        } else {
            JOptionPane.showMessageDialog(frame, "Book not available.", "Issue Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void showReceipt(String userName, String userId, Book book) {
        String message = String.format("Receipt:\nUser: %s\nUser ID: %s\nIssued Book: %s\nPlease return within 7 days.",
                userName, userId, book.getTitle());
        JOptionPane.showMessageDialog(frame, message, "Receipt", JOptionPane.INFORMATION_MESSAGE);
    }

    private void updateBookComboBox() {
        bookComboBox.removeAllItems();
        for (Book book : getAvailableBooks()) {
            bookComboBox.addItem(book.toString());
        }
    }

    private ArrayList<Book> getAvailableBooks() {
        ArrayList<Book> availableBooks = new ArrayList<>();
        for (Book book : books) {
            if (!book.isIssued()) {
                availableBooks.add(book);
            }
        }
        return availableBooks;
    }

    private Book findBookByTitle(String title) {
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title) && !book.isIssued()) {
                return book;
            }
        }
        return null;
    }

    private JPanel createIssuedBooksPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        issuedBookTableModel = new DefaultTableModel(new String[]{"User Name", "User ID", "Book Title", "Issued Date", "Days Since Issued"}, 0);
        JTable issuedBookTable = new JTable(issuedBookTableModel);
        JScrollPane scrollPane = new JScrollPane(issuedBookTable);
       
        loadIssuedBooks();

        panel.add(scrollPane, BorderLayout.CENTER);
        return panel;
    }

    private void loadIssuedBooks() {
        issuedBookTableModel.setRowCount(0);
        for (IssuedBook issuedBook : issuedBooks) {
            issuedBookTableModel.addRow(new Object[]{
                issuedBook.getUserName(),
                issuedBook.getUserId(),
                issuedBook.getBook().getTitle(),
                issuedBook.getFormattedIssuedDate(),
                issuedBook.getDaysSinceIssued()
            });
        }
    }

    public static void main(String[] args) {
        new LibraryManagementSystem1();
    }
}
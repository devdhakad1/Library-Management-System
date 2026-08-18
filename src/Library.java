import java.util.ArrayList;
import java.util.Comparator;

public class Library {

    private ArrayList<Book> books = new ArrayList<>();

    // Add book
    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added successfully.");
    }

    // Remove book
    public void removeBook(int id) {

        Book book = findBookById(id);

        if (book == null) {
            System.out.println("Book not found.");
            return;
        }

        books.remove(book);
        System.out.println("Book removed successfully.");
    }

    // Search book by ID
    public Book findBookById(int id) {

        for (Book book : books) {
            if (book.getId() == id) {
                return book;
            }
        }

        return null;
    }

    // Search book by title
    public void searchByTitle(String title) {

        boolean found = false;

        for (Book book : books) {

            if (book.getTitle().toLowerCase()
                    .contains(title.toLowerCase())) {

                book.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("Book not found.");
        }
    }

    // Display all books
    public void displayBooks() {

        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }

        System.out.println("\n----- All Books -----");

        for (Book book : books) {
            book.display();
        }
    }

    // Sort books by title
    public void sortByTitle() {

        books.sort(Comparator.comparing(Book::getTitle));

        System.out.println("Books sorted by title.");
    }

    // Issue book
    public void issueBook(int id) {

        Book book = findBookById(id);

        if (book == null) {
            System.out.println("Book not found.");
            return;
        }

        if (book.isIssued()) {
            System.out.println("Book is already issued.");
            return;
        }

        book.issueBook();

        System.out.println("Book issued successfully.");
    }

    // Return book
    public void returnBook(int id) {

        Book book = findBookById(id);

        if (book == null) {
            System.out.println("Book not found.");
            return;
        }

        if (!book.isIssued()) {
            System.out.println("Book is already available.");
            return;
        }

        book.returnBook();

        System.out.println("Book returned successfully.");
    }
}
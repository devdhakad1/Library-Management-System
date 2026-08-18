import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Library library = new Library();

        while (true) {

            System.out.println("\n==============================");
            System.out.println("   LIBRARY MANAGEMENT SYSTEM");
            System.out.println("==============================");

            System.out.println("1. Add Book");
            System.out.println("2. Remove Book");
            System.out.println("3. Search Book by ID");
            System.out.println("4. Search Book by Title");
            System.out.println("5. Display All Books");
            System.out.println("6. Sort Books by Title");
            System.out.println("7. Issue Book");
            System.out.println("8. Return Book");
            System.out.println("9. Exit");

            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Enter Book ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Book Title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter Author Name: ");
                    String author = sc.nextLine();

                    library.addBook(
                            new Book(id, title, author)
                    );

                    break;

                case 2:

                    System.out.print("Enter Book ID: ");
                    int removeId = sc.nextInt();

                    library.removeBook(removeId);

                    break;

                case 3:

                    System.out.print("Enter Book ID: ");
                    int searchId = sc.nextInt();

                    Book book = library.findBookById(searchId);

                    if (book != null) {
                        book.display();
                    } else {
                        System.out.println("Book not found.");
                    }

                    break;

                case 4:

                    System.out.print("Enter Book Title: ");
                    String searchTitle = sc.nextLine();

                    library.searchByTitle(searchTitle);

                    break;

                case 5:

                    library.displayBooks();

                    break;

                case 6:

                    library.sortByTitle();

                    break;

                case 7:

                    System.out.print("Enter Book ID: ");
                    int issueId = sc.nextInt();

                    library.issueBook(issueId);

                    break;

                case 8:

                    System.out.print("Enter Book ID: ");
                    int returnId = sc.nextInt();

                    library.returnBook(returnId);

                    break;

                case 9:

                    System.out.println("Thank you for using Library Management System.");
                    sc.close();
                    return;

                default:

                    System.out.println("Invalid choice.");
            }
        }
    }
}
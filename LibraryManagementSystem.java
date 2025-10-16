import java.util.ArrayList;
import java.util.Scanner;

// Book class represents each book in the library
class Book {
    String title;
    String author;
    boolean isIssued;

    Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.isIssued = false;
    }
}

// Main Library Management System
public class LibraryManagementSystem {

    static ArrayList<Book> books = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;

        System.out.println("Welcome to Library Management System!");

        do {
            System.out.println("\nMenu:");
            System.out.println("1. Add Book");
            System.out.println("2. Issue Book");
            System.out.println("3. Return Book");
            System.out.println("4. View All Books");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1 -> addBook();
                case 2 -> issueBook();
                case 3 -> returnBook();
                case 4 -> viewBooks();
                case 5 -> System.out.println("Exiting system. Goodbye!");
                default -> System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 5);
    }

    // Add a new book to the library
    public static void addBook() {
        System.out.print("Enter book title: ");
        String title = scanner.nextLine();
        System.out.print("Enter book author: ");
        String author = scanner.nextLine();

        books.add(new Book(title, author));
        System.out.println("Book added successfully!");
    }

    // Issue a book
    public static void issueBook() {
        System.out.print("Enter book title to issue: ");
        String title = scanner.nextLine();

        for (Book book : books) {
            if (book.title.equalsIgnoreCase(title)) {
                if (!book.isIssued) {
                    book.isIssued = true;
                    System.out.println("Book issued successfully!");
                    return;
                } else {
                    System.out.println("Book is already issued.");
                    return;
                }
            }
        }
        System.out.println("Book not found.");
    }

    // Return a book
    public static void returnBook() {
        System.out.print("Enter book title to return: ");
        String title = scanner.nextLine();

        for (Book book : books) {
            if (book.title.equalsIgnoreCase(title)) {
                if (book.isIssued) {
                    book.isIssued = false;
                    System.out.println("Book returned successfully!");
                    return;
                } else {
                    System.out.println("This book was not issued.");
                    return;
                }
            }
        }
        System.out.println("Book not found.");
    }

    // View all books
    public static void viewBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }

        System.out.println("\nList of Books:");
        for (Book book : books) {
            String status = book.isIssued ? "Issued" : "Available";
            System.out.println("Title: " + book.title + ", Author: " + book.author + ", Status: " + status);
        }
    }
}

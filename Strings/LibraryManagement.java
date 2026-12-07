package Strings;


class Book {

    // Private data members (Encapsulation)
    private int bookId;
    private String title;
    private String author;
    private boolean issued;

    // Constructor
    Book(int bookId, String title, String author) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.issued = false;
    }

    // Method to issue book
    void issueBook() {
        if (issued) {
            System.out.println(title + " is already issued.");
        } else {
            issued = true;
            System.out.println(title + " issued successfully.");
        }
    }

    // Method to return book
    void returnBook() {
        if (issued) {
            issued = false;
            System.out.println(title + " returned successfully.");
        } else {
            System.out.println(title + " was not issued.");
        }
    }

    // Display book details
    void displayDetails() {
        System.out.println("\nBook ID: " + bookId);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Status: " +
            (issued ? "Issued" : "Available"));
    }
}

public class LibraryManagement {
    public static void main(String[] args) {

        // Creating book objects
        Book b1 = new Book(101, "Java Programming", "James Gosling");
        Book b2 = new Book(102, "Python Basics", "Guido van Rossum");

        // Display book details
        b1.displayDetails();
        b2.displayDetails();

        // Issue book
        System.out.println("\n--- Issue Operation ---");
        b1.issueBook();

        // Try issuing again
        b1.issueBook();

        // Return book
        System.out.println("\n--- Return Operation ---");
        b1.returnBook();

        // Display updated details
        b1.displayDetails();
    }
}

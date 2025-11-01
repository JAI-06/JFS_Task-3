package question1;

public class Library {
    private Book[] books;
    private int count;

    public Library() {
        books = new Book[5];
        count = 0;
    }
    // Add a new book
    public void addBook(Book book) {
        if (count < books.length) {
            books[count++] = book;
            System.out.println("question1.Book added successfully!");
        } else {
            System.out.println("question1.Library is full!");
        }
    }
    // Remove a book by ID
    public void removeBook(int bookID) {
        for (int i = 0; i < count; i++) {
            if (books[i].getBookID() == bookID) {
                books[i] = books[count - 1];
                books[count - 1] = null;
                count--;
                System.out.println("question1.Book removed successfully!");
                return;
            }
        }
        System.out.println("question1.Book not found!");
    }
    // Search for a book by ID
    public void searchBook(int bookID) {
        for (int i = 0; i < count; i++) {
            if (books[i].getBookID() == bookID) {
                System.out.println("question1.Book found: " + books[i]);
                return;
            }
        }
        System.out.println("question1.Book not found!");
    }
    // Display all books
    public void displayBooks() {
        if (count == 0) {
            System.out.println("No books in the library.");
        } else {
            System.out.println("Books in the question1.Library:");
            for (int i = 0; i < count; i++) {
                System.out.println(books[i]);
            }
        }
    }
}



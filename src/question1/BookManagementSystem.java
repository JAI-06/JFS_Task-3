package question1;

import java.util.Scanner;

public class BookManagementSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library library = new Library();
        int choice;

        do {
            System.out.println("\n=== question1.Library Management System ===");
            System.out.println("1. Add question1.Book");
            System.out.println("2. Remove question1.Book");
            System.out.println("3. Search question1.Book");
            System.out.println("4. Display All Books");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter question1.Book ID: ");
                    int id = sc.nextInt();
                    sc.nextLine(); // consume newline
                    System.out.print("Enter Title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();
                    System.out.print("Is Available (true/false): ");
                    boolean available = sc.nextBoolean();
                    library.addBook(new Book(id, title, author, available));
                    break;

                case 2:
                    System.out.print("Enter question1.Book ID to remove: ");
                    int removeId = sc.nextInt();
                    library.removeBook(removeId);
                    break;

                case 3:
                    System.out.print("Enter question1.Book ID to search: ");
                    int searchId = sc.nextInt();
                    library.searchBook(searchId);
                    break;

                case 4:
                    library.displayBooks();
                    break;

                case 5:
                    System.out.println("Exiting... Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 5);


            }
        }

/* output
=== question1.Library Management System ===
        1. Add question1.Book
2. Remove question1.Book
3. Search question1.Book
4. Display All Books
5. Exit
Enter your choice: 1
Enter question1.Book ID: 101
Enter Title: Java Programming
Enter Author: James Gosling
Is Available (true/false): true
question1.Book added successfully!

        === question1.Library Management System ===
        1. Add question1.Book
2. Remove question1.Book
3. Search question1.Book
4. Display All Books
5. Exit
Enter your choice: 1
Enter question1.Book ID: 102
Enter Title: Python Basics
Enter Author: Guido van Rossum
Is Available (true/false): true
question1.Book added successfully!

        === question1.Library Management System ===
        1. Add question1.Book
2. Remove question1.Book
3. Search question1.Book
4. Display All Books
5. Exit
Enter your choice: 4
Books in the question1.Library:
question1.Book ID: 101, Title: Java Programming, Author: James Gosling, Available: Yes
question1.Book ID: 102, Title: Python Basics, Author: Guido van Rossum, Available: Yes

=== question1.Library Management System ===
        1. Add question1.Book
2. Remove question1.Book
3. Search question1.Book
4. Display All Books
5. Exit
Enter your choice: 3
Enter question1.Book ID to search: 102
question1.Book found: question1.Book ID: 102, Title: Python Basics, Author: Guido van Rossum, Available: Yes

=== question1.Library Management System ===
        1. Add question1.Book
2. Remove question1.Book
3. Search question1.Book
4. Display All Books
5. Exit
Enter your choice: 2
Enter question1.Book ID to remove: 101
question1.Book removed successfully!

        === question1.Library Management System ===
        1. Add question1.Book
2. Remove question1.Book
3. Search question1.Book
4. Display All Books
5. Exit
Enter your choice: 4
Books in the question1.Library:
question1.Book ID: 102, Title: Python Basics, Author: Guido van Rossum, Available: Yes

=== question1.Library Management System ===
        1. Add question1.Book
2. Remove question1.Book
3. Search question1.Book
4. Display All Books
5. Exit
Enter your choice: 5
Exiting... Thank you!
*/

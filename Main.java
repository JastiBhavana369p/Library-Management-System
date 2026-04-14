
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Library lib = new Library();
        Scanner sc = new Scanner(System.in);

        lib.addBook(new Book(1, "Java Basics"));
        lib.addBook(new Book(2, "OOP Concepts"));

        int choice;

        do {
            System.out.println("\n=== Library Management System ===");
            System.out.println("1. View Books");
            System.out.println("2. Issue Book");
            System.out.println("3. Return Book");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    lib.viewBooks();
                    break;
                case 2:
                    System.out.print("Enter Book ID: ");
                    lib.issueBook(sc.nextInt());
                    break;
                case 3:
                    System.out.print("Enter Book ID: ");
                    lib.returnBook(sc.nextInt());
                    break;
                case 4:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 4);
    }
}

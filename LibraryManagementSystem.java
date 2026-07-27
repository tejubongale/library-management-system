import java.util.Scanner;

public class LibraryManagementSystem {

    private static Library library = new Library();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;

        System.out.println("===== Library Management System =====");

        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    addBook();
                    break;
                case "2":
                    addUser();
                    break;
                case "3":
                    library.viewBooks();
                    break;
                case "4":
                    library.viewUsers();
                    break;
                case "5":
                    issueBook();
                    break;
                case "6":
                    returnBook();
                    break;
                case "7":
                    running = false;
                    System.out.println("Exiting. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please select a number between 1 and 7.");
            }
        }

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n1. Add Book");
        System.out.println("2. Add User");
        System.out.println("3. View Books");
        System.out.println("4. View Users");
        System.out.println("5. Issue Book");
        System.out.println("6. Return Book");
        System.out.println("7. Exit");
        System.out.print("Enter your choice: ");
    }

    private static void addBook() {
        try {
            System.out.print("Enter Book ID: ");
            int id = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("Enter Title: ");
            String title = scanner.nextLine().trim();
            System.out.print("Enter Author: ");
            String author = scanner.nextLine().trim();

            library.addBook(id, title, author);
        } catch (NumberFormatException e) {
            System.out.println("Invalid ID. Must be numeric.");
        }
    }

    private static void addUser() {
        try {
            System.out.print("Enter User ID: ");
            int id = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("Enter Name: ");
            String name = scanner.nextLine().trim();

            library.addUser(id, name);
        } catch (NumberFormatException e) {
            System.out.println("Invalid ID. Must be numeric.");
        }
    }

    private static void issueBook() {
        try {
            System.out.print("Enter Book ID to issue: ");
            int bookId = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("Enter User ID: ");
            int userId = Integer.parseInt(scanner.nextLine().trim());

            library.issueBook(bookId, userId);
        } catch (NumberFormatException e) {
            System.out.println("Invalid ID. Must be numeric.");
        }
    }

    private static void returnBook() {
        try {
            System.out.print("Enter Book ID to return: ");
            int bookId = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("Enter User ID: ");
            int userId = Integer.parseInt(scanner.nextLine().trim());

            library.returnBook(bookId, userId);
        } catch (NumberFormatException e) {
            System.out.println("Invalid ID. Must be numeric.");
        }
    }
}

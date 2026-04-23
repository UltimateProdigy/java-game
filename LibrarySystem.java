import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class LibrarySystem {

    static class Book {
        private final String title;
        private final String author;
        private int quantityAvailable;

        Book(String title, String author, int quantityAvailable) {
            this.title = title;
            this.author = author;
            this.quantityAvailable = quantityAvailable;
        }

        String getTitle() { return title; }
        String getAuthor() { return author; }

        int getQuantityAvailable() { return quantityAvailable; }

        void addQuantity(int amount) {
            quantityAvailable += amount;
        }

        void borrow(int amount) {
            quantityAvailable -= amount;
        }

        void returnBooks(int amount) {
            quantityAvailable += amount;
        }
    }

    private final Map<String, Book> library = new LinkedHashMap<>();

    public static void main(String[] args) {
        new LibrarySystem().run();
    }

    private void run() {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    addBooks(scanner);
                    break;
                case "2":
                    borrowBooks(scanner);
                    break;
                case "3":
                    returnBooks(scanner);
                    break;
                case "4":
                    System.out.println("Exiting the program. Goodbye!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice. Please select 1, 2, 3, or 4.");
            }

            System.out.println();
        }
    }

    private void printMenu() {
        System.out.println("===== Library System =====");
        System.out.println("1. Add Books");
        System.out.println("2. Borrow Books");
        System.out.println("3. Return Books");
        System.out.println("4. Exit");
        System.out.print("Enter your choice: ");
    }

    private void addBooks(Scanner scanner) {
        System.out.print("Enter book title: ");
        String title = scanner.nextLine().trim();

        System.out.print("Enter book author: ");
        String author = scanner.nextLine().trim();

        int quantityToAdd = readPositiveInt(scanner, "Enter quantity to add: ");

        if (title.isEmpty() || author.isEmpty()) {
            System.out.println("Error: Title and author cannot be empty.");
            return;
        }

        Book existing = library.get(title);
        if (existing != null) {
            existing.addQuantity(quantityToAdd);
            System.out.println("Book already exists. Updated quantity successfully!");
        } else {
            library.put(title, new Book(title, author, quantityToAdd));
            System.out.println("New book added successfully!");
        }
    }

    private void borrowBooks(Scanner scanner) {
        System.out.print("Enter book title to borrow: ");
        String title = scanner.nextLine().trim();

        if (title.isEmpty()) {
            System.out.println("Error: Title cannot be empty.");
            return;
        }

        Book book = library.get(title);
        if (book == null) {
            System.out.println("Error: This book does not exist in the library.");
            return;
        }

        int amountToBorrow = readPositiveInt(scanner, "Enter number of books to borrow: ");

        if (amountToBorrow > book.getQuantityAvailable()) {
            System.out.println("Error: Not enough copies available.");
            System.out.println("Available: " + book.getQuantityAvailable());
        } else {
            book.borrow(amountToBorrow);
            System.out.println("Borrow successful!");
            System.out.println("Remaining quantity: " + book.getQuantityAvailable());
        }
    }

    private void returnBooks(Scanner scanner) {
        System.out.print("Enter book title to return: ");
        String title = scanner.nextLine().trim();

        if (title.isEmpty()) {
            System.out.println("Error: Title cannot be empty.");
            return;
        }

        Book book = library.get(title);
        if (book == null) {
            System.out.println("Error: This book does not belong to the library system.");
            return;
        }

        int amountToReturn = readPositiveInt(scanner, "Enter number of books to return: ");


        book.returnBooks(amountToReturn);
        System.out.println("Return successful!");
        System.out.println("New quantity: " + book.getQuantityAvailable());
    }

    private int readPositiveInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();

            try {
                int value = Integer.parseInt(line);
                if (value <= 0) {
                    System.out.println("Error: Please enter a positive integer.");
                    continue;
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Error: Invalid number. Please enter a valid positive integer.");
            }
        }
    }
}
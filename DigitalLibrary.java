import java.util.*;

class Book {
    int id;
    String title;
    String author;
    boolean isAvailable;

    public Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isAvailable = true;
    }

    @Override
    public String toString() {
        return id + " - " + title + " by " + author + (isAvailable ? " (Available)" : " (Borrowed)");
    }
}

public class DigitalLibrary {
    private static ArrayList<Book> books = new ArrayList<>();
    private static ArrayList<Book> borrowedBooks = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n===== Digital Library Management System =====");
            System.out.println("1. Admin Login");
            System.out.println("2. User Login");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    adminMenu();
                    break;
                case 2:
                    userMenu();
                    break;
                case 3:
                    System.out.println("👋 Exiting... Thank you for using the Library!");
                    break;
                default:
                    System.out.println("❌ Invalid choice. Try again.");
            }
        } while (choice != 3);
    }

    // Admin Menu
    public static void adminMenu() {
        int choice;
        do {
            System.out.println("\n===== Admin Menu =====");
            System.out.println("1. Add Book");
            System.out.println("2. Remove Book");
            System.out.println("3. View All Books");
            System.out.println("4. Back");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    addBook();
                    break;
                case 2:
                    removeBook();
                    break;
                case 3:
                    viewBooks();
                    break;
                case 4:
                    return;
                default:
                    System.out.println("❌ Invalid choice.");
            }
        } while (choice != 4);
    }

    // User Menu
    public static void userMenu() {
        int choice;
        do {
            System.out.println("\n===== User Menu =====");
            System.out.println("1. Search Book");
            System.out.println("2. Borrow Book");
            System.out.println("3. Return Book");
            System.out.println("4. View Borrowed Books");
            System.out.println("5. Back");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    searchBook();
                    break;
                case 2:
                    borrowBook();
                    break;
                case 3:
                    returnBook();
                    break;
                case 4:
                    viewBorrowedBooks();
                    break;
                case 5:
                    return;
                default:
                    System.out.println("❌ Invalid choice.");
            }
        } while (choice != 5);
    }

    // Admin Functions
    public static void addBook() {
        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Book Title: ");
        String title = sc.nextLine();
        System.out.print("Enter Author: ");
        String author = sc.nextLine();

        books.add(new Book(id, title, author));
        System.out.println("✅ Book added successfully!");
    }

    public static void removeBook() {
        System.out.print("Enter Book ID to remove: ");
        int id = sc.nextInt();
        sc.nextLine();
        for (Book b : books) {
            if (b.id == id) {
                books.remove(b);
                System.out.println("❌ Book removed successfully!");
                return;
            }
        }
        System.out.println("⚠️ Book not found.");
    }

    public static void viewBooks() {
        System.out.println("\n📚 List of Books:");
        if (books.isEmpty()) {
            System.out.println("No books available.");
        } else {
            for (Book b : books) {
                System.out.println(b);
            }
        }
    }

    // User Functions
    public static void searchBook() {
        System.out.print("Enter keyword to search: ");
        String keyword = sc.nextLine().toLowerCase();
        boolean found = false;
        for (Book b : books) {
            if (b.title.toLowerCase().contains(keyword) || b.author.toLowerCase().contains(keyword)) {
                System.out.println(b);
                found = true;
            }
        }
        if (!found) {
            System.out.println("⚠️ No book found with keyword: " + keyword);
        }
    }

    public static void borrowBook() {
        System.out.print("Enter Book ID to borrow: ");
        int id = sc.nextInt();
        sc.nextLine();
        for (Book b : books) {
            if (b.id == id && b.isAvailable) {
                b.isAvailable = false;
                borrowedBooks.add(b);
                System.out.println("✅ Book borrowed successfully!");
                return;
            }
        }
        System.out.println("⚠️ Book not available or invalid ID.");
    }

    public static void returnBook() {
        System.out.print("Enter Book ID to return: ");
        int id = sc.nextInt();
        sc.nextLine();
        for (Book b : borrowedBooks) {
            if (b.id == id) {
                b.isAvailable = true;
                borrowedBooks.remove(b);
                System.out.println("✅ Book returned successfully!");
                return;
            }
        }
        System.out.println("⚠️ You have not borrowed this book.");
    }

    public static void viewBorrowedBooks() {
        System.out.println("\n📖 Borrowed Books:");
        if (borrowedBooks.isEmpty()) {
            System.out.println("No books borrowed.");
        } else {
            for (Book b : borrowedBooks) {
                System.out.println(b);
            }
        }
    }
}

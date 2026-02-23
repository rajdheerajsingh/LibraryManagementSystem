import java.util.*;

class Book {
    private String id;
    private String title;
    private String category;
    private boolean isIssued;

    public Book(String id, String title, String category) {
        this.id = id;
        this.title = title;
        this.category = category;
        this.isIssued = false;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getCategory() { return category; }
    public boolean isIssued() { return isIssued; }
    public void setIssued(boolean issued) { isIssued = issued; }

    @Override
    public String toString() {
        return String.format("%-10s | %-25s | %-15s | %s",
                id, title, category, (isIssued ? "OUT (Issued)" : "IN (Available)"));
    }
}

public class LibrarySystem {
    private static Map<String, Book> inventory = new HashMap<>();
    private static Scanner scanner = new Scanner(System.in);

    static {
        inventory.put("SC001", new Book("SC001", "Modern Physics", "Science"));
        inventory.put("EC001", new Book("EC001", "Macro Economics", "Economics"));
        inventory.put("FC001", new Book("FC001", "Harry Potter", "Fiction"));
        inventory.put("PD001", new Book("PD001", "Atomic Habits", "Personal Dev"));
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n========================================");
            System.out.println("   LIBRARY MANAGEMENT SYSTEM - PORTAL");
            System.out.println("========================================");
            System.out.println("1. ADMIN LOGIN (Maintenance)");
            System.out.println("2. USER LOGIN (Transactions)");
            System.out.println("3. EXIT SYSTEM");
            System.out.print("Select Access Level: ");

            try {
                int role = Integer.parseInt(scanner.nextLine());
                if (role == 1) adminPortal();
                else if (role == 2) userPortal();
                else if (role == 3) System.exit(0);
                else System.out.println("Invalid Selection.");
            } catch (Exception e) {
                System.out.println("Error: Please enter a valid numeric option.");
            }
        }
    }

    private static void adminPortal() {
        while (true) {
            System.out.println("\n--- ADMIN MAINTENANCE MENU ---");
            System.out.println("1. Add New Book Record");
            System.out.println("2. View Master Inventory Report");
            System.out.println("3. Logout Admin");
            System.out.print("Action: ");

            int choice = Integer.parseInt(scanner.nextLine());
            if (choice == 3) break;

            if (choice == 1) {
                System.out.print("Enter Book ID: "); String id = scanner.nextLine();
                System.out.print("Enter Title: "); String title = scanner.nextLine();
                System.out.print("Enter Category: "); String cat = scanner.nextLine();
                inventory.put(id, new Book(id, title, cat));
                System.out.println("System Log: Record Updated Successfully.");
            } else if (choice == 2) {
                generateReport();
            }
        }
    }

    private static void userPortal() {
        while (true) {
            System.out.println("\n--- USER TRANSACTION MENU ---");
            System.out.println("1. Search & Check Availability");
            System.out.println("2. Issue Book");
            System.out.println("3. Return Book & Calculate Fine");
            System.out.println("4. Logout User");
            System.out.print("Action: ");

            int choice = Integer.parseInt(scanner.nextLine());
            if (choice == 4) break;

            System.out.print("Enter Book ID: ");
            String id = scanner.nextLine();
            Book book = inventory.get(id);

            if (book == null) {
                System.out.println("System Error: Reference ID not found.");
                continue;
            }

            switch (choice) {
                case 1 -> System.out.println("Current Status: " + book);
                case 2 -> {
                    if (!book.isIssued()) {
                        book.setIssued(true);
                        System.out.println("Transaction: Book issued successfully.");
                    } else {
                        System.out.println("Denied: Book currently unavailable.");
                    }
                }
                case 3 -> {
                    System.out.print("Enter delay days (0 if on-time): ");
                    int days = Integer.parseInt(scanner.nextLine());
                    if (days > 0) {
                        System.out.println("Fine Generated: ₹" + (days * 10));
                    }
                    book.setIssued(false);
                    System.out.println("Transaction: Return processed.");
                }
            }
        }
    }

    private static void generateReport() {
        System.out.println("\n------------------------------------------------------------");
        System.out.println("ID         | Title                     | Category        | Status");
        System.out.println("------------------------------------------------------------");
        inventory.values().forEach(System.out::println);
        System.out.println("------------------------------------------------------------");
    }
}
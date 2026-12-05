import java.util.Scanner;

public class Main {
    private static Library library = new Library();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            printMenu();
            int choice = readInt("Enter choice: ");
            switch (choice) {
                case 1: addItemFlow(); break;
                case 2: addMemberFlow(); break;
                case 3: borrowFlow(); break;
                case 4: returnFlow(); break;
                case 5: library.listCatalog(); break;
                case 6: library.printReport(); break;
                case 7:
                    System.out.println("Goodbye!");
                    return;
                // Bonus
                case 8:
                    System.out.print("Keyword: ");
                    library.searchByTitle(scanner.nextLine());
                    break;
                case 9:
                    library.listAvailableOnly();
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n====== Library Lending System ======");
        System.out.println("1. Add Item");
        System.out.println("2. Add Member");
        System.out.println("3. Borrow Item");
        System.out.println("4. Return Item");
        System.out.println("5. List Catalog");
        System.out.println("6. Report");
        System.out.println("7. Exit");
        System.out.println("8. Search by title (bonus)");
        System.out.println("9. Show available only (bonus)");
    }

    private static void addItemFlow() {
        try {
            System.out.println("Kind (1=Book, 2=Magazine, 3=DVD):");
            int kind = readInt("> ");
            System.out.print("Title: ");
            String title = scanner.nextLine().trim();

            LibraryItem item;
            switch (kind) {
                case 1:
                    System.out.print("Author: ");
                    String author = scanner.nextLine().trim();
                    int pages = readInt("Pages: ");
                    item = new Book(title, author, pages);
                    break;
                case 2:
                    int issue = readInt("Issue number: ");
                    item = new Magazine(title, issue);
                    break;
                case 3:
                    int runtime = readInt("Runtime minutes: ");
                    item = new DVD(title, runtime);
                    break;
                default:
                    System.out.println("Unknown kind.");
                    return;
            }
            library.addItem(item);
            System.out.println("Added: " + item.getId());
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void addMemberFlow() {
        try {
            System.out.print("Member id: ");
            String id = scanner.nextLine().trim();
            System.out.print("Name: ");
            String name = scanner.nextLine().trim();
            int max = readInt("Max allowed items: ");
            library.addMember(new Member(id, name, max));
            System.out.println("Member added: " + id);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void borrowFlow() {
        System.out.print("Member id: ");
        String mid = scanner.nextLine().trim();
        System.out.print("Item id: ");
        String iid = scanner.nextLine().trim();
        try {
            library.borrowItem(mid, iid);
            System.out.println("Borrowed " + iid + " to " + mid + ".");
        } catch (LibraryException e) {
            System.out.println("Could not borrow: " + e.getMessage());
        }
    }

    private static void returnFlow() {
        System.out.print("Member id: ");
        String mid = scanner.nextLine().trim();
        System.out.print("Item id: ");
        String iid = scanner.nextLine().trim();
        try {
            library.returnItem(mid, iid);
            System.out.println("Returned " + iid + " from " + mid + ".");
        } catch (LibraryException e) {
            System.out.println("Could not return: " + e.getMessage());
        }
    }

    // Safe integer reader, prevents crash on bad input
    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}
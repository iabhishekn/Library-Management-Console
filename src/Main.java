import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final Library lib = new Library();

    public static void main(String[] args) {
        printHeader();
        boolean running = true;
        while (running) {
            printMainMenu();
            String opt = sc.nextLine().trim();
            switch (opt) {
                case "1":
                    viewAllBooksPaged();
                    break;
                case "2":
                    categoriesMenu();
                    break;
                case "3":
                    searchBooks();
                    pauseReturn();
                    break;
                case "4":
                    addUser();
                    pauseReturn();
                    break;
                case "5":
                    borrowBook();
                    pauseReturn();
                    break;
                case "6":
                    returnBook();
                    pauseReturn();
                    break;
                case "7":
                    listOpenTransactions();
                    pauseReturn();
                    break;
                case "8":
                    listAllTransactions();
                    pauseReturn();
                    break;
                case "9":
                    showPopular();
                    pauseReturn();
                    break;
                case "H": case "h":
                    myBorrowHistory();
                    pauseReturn();
                    break;
                case "F": case "f":
                    myFines();
                    pauseReturn();
                    break;
                case "R": case "r":
                    overdueReport();
                    pauseReturn();
                    break;
                case "0":
                    lib.saveAll();
                    System.out.println("Saved. Exiting. Bye.");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }

    private static void printHeader() {
        System.out.println("============================================");
        System.out.println("         VIT BHOPAL LIBRARY SYSTEM");
        System.out.println("============================================");
    }

    private static void printMainMenu() {
        System.out.println("\nMain Menu:");
        System.out.println("1) View All Books (paged, 10 per page)");
        System.out.println("2) Browse by Category");
        System.out.println("3) Search Books");
        System.out.println("4) Add User");
        System.out.println("5) Borrow Book");
        System.out.println("6) Return Book");
        System.out.println("7) View Issued (Open) Transactions");
        System.out.println("8) View All Transactions");
        System.out.println("9) Popular Books (Top 10)");
        System.out.println("H) View Borrow History (enter reg no)");
        System.out.println("F) View Outstanding Fines (enter reg no)");
        System.out.println("R) Overdue Report (all overdue books & total fines)");
        System.out.println("0) Save & Exit");
        System.out.print("Choose: ");
    }

    // ---------- Pagination: 10 books per page ----------
    private static void viewAllBooksPaged() {
        List<Book> books = lib.listBooks();
        if (books.isEmpty()) { System.out.println("No books."); return; }

        final int pageSize = 10;
        int total = books.size();
        int totalPages = (total + pageSize - 1) / pageSize;
        int page = 0;

        while (true) {
            int start = page * pageSize;
            int end = Math.min(start + pageSize, total);
            System.out.printf("%nShowing books %d - %d of %d (Page %d of %d)%n", start+1, end, total, page+1, totalPages);
            printBooksTableHeader();
            for (int i = start; i < end; i++) printBookRow(books.get(i));

            System.out.println("\nCommands: N (next), P (prev), B (back to menu)");
            System.out.print("Choose: ");
            String c = sc.nextLine().trim();
            if (c.equalsIgnoreCase("N")) {
                if (page+1 < totalPages) page++; else System.out.println("Already last page.");
            } else if (c.equalsIgnoreCase("P")) {
                if (page > 0) page--; else System.out.println("Already first page.");
            } else if (c.equalsIgnoreCase("B")) {
                return;
            } else {
                System.out.println("Invalid command.");
            }
        }
    }

    private static void printBooksTableHeader() {
        System.out.printf("%-18s | %-36s | %-18s | %-20s | %s%n",
                "ISBN", "Title", "Author", "Section", "Avail/Total");
        System.out.println("-----------------------------------------------------------------------------------------------------------");
    }

    private static void printBookRow(Book b) {
        String shortTitle = b.getTitle().length() > 34 ? b.getTitle().substring(0, 31) + "..." : b.getTitle();
        String shortAuthor = b.getAuthor().length() > 16 ? b.getAuthor().substring(0, 13) + "..." : b.getAuthor();
        System.out.printf("%-18s | %-36s | %-18s | %-20s | %d/%d%n",
                b.getIsbn(), shortTitle, shortAuthor, b.getSection(), b.getAvailableCopies(), b.getTotalCopies());
    }

    // ---------- categories (unchanged) ----------
    private static void categoriesMenu() {
        while (true) {
            List<String> sections = lib.getSections();
            if (sections.isEmpty()) { System.out.println("No categories."); return; }
            System.out.println("\nCategories:");
            int i = 1;
            for (String s : sections) System.out.printf("%d) %s%n", i++, s);
            System.out.println("B) Back");
            System.out.print("Choose: ");
            String sel = sc.nextLine().trim();
            if (sel.equalsIgnoreCase("B")) return;
            try {
                int idx = Integer.parseInt(sel) - 1;
                if (idx < 0 || idx >= sections.size()) { System.out.println("Invalid."); continue; }
                String chosen = sections.get(idx);
                subsectionsMenu(chosen);
            } catch (NumberFormatException ex) { System.out.println("Invalid."); }
        }
    }

    private static void subsectionsMenu(String topSection) {
        while (true) {
            List<String> subs = lib.getSubsections(topSection);
            System.out.println("\n[" + topSection + "] Subcategories:");
            if (subs.isEmpty()) {
                System.out.println("No subcategories. Listing all books under: " + topSection);
                List<Book> bs = lib.booksBySection(topSection);
                if (bs.isEmpty()) System.out.println("No books found.");
                else { printBooksTableHeader(); bs.forEach(Main::printBookRow); }
                System.out.println("B) Back");
                System.out.print("Choose: ");
                String in = sc.nextLine().trim();
                if (in.equalsIgnoreCase("B")) return;
            } else {
                int i = 1;
                for (String s : subs) System.out.printf("%d) %s%n", i++, s);
                System.out.println("A) All books in " + topSection);
                System.out.println("B) Back");
                System.out.print("Choose: ");
                String in = sc.nextLine().trim();
                if (in.equalsIgnoreCase("B")) return;
                if (in.equalsIgnoreCase("A")) {
                    List<Book> bs = lib.booksBySection(topSection);
                    if (bs.isEmpty()) System.out.println("No books found.");
                    else { printBooksTableHeader(); bs.forEach(Main::printBookRow); }
                    pauseReturn();
                    continue;
                }
                try {
                    int idx = Integer.parseInt(in) - 1;
                    if (idx < 0 || idx >= subs.size()) { System.out.println("Invalid."); continue; }
                    String chosenSub = subs.get(idx);
                    String prefix = topSection + "/" + chosenSub;
                    List<Book> bs = lib.booksBySection(prefix);
                    if (bs.isEmpty()) System.out.println("No books found.");
                    else { printBooksTableHeader(); bs.forEach(Main::printBookRow); }
                    pauseReturn();
                } catch (NumberFormatException nfe) { System.out.println("Invalid."); }
            }
        }
    }

    private static void searchBooks() {
        System.out.print("Query: ");
        String q = sc.nextLine().trim();
        List<Book> res = lib.searchBooks(q);
        if (res.isEmpty()) System.out.println("No results for: " + q);
        else { printBooksTableHeader(); res.forEach(Main::printBookRow); }
    }

    private static void addUser() {
        System.out.print("User ID (eg. 24BCE10101): "); String id = sc.nextLine().trim();
        System.out.print("Name: "); String name = sc.nextLine().trim();
        System.out.print("Role (student/staff/admin): "); String role = sc.nextLine().trim();
        System.out.print("PIN: "); String pin = sc.nextLine().trim();
        lib.addUser(new User(id, name, role, pin));
        System.out.println("User added: " + id + " | " + name);
    }

    // Borrow now enforces the library limit and shows current borrowed count
    private static void borrowBook() {
        System.out.print("User ID (reg no): "); String uid = sc.nextLine().trim();
        User u = lib.findUserById(uid);
        if (u == null) { System.out.println("User not found. Add user first."); return; }
        int currently = lib.countOpenBorrows(uid);
        System.out.println("Currently borrowed: " + currently + " | Limit: " + lib.getMaxBorrowsPerUser());
        if (currently >= lib.getMaxBorrowsPerUser()) {
            System.out.println("Cannot borrow: limit reached. Return a book first.");
            return;
        }
        System.out.print("Book ISBN: "); String isbn = sc.nextLine().trim();
        String r = lib.borrowBook(uid, isbn);
        System.out.println(r);
    }

    private static void returnBook() {
        System.out.print("Transaction ID: "); String txn = sc.nextLine().trim();
        String r = lib.returnBook(txn);
        System.out.println(r);
    }

    private static void listOpenTransactions() {
        List<Transaction> open = lib.listOpenTxns();
        if (open.isEmpty()) System.out.println("No open transactions.");
        else open.forEach(System.out::println);
    }

    private static void listAllTransactions() {
        lib.listAllTxns().forEach(System.out::println);
    }

    private static void showPopular() {
        List<Book> top = lib.mostBorrowedBooks(10);
        if (top.isEmpty()) { System.out.println("No data."); return; }
        System.out.println("Most Borrowed Books:");
        printBooksTableHeader();
        top.forEach(Main::printBookRow);
    }

    private static void myBorrowHistory() {
        System.out.print("Enter User ID (reg no): ");
        String uid = sc.nextLine().trim();
        List<Transaction> h = lib.listUserTransactions(uid);
        if (h.isEmpty()) System.out.println("No history for: " + uid);
        else h.forEach(System.out::println);
    }

    private static void myFines() {
        System.out.print("Enter User ID (reg no): ");
        String uid = sc.nextLine().trim();
        double owe = lib.getOutstandingFine(uid);
        System.out.printf("Outstanding fine for %s: ₹%.2f%n", uid, owe);
        if (owe > 0) System.out.println("Return overdue books to clear fines (use Return Book with TXN ID).");
    }

    private static void overdueReport() {
        List<Transaction> overdue = lib.getOverdueTransactions();
        if (overdue.isEmpty()) {
            System.out.println("No overdue transactions. Good job!");
            return;
        }
        System.out.println("\nOverdue Transactions:");
        System.out.println("TXN ID | User ID | ISBN | Borrow Date | Days overdue | Fine (₹)");
        System.out.println("---------------------------------------------------------------------");
        for (Transaction t : overdue) {
            long days = java.time.temporal.ChronoUnit.DAYS.between(t.getBorrowDate(), java.time.LocalDate.now());
            long overdueDays = Math.max(0, days - lib.getDueDays());
            double fine = overdueDays * lib.getFinePerDay();
            System.out.printf("%s | %s | %s | %s | %d | %.2f%n",
                    t.getTxnId(), t.getUserId(), t.getIsbn(), t.getBorrowDate().toString(), overdueDays, fine);
        }
        System.out.println("---------------------------------------------------------------------");
        System.out.printf("Total outstanding fines (all overdue): ₹%.2f%n", lib.totalOutstandingFines());
    }

    private static void pauseReturn() {
        System.out.println("\nPress Enter to return to Main Menu...");
        sc.nextLine();
    }
}
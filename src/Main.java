import dao.BookDAO;
import dao.MemberDAO;
import dao.IssueDAO;
import model.Book;
import service.LibraryService;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        BookDAO bookDAO = new BookDAO();
        MemberDAO memberDAO = new MemberDAO();
        IssueDAO issueDAO = new IssueDAO();
        LibraryService service = new LibraryService();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add book");
            System.out.println("2. View all books");
            System.out.println("3. Search book by title");
            System.out.println("4. Add member");
            System.out.println("5. Issue book");
            System.out.println("6. Return book");
            System.out.println("7. Overdue books");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            try {
                int choice = Integer.parseInt(sc.nextLine().trim());

                switch (choice) {
                    case 1:
                        System.out.print("Book ID: ");
                        int id = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Title: ");
                        String title = sc.nextLine();
                        System.out.print("Author: ");
                        String author = sc.nextLine();
                        System.out.print("Copies: ");
                        int copies = Integer.parseInt(sc.nextLine().trim());
                        bookDAO.addBook(new Book(id, title, author, copies));
                        System.out.println("Book added.");
                        break;

                    case 2:
                        for (Book b : bookDAO.getAllBooks()) System.out.println(b);
                        break;

                    case 3:
                        System.out.print("Keyword: ");
                        for (Book b : bookDAO.searchByTitle(sc.nextLine())) System.out.println(b);
                        break;

                    case 4:
                        System.out.print("Name: ");
                        String name = sc.nextLine();
                        System.out.print("Email: ");
                        String email = sc.nextLine();
                        memberDAO.addMember(name, email);
                        System.out.println("Member added.");
                        break;

                    case 5:
                        System.out.print("Member ID: ");
                        int mid = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Book ID: ");
                        int bid = Integer.parseInt(sc.nextLine().trim());
                        int issueId = service.issueBook(mid, bid);
                        System.out.println("Issued! Issue ID: " + issueId + " (due in 14 days)");
                        break;

                    case 6:
                        System.out.print("Issue ID: ");
                        int iid = Integer.parseInt(sc.nextLine().trim());
                        int fine = service.returnBook(iid);
                        System.out.println("Returned. Fine: Rs " + fine);
                        break;

                    case 0:
                        System.out.println("Goodbye!");
                        return;

                    case 7:
                        var overdue = issueDAO.getOverdueBooks();
                        if (overdue.isEmpty()) System.out.println("No overdue books.");
                        else for (String line : overdue) System.out.println(line);
                        break;

                    default:
                        System.out.println("Invalid choice.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number.");
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
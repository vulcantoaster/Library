import java.util.Scanner;

public class LibrarySystem {
    public static void main(String[] args) {
        Inventory library = new Inventory();
        Scanner sc = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n--- Library System Menu ---");
            System.out.println("1. Add Book      2. Borrow Book");
            System.out.println("3. Return Book   4. Search by Title");
            System.out.println("5. Print All     6. Exit");
            System.out.print("Select an option: ");

            try {
                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1:
                        System.out.print("Enter ID: ");
                        int id = Integer.parseInt(sc.nextLine());
                        System.out.print("Enter Title: ");
                        String title = sc.nextLine();
                        System.out.print("Enter Author: ");
                        String author = sc.nextLine();
                        System.out.print("Enter ISBN: ");
                        String isbn = sc.nextLine();
                        System.out.print("Enter Pages: ");
                        int pages = Integer.parseInt(sc.nextLine());

                        library.addBook(new Book(id, title, author, isbn, pages));
                        break;

                    case 2:
                        System.out.print("Enter Book ID to borrow: ");
                        int borrowId = Integer.parseInt(sc.nextLine());
                        if (library.borrowBook(borrowId)) {
                            System.out.println("Book successfully borrowed.");
                        } else {
                            System.out.println("Error: Book not found or already borrowed.");
                        }
                        break;

                    case 3:
                        System.out.print("Enter Book ID to return: ");
                        int returnId = Integer.parseInt(sc.nextLine());
                        if (library.returnBook(returnId)) {
                            System.out.println("Book successfully returned.");
                        } else {
                            System.out.println("Error: This book is not in the lending list.");
                        }
                        break;

                    case 4:
                        System.out.print("Enter title (full or partial): ");
                        String searchTitle = sc.nextLine();
                        library.searchByTitle(searchTitle);
                        break;

                    case 5:
                        library.printAll();
                        break;

                    case 6:
                        running = false;
                        System.out.println("Exiting the program. Goodbye!");
                        break;

                    default:
                        System.out.println("Invalid option. Please choose 1-6.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number.");
            } catch (Exception e) {
                System.out.println("An unexpected error occurred: " + e.getMessage());
            }
        }
        sc.close();
    }
}
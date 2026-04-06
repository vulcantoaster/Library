import java.util.ArrayList;

public class Inventory {
    private ArrayList<Book> mainInventory = new ArrayList<>();
    private ArrayList<Book> lendingInventory = new ArrayList<>();

    public void addBook(Book book) {
        mainInventory.add(book);
        System.out.println("Book added to the library.");
    }

    public boolean borrowBook(int id) {
        for (Book b : mainInventory) {
            if (b.getId() == id) {
                lendingInventory.add(b);
                mainInventory.remove(b);
                return true;
            }
        }
        return false;
    }

    public boolean returnBook(int id) {
        for (Book b : lendingInventory) {
            if (b.getId() == id) {
                mainInventory.add(b);
                lendingInventory.remove(b);
                return true;
            }
        }
        return false;
    }

    public void printAll() {
        if (mainInventory.isEmpty()) {
            System.out.println("The main inventory is currently empty.");
        } else {
            for (Book b : mainInventory) {
                b.printBookInfo();
            }
        }
    }

    public void searchByTitle(String title) {
        boolean found = false;
        for (Book b : mainInventory) {
            if (b.getTitle().toLowerCase().contains(title.toLowerCase())) {
                b.printBookInfo();
                found = true;
            }
        }
        if (!found) System.out.println("No matching book found.");
    }
}
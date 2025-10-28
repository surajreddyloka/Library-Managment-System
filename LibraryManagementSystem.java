import java.util.*;

class Book {
    int id;
    String title;
    String author;
    boolean available;

    Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.available = true;
    }

    void show() {
        System.out.println(id + " - " + title + " by " + author + " | " + (available ? "Available" : "Issued"));
    }
}

class Library {
    ArrayList<Book> books = new ArrayList<>();

    void addBook(Book b) {
        books.add(b);
        System.out.println("Book added.");
    }

    void display() {
        if (books.isEmpty()) {
            System.out.println("No books in library.");
        } else {
            for (Book b : books) b.show();
        }
    }

    void search(String t) {
        boolean found = false;
        for (Book b : books) {
            if (b.title.equalsIgnoreCase(t)) {
                b.show();
                found = true;
            }
        }
        if (!found) System.out.println("Book not found.");
    }

    void borrow(int id) {
        for (Book b : books) {
            if (b.id == id && b.available) {
                b.available = false;
                System.out.println("You borrowed: " + b.title);
                return;
            }
        }
        System.out.println("Not available.");
    }

    void returnBook(int id) {
        for (Book b : books) {
            if (b.id == id && !b.available) {
                b.available = true;
                System.out.println("You returned: " + b.title);
                return;
            }
        }
        System.out.println("Invalid book ID.");
    }
}

public class LibraryManagementSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library lib = new Library();

        while (true) {
            System.out.println("\n1. Add Book\n2. Show Books\n3. Search Book\n4. Borrow Book\n5. Return Book\n6. Exit");
            System.out.print("Choice: ");
            int ch = sc.nextInt();
            sc.nextLine();

            if (ch == 1) {
                System.out.print("Book ID: ");
                int id = sc.nextInt();
                sc.nextLine();
                System.out.print("Title: ");
                String t = sc.nextLine();
                System.out.print("Author: ");
                String a = sc.nextLine();
                lib.addBook(new Book(id, t, a));
            } else if (ch == 2) {
                lib.display();
            } else if (ch == 3) {
                System.out.print("Enter title: ");
                String t = sc.nextLine();
                lib.search(t);
            } else if (ch == 4) {
                System.out.print("Enter book ID: ");
                int id = sc.nextInt();
                lib.borrow(id);
            } else if (ch == 5) {
                System.out.print("Enter book ID: ");
                int id = sc.nextInt();
                lib.returnBook(id);
            } else if (ch == 6) {
                System.out.println("Goodbye!");
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }
}

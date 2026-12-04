import java.util.Scanner;

// Q5: Doubly Linked List - Library Management System
public class LibraryManagement {

    static class Node {
        String title, author, genre;
        int id;
        boolean available;
        Node prev, next;

        Node(String title, String author, String genre, int id, boolean available) {
            this.title = title;
            this.author = author;
            this.genre = genre;
            this.id = id;
            this.available = available;
        }
    }

    static Node head = null, tail = null;
    static Scanner sc = new Scanner(System.in);

    static int readInt(String msg) {
        System.out.print(msg);
        return Integer.parseInt(sc.nextLine().trim());
    }

    static String readStr(String msg) {
        System.out.print(msg);
        return sc.nextLine().trim();
    }

    static Node readBook() {
        String title = readStr("Book Title: ");
        String author = readStr("Author: ");
        String genre = readStr("Genre: ");
        int id = readInt("Book ID: ");
        String st = readStr("Available? (yes/no): ");
        return new Node(title, author, genre, id, st.equalsIgnoreCase("yes"));
    }

    static void addBeginning(Node n) {
        n.next = head;
        if (head != null) head.prev = n;
        else tail = n;
        head = n;
    }

    static void addEnd(Node n) {
        n.prev = tail;
        if (tail != null) tail.next = n;
        else head = n;
        tail = n;
    }

    static void addAtPosition(Node n, int pos) {
        if (pos <= 1) {
            addBeginning(n);
            return;
        }
        Node t = head;
        for (int i = 1; i < pos - 1 && t != null; i++) t = t.next;
        if (t == null) {
            System.out.println("Invalid position!");
            return;
        }
        if (t == tail) {
            addEnd(n);
            return;
        }
        n.next = t.next;
        n.prev = t;
        t.next.prev = n;
        t.next = n;
    }

    static void removeById(int id) {
        Node t = head;
        while (t != null && t.id != id) t = t.next;
        if (t == null) {
            System.out.println("Book not found!");
            return;
        }
        if (t.prev != null) t.prev.next = t.next;
        else head = t.next;
        if (t.next != null) t.next.prev = t.prev;
        else tail = t.prev;
        System.out.println("Book removed.");
    }

    static void print(Node t) {
        System.out.println(t.id + " | " + t.title + " | " + t.author + " | " + t.genre
                + " | " + (t.available ? "Available" : "Issued"));
    }

    static void searchByTitle(String title) {
        boolean found = false;
        for (Node t = head; t != null; t = t.next) {
            if (t.title.equalsIgnoreCase(title)) {
                print(t);
                found = true;
            }
        }
        if (!found) System.out.println("Book not found!");
    }

    static void searchByAuthor(String author) {
        boolean found = false;
        for (Node t = head; t != null; t = t.next) {
            if (t.author.equalsIgnoreCase(author)) {
                print(t);
                found = true;
            }
        }
        if (!found) System.out.println("Book not found!");
    }

    static void updateAvailability(int id, boolean status) {
        for (Node t = head; t != null; t = t.next) {
            if (t.id == id) {
                t.available = status;
                System.out.println("Status updated.");
                return;
            }
        }
        System.out.println("Book not found!");
    }

    static void displayForward() {
        if (head == null) {
            System.out.println("No books.");
            return;
        }
        for (Node t = head; t != null; t = t.next) print(t);
    }

    static void displayReverse() {
        if (tail == null) {
            System.out.println("No books.");
            return;
        }
        for (Node t = tail; t != null; t = t.prev) print(t);
    }

    static int count() {
        int c = 0;
        for (Node t = head; t != null; t = t.next) c++;
        return c;
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n--- Library Management System ---");
            System.out.println("1. Add at beginning");
            System.out.println("2. Add at end");
            System.out.println("3. Add at position");
            System.out.println("4. Remove by Book ID");
            System.out.println("5. Search by Title");
            System.out.println("6. Search by Author");
            System.out.println("7. Update availability");
            System.out.println("8. Display forward");
            System.out.println("9. Display reverse");
            System.out.println("10. Count books");
            System.out.println("0. Exit");
            int ch = readInt("Choice: ");
            switch (ch) {
                case 1: addBeginning(readBook()); break;
                case 2: addEnd(readBook()); break;
                case 3:
                    int pos = readInt("Position: ");
                    addAtPosition(readBook(), pos);
                    break;
                case 4: removeById(readInt("Book ID: ")); break;
                case 5: searchByTitle(readStr("Title: ")); break;
                case 6: searchByAuthor(readStr("Author: ")); break;
                case 7:
                    int id = readInt("Book ID: ");
                    String st = readStr("Available? (yes/no): ");
                    updateAvailability(id, st.equalsIgnoreCase("yes"));
                    break;
                case 8: displayForward(); break;
                case 9: displayReverse(); break;
                case 10: System.out.println("Total books: " + count()); break;
                case 0: return;
                default: System.out.println("Invalid choice!");
            }
        }
    }
}

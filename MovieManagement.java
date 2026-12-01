import java.util.Scanner;

// Q2: Doubly Linked List - Movie Management System
public class MovieManagement {

    static class Node {
        String title, director;
        int year;
        double rating;
        Node prev, next;

        Node(String title, String director, int year, double rating) {
            this.title = title;
            this.director = director;
            this.year = year;
            this.rating = rating;
        }
    }

    static Node head = null, tail = null;
    static Scanner sc = new Scanner(System.in);

    static int readInt(String msg) {
        System.out.print(msg);
        return Integer.parseInt(sc.nextLine().trim());
    }

    static double readDouble(String msg) {
        System.out.print(msg);
        return Double.parseDouble(sc.nextLine().trim());
    }

    static String readStr(String msg) {
        System.out.print(msg);
        return sc.nextLine().trim();
    }

    static Node readMovie() {
        String title = readStr("Movie Title: ");
        String director = readStr("Director: ");
        int year = readInt("Year of Release: ");
        double rating = readDouble("Rating: ");
        return new Node(title, director, year, rating);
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

    static void removeByTitle(String title) {
        Node t = head;
        while (t != null && !t.title.equalsIgnoreCase(title)) t = t.next;
        if (t == null) {
            System.out.println("Movie not found!");
            return;
        }
        if (t.prev != null) t.prev.next = t.next;
        else head = t.next;
        if (t.next != null) t.next.prev = t.prev;
        else tail = t.prev;
        System.out.println("Movie removed.");
    }

    static void print(Node t) {
        System.out.println(t.title + " | " + t.director + " | " + t.year + " | " + t.rating);
    }

    static void searchByDirector(String director) {
        boolean found = false;
        for (Node t = head; t != null; t = t.next) {
            if (t.director.equalsIgnoreCase(director)) {
                print(t);
                found = true;
            }
        }
        if (!found) System.out.println("No movie found.");
    }

    static void searchByRating(double rating) {
        boolean found = false;
        for (Node t = head; t != null; t = t.next) {
            if (t.rating == rating) {
                print(t);
                found = true;
            }
        }
        if (!found) System.out.println("No movie found.");
    }

    static void displayForward() {
        if (head == null) {
            System.out.println("No movies.");
            return;
        }
        for (Node t = head; t != null; t = t.next) print(t);
    }

    static void displayReverse() {
        if (tail == null) {
            System.out.println("No movies.");
            return;
        }
        for (Node t = tail; t != null; t = t.prev) print(t);
    }

    static void updateRating(String title, double rating) {
        for (Node t = head; t != null; t = t.next) {
            if (t.title.equalsIgnoreCase(title)) {
                t.rating = rating;
                System.out.println("Rating updated.");
                return;
            }
        }
        System.out.println("Movie not found!");
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n--- Movie Management System ---");
            System.out.println("1. Add at beginning");
            System.out.println("2. Add at end");
            System.out.println("3. Add at position");
            System.out.println("4. Remove by Title");
            System.out.println("5. Search by Director");
            System.out.println("6. Search by Rating");
            System.out.println("7. Display forward");
            System.out.println("8. Display reverse");
            System.out.println("9. Update rating");
            System.out.println("0. Exit");
            int ch = readInt("Choice: ");
            switch (ch) {
                case 1: addBeginning(readMovie()); break;
                case 2: addEnd(readMovie()); break;
                case 3:
                    int pos = readInt("Position: ");
                    addAtPosition(readMovie(), pos);
                    break;
                case 4: removeByTitle(readStr("Title to remove: ")); break;
                case 5: searchByDirector(readStr("Director: ")); break;
                case 6: searchByRating(readDouble("Rating: ")); break;
                case 7: displayForward(); break;
                case 8: displayReverse(); break;
                case 9:
                    String title = readStr("Movie Title: ");
                    updateRating(title, readDouble("New Rating: "));
                    break;
                case 0: return;
                default: System.out.println("Invalid choice!");
            }
        }
    }
}
